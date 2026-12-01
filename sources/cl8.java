// default package

import android.os.Looper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class cl8 {
    public final bl8 a;
    public final i84 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public cl8(i84 i84Var, bl8 bl8Var, exb exbVar, int i, Looper looper) {
        this.b = i84Var;
        this.a = bl8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        y1f.p(!this.f);
        this.f = true;
        i84 i84Var = this.b;
        if (!i84Var.a0 && i84Var.r.getThread().isAlive()) {
            i84Var.h.c(14, this).b();
        } else {
            bld.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
