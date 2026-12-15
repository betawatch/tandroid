// default package

import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jp8 {
    public final ip8 a;
    public final ba4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public jp8(ba4 ba4Var, ip8 ip8Var, l2c l2cVar, int i, Looper looper) {
        this.b = ba4Var;
        this.a = ip8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        o7f.p(!this.f);
        this.f = true;
        ba4 ba4Var = this.b;
        if (!ba4Var.a0 && ba4Var.r.getThread().isAlive()) {
            ba4Var.h.c(14, this).b();
        } else {
            nqd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
