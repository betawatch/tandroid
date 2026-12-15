// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class dad {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, cad cadVar) {
        if (!gad.c.b()) {
            pfc.g("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        iad c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new a09(cadVar, (byte) 23)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static iad c(WebView webView) {
        if (!gad.e.b() || !a) {
            return new iad(had.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        iad iadVar = (iad) weakHashMap.get(webView);
        if (iadVar != null) {
            return iadVar;
        }
        iad iadVar2 = new iad(had.a.createWebView(webView));
        weakHashMap.put(webView, iadVar2);
        return iadVar2;
    }
}
