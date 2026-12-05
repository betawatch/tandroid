// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class f7d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, e7d e7dVar) {
        if (!i7d.c.b()) {
            ucc.f("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        k7d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new nz0(new vp8(e7dVar, (byte) 28)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static k7d c(WebView webView) {
        if (!i7d.e.b() || !a) {
            return new k7d(j7d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        k7d k7dVar = (k7d) weakHashMap.get(webView);
        if (k7dVar != null) {
            return k7dVar;
        }
        k7d k7dVar2 = new k7d(j7d.a.createWebView(webView));
        weakHashMap.put(webView, k7dVar2);
        return k7dVar2;
    }
}
