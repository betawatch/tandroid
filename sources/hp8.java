// default package

import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hp8 {
    public final gp8 a;
    public final ba4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public hp8(ba4 ba4Var, gp8 gp8Var, j2c j2cVar, int i, Looper looper) {
        this.b = ba4Var;
        this.a = gp8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        m7f.p(!this.f);
        this.f = true;
        ba4 ba4Var = this.b;
        if (!ba4Var.a0 && ba4Var.r.getThread().isAlive()) {
            ba4Var.h.c(14, this).b();
        } else {
            lqd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
