// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class q5d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, p5d p5dVar) {
        if (!t5d.c.b()) {
            rkc.e("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        v5d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new nz0(new yt8(p5dVar, (byte) 27)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static v5d c(WebView webView) {
        if (!t5d.e.b() || !a) {
            return new v5d(u5d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        v5d v5dVar = (v5d) weakHashMap.get(webView);
        if (v5dVar != null) {
            return v5dVar;
        }
        v5d v5dVar2 = new v5d(u5d.a.createWebView(webView));
        weakHashMap.put(webView, v5dVar2);
        return v5dVar2;
    }
}
