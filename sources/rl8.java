// default package

import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rl8 {
    public final ql8 a;
    public final d94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public rl8(d94 d94Var, ql8 ql8Var, wxb wxbVar, int i, Looper looper) {
        this.b = d94Var;
        this.a = ql8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        v2f.p(!this.f);
        this.f = true;
        d94 d94Var = this.b;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            d94Var.h.c(14, this).b();
        } else {
            amd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
