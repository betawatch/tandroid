// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class m7d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, l7d l7dVar) {
        if (!p7d.c.b()) {
            lec.f("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        r7d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new sz0(new cp8(l7dVar, (byte) 27)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static r7d c(WebView webView) {
        if (!p7d.e.b() || !a) {
            return new r7d(q7d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        r7d r7dVar = (r7d) weakHashMap.get(webView);
        if (r7dVar != null) {
            return r7dVar;
        }
        r7d r7dVar2 = new r7d(q7d.a.createWebView(webView));
        weakHashMap.put(webView, r7dVar2);
        return r7dVar2;
    }
}
