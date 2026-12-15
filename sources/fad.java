// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class fad {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, ead eadVar) {
        if (!iad.c.b()) {
            rfc.g("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        kad c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new c09(eadVar, (byte) 23)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static kad c(WebView webView) {
        if (!iad.e.b() || !a) {
            return new kad(jad.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        kad kadVar = (kad) weakHashMap.get(webView);
        if (kadVar != null) {
            return kadVar;
        }
        kad kadVar2 = new kad(jad.a.createWebView(webView));
        weakHashMap.put(webView, kadVar2);
        return kadVar2;
    }
}
