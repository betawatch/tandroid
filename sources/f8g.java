// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class f8g {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, e8g e8gVar) {
        if (!i8g.c.b()) {
            w7g.c("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        k8g c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new tz0(new y6g((Object) e8gVar, (byte) 0)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static k8g c(WebView webView) {
        if (!i8g.e.b() || !a) {
            return new k8g(j8g.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        k8g k8gVar = (k8g) weakHashMap.get(webView);
        if (k8gVar != null) {
            return k8gVar;
        }
        k8g k8gVar2 = new k8g(j8g.a.createWebView(webView));
        weakHashMap.put(webView, k8gVar2);
        return k8gVar2;
    }
}
