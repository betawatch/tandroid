// default package

import android.os.Handler;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rd3 implements nu3 {
    public final lu3 a;
    public iu3 b;
    public boolean c;
    public final /* synthetic */ sd3 d;

    public rd3(sd3 sd3Var, lu3 lu3Var) {
        this.d = sd3Var;
        this.a = lu3Var;
    }

    @Override // nu3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        nmc.X(handler, new pe2(this, (byte) 28));
    }
}
