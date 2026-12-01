// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
