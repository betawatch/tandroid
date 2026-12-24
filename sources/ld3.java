// default package

import android.os.Handler;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ld3 implements pu3 {
    public final nu3 a;
    public ku3 b;
    public boolean c;
    public final /* synthetic */ md3 d;

    public ld3(md3 md3Var, nu3 nu3Var) {
        this.d = md3Var;
        this.a = nu3Var;
    }

    @Override // pu3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        spc.X(handler, new pe2(this, (byte) 28));
    }
}
