// default package

import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sl8 {
    public final rl8 a;
    public final d94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public sl8(d94 d94Var, rl8 rl8Var, xxb xxbVar, int i, Looper looper) {
        this.b = d94Var;
        this.a = rl8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        w2f.p(!this.f);
        this.f = true;
        d94 d94Var = this.b;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            d94Var.h.c(14, this).b();
        } else {
            bmd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
