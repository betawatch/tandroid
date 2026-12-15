// default package

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class bad {
    public static final boolean a;
    public static final WeakHashMap b;

    static {
        Uri.parse("*");
        Uri.parse("");
        a = true;
        b = new WeakHashMap();
    }

    public static void a(WebView webView, String str, Set set, aad aadVar) {
        if (!ead.c.b()) {
            nfc.g("This method is not supported by the current version of the framework and the current WebView APK");
            return;
        }
        gad c = c(webView);
        c.a.addWebMessageListener(str, (String[]) set.toArray(new String[0]), new xz0(new zz8(aadVar, (byte) 23)));
    }

    public static PackageInfo b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    public static gad c(WebView webView) {
        if (!ead.e.b() || !a) {
            return new gad(fad.a.createWebView(webView));
        }
        WeakHashMap weakHashMap = b;
        gad gadVar = (gad) weakHashMap.get(webView);
        if (gadVar != null) {
            return gadVar;
        }
        gad gadVar2 = new gad(fad.a.createWebView(webView));
        weakHashMap.put(webView, gadVar2);
        return gadVar2;
    }
}
