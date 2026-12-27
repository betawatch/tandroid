// default package

import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class iw8 {
    public final hw8 a;
    public final ce4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public iw8(ce4 ce4Var, hw8 hw8Var, nud nudVar, int i, Looper looper) {
        this.b = ce4Var;
        this.a = hw8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        v2h.q(!this.f);
        this.f = true;
        ce4 ce4Var = this.b;
        if (!ce4Var.d0 && ce4Var.r.getThread().isAlive()) {
            ce4Var.h.c(14, this).b();
        } else {
            flf.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
