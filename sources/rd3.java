// default package

import android.os.Handler;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        pmc.X(handler, new pe2(this, (byte) 28));
    }
}
