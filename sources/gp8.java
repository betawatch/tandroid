// default package

import android.os.Looper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gp8 {
    public final fp8 a;
    public final aa4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public gp8(aa4 aa4Var, fp8 fp8Var, h2c h2cVar, int i, Looper looper) {
        this.b = aa4Var;
        this.a = fp8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        k7f.p(!this.f);
        this.f = true;
        aa4 aa4Var = this.b;
        if (!aa4Var.a0 && aa4Var.r.getThread().isAlive()) {
            aa4Var.h.c(14, this).b();
        } else {
            jqd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
