// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e14 {
    public final /* synthetic */ f14 a;

    public e14(f14 f14Var) {
        this.a = f14Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            cm.f3(new pi3(this, (byte) 27));
        }
    }
}
