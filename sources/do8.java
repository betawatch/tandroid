// default package

import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class do8 {
    public final co8 a;
    public final k94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public do8(k94 k94Var, co8 co8Var, j0c j0cVar, int i, Looper looper) {
        this.b = k94Var;
        this.a = co8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        g5f.p(!this.f);
        this.f = true;
        k94 k94Var = this.b;
        if (!k94Var.a0 && k94Var.r.getThread().isAlive()) {
            k94Var.h.c(14, this).b();
        } else {
            hod.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
