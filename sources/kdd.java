// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class kdd {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, jdd jddVar) {
        if (!ndd.c.b()) {
            gic.g("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        pdd c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new tz0(new oq9((Object) jddVar, (byte) 15)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static pdd c(WebView webView) {
        if (!ndd.e.b() || !a) {
            return new pdd(odd.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        pdd pddVar = (pdd) weakHashMap.get(webView);
        if (pddVar != null) {
            return pddVar;
        }
        pdd pddVar2 = new pdd(odd.a.createWebView(webView));
        weakHashMap.put(webView, pddVar2);
        return pddVar2;
    }
}
