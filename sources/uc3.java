// default package

import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uc3 implements pt3 {
    public final nt3 a;
    public kt3 b;
    public boolean c;
    public final /* synthetic */ vc3 d;

    public uc3(vc3 vc3Var, nt3 nt3Var) {
        this.d = vc3Var;
        this.a = nt3Var;
    }

    @Override // pt3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        gic.X(handler, new be2(this, (byte) 28));
    }
}
