package ar.mislistas.app;
import android.app.Activity; import android.os.Bundle; import android.webkit.*; import android.content.Intent; import android.view.*; import android.widget.FrameLayout; import android.graphics.Color;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b){ super.onCreate(b); web=new WebView(this); web.setBackgroundColor(Color.WHITE); FrameLayout root=new FrameLayout(this); root.addView(web,new FrameLayout.LayoutParams(-1,-1)); setContentView(root); if(android.os.Build.VERSION.SDK_INT>=30){root.setOnApplyWindowInsetsListener((v,i)->{android.graphics.Insets bars=i.getInsets(WindowInsets.Type.systemBars()|WindowInsets.Type.displayCutout()|WindowInsets.Type.ime()); v.setPadding(bars.left,bars.top,bars.right,bars.bottom);return i;});} else {root.setFitsSystemWindows(true);} web.setWebChromeClient(new WebChromeClient()); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false); web.addJavascriptInterface(new Bridge(),"Native"); web.loadUrl("file:///android_asset/index.html"); }
 class Bridge { @JavascriptInterface public void share(String text){runOnUiThread(()->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,text);startActivity(Intent.createChooser(i,"Compartir"));});} }
 @Override public void onBackPressed(){web.evaluateJavascript("window.appBack()",r->{if("false".equals(r))super.onBackPressed();});}
}
