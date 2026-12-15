// default package

import android.os.Handler;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rd3 implements ou3 {
    public final mu3 a;
    public ju3 b;
    public boolean c;
    public final /* synthetic */ sd3 d;

    public rd3(sd3 sd3Var, mu3 mu3Var) {
        this.d = sd3Var;
        this.a = mu3Var;
    }

    @Override // ou3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        smc.X(handler, new pe2(this, (byte) 28));
    }
}
