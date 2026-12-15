// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jy3 {
    public final /* synthetic */ ky3 a;

    public jy3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new xf3(this, (byte) 28));
        }
    }
}
