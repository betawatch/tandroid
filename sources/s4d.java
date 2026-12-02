// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class s4d {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, r4d r4dVar) {
        if (!v4d.c.b()) {
            nic.f("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        x4d c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new az0(new jc9(r4dVar, (byte) 22)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static x4d c(WebView webView) {
        if (!v4d.e.b() || !a) {
            return new x4d(w4d.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        x4d x4dVar = (x4d) weakHashMap.get(webView);
        if (x4dVar != null) {
            return x4dVar;
        }
        x4d x4dVar2 = new x4d(w4d.a.createWebView(webView));
        weakHashMap.put(webView, x4dVar2);
        return x4dVar2;
    }
}
