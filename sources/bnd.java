// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class bnd {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, and andVar) {
        if (!end.c.b()) {
            yid.d("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        gnd c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new l11(new tld((Object) andVar, (byte) 0)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static gnd c(WebView webView) {
        if (!end.e.b() || !a) {
            return new gnd(fnd.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        gnd gndVar = (gnd) weakHashMap.get(webView);
        if (gndVar != null) {
            return gndVar;
        }
        gnd gndVar2 = new gnd(fnd.a.createWebView(webView));
        weakHashMap.put(webView, gndVar2);
        return gndVar2;
    }
}
