// default package

import android.webkit.JavascriptInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
