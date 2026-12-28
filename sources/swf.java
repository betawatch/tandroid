// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class swf {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, rwf rwfVar) {
        if (!vwf.c.b()) {
            qwf.c("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        xwf c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new e01(new q19(rwfVar, (byte) 24)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static xwf c(WebView webView) {
        if (!vwf.e.b() || !a) {
            return new xwf(wwf.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        xwf xwfVar = (xwf) weakHashMap.get(webView);
        if (xwfVar != null) {
            return xwfVar;
        }
        xwf xwfVar2 = new xwf(wwf.a.createWebView(webView));
        weakHashMap.put(webView, xwfVar2);
        return xwfVar2;
    }
}
