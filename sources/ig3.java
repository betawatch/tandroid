// default package

import android.os.Handler;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ig3 implements iy3 {
    public final gy3 a;
    public dy3 b;
    public boolean c;
    public final /* synthetic */ jg3 d;

    public ig3(jg3 jg3Var, gy3 gy3Var) {
        this.d = jg3Var;
        this.a = gy3Var;
    }

    @Override // iy3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        swc.c0(handler, new hg3((Object) this, (byte) 0));
    }
}
