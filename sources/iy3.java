// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class iy3 {
    public final /* synthetic */ jy3 a;

    public iy3(jy3 jy3Var) {
        this.a = jy3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new xf3(this, (byte) 28));
        }
    }
}
