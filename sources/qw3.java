// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qw3 {
    public final /* synthetic */ rw3 a;

    public qw3(rw3 rw3Var) {
        this.a = rw3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            gl.d3(new ie3(this, (byte) 29));
        }
    }
}
