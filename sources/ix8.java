// default package

import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ix8 {
    public final hx8 a;
    public final de4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public ix8(de4 de4Var, hx8 hx8Var, awd awdVar, int i, Looper looper) {
        this.b = de4Var;
        this.a = hx8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        i4h.q(!this.f);
        this.f = true;
        de4 de4Var = this.b;
        if (!de4Var.d0 && de4Var.r.getThread().isAlive()) {
            de4Var.h.c(14, this).b();
        } else {
            rmf.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
