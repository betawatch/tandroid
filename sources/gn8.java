// default package

import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gn8 {
    public final fn8 a;
    public final h94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public gn8(h94 h94Var, fn8 fn8Var, uzb uzbVar, int i, Looper looper) {
        this.b = h94Var;
        this.a = fn8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        u4f.p(!this.f);
        this.f = true;
        h94 h94Var = this.b;
        if (!h94Var.a0 && h94Var.r.getThread().isAlive()) {
            h94Var.h.c(14, this).b();
        } else {
            vnd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
