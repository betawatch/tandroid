// default package

import android.os.Handler;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dc3 implements ws3 {
    public final us3 a;
    public rs3 b;
    public boolean c;
    public final /* synthetic */ ec3 d;

    public dc3(ec3 ec3Var, us3 us3Var) {
        this.d = ec3Var;
        this.a = us3Var;
    }

    @Override // ws3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        ifc.X(handler, new rd2(this, (byte) 28));
    }
}
