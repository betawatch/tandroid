// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class mkd {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, lkd lkdVar) {
        if (!pkd.c.b()) {
            nhc.i("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        rkd c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new l01(new pf9((Object) lkdVar, (byte) 21)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static rkd c(WebView webView) {
        if (!pkd.e.b() || !a) {
            return new rkd(qkd.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        rkd rkdVar = (rkd) weakHashMap.get(webView);
        if (rkdVar != null) {
            return rkdVar;
        }
        rkd rkdVar2 = new rkd(qkd.a.createWebView(webView));
        weakHashMap.put(webView, rkdVar2);
        return rkdVar2;
    }
}
