// default package

import android.os.Handler;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
