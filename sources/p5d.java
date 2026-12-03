// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class p5d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, o5d o5dVar) {
        if (!s5d.c.b()) {
            qkc.e("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        u5d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new mz0(new xt8(o5dVar, (byte) 27)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static u5d c(WebView webView) {
        if (!s5d.e.b() || !a) {
            return new u5d(t5d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        u5d u5dVar = (u5d) weakHashMap.get(webView);
        if (u5dVar != null) {
            return u5dVar;
        }
        u5d u5dVar2 = new u5d(t5d.a.createWebView(webView));
        weakHashMap.put(webView, u5dVar2);
        return u5dVar2;
    }
}
