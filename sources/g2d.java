// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class g2d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, f2d f2dVar) {
        if (!j2d.c.b()) {
            xjc.f("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        l2d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new oz0(new dr8(f2dVar, (byte) 27)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static l2d c(WebView webView) {
        if (!j2d.e.b() || !a) {
            return new l2d(k2d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        l2d l2dVar = (l2d) weakHashMap.get(webView);
        if (l2dVar != null) {
            return l2dVar;
        }
        l2d l2dVar2 = new l2d(k2d.a.createWebView(webView));
        weakHashMap.put(webView, l2dVar2);
        return l2dVar2;
    }
}
