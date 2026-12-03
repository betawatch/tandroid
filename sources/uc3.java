// default package

import android.os.Handler;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        hic.X(handler, new be2(this, (byte) 28));
    }
}
