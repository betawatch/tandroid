// default package

import java.io.Closeable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kba implements cg6, Closeable {
    public final String a;
    public final jba b;
    public boolean c;

    public kba(String str, jba jbaVar) {
        this.a = str;
        this.b = jbaVar;
    }

    public final void a(nq nqVar, xf6 xf6Var) {
        nqVar.getClass();
        xf6Var.getClass();
        if (this.c) {
            dld.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        xf6Var.a(this);
        nqVar.f(this.a, this.b.e);
    }

    @Override // cg6
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        if (vf6Var == vf6.ON_DESTROY) {
            this.c = false;
            fg6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
