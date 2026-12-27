// default package

import android.os.Handler;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class cg3 implements ey3 {
    public final cy3 a;
    public zx3 b;
    public boolean c;
    public final /* synthetic */ dg3 d;

    public cg3(dg3 dg3Var, cy3 cy3Var) {
        this.d = dg3Var;
        this.a = cy3Var;
    }

    @Override // ey3
    public final void release() {
        Handler handler = this.d.N;
        handler.getClass();
        ghe.c0(handler, new bg3((Object) this, (byte) 0));
    }
}
