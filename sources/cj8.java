// default package

import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cj8 {
    public final bj8 a;
    public final w64 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public cj8(w64 w64Var, bj8 bj8Var, dze dzeVar, int i, Looper looper) {
        this.b = w64Var;
        this.a = bj8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        d7i.q(!this.f);
        this.f = true;
        w64 w64Var = this.b;
        if (!w64Var.d0 && w64Var.r.getThread().isAlive()) {
            w64Var.h.c(14, this).b();
        } else {
            dog.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
