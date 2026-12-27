// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class s4f {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, r4f r4fVar) {
        if (!v4f.c.b()) {
            j4f.c("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        x4f c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new f11(new d79(r4fVar, (byte) 27)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static x4f c(WebView webView) {
        if (!v4f.e.b() || !a) {
            return new x4f(w4f.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        x4f x4fVar = (x4f) weakHashMap.get(webView);
        if (x4fVar != null) {
            return x4fVar;
        }
        x4f x4fVar2 = new x4f(w4f.a.createWebView(webView));
        weakHashMap.put(webView, x4fVar2);
        return x4fVar2;
    }
}
