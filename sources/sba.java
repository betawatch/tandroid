// default package

import java.io.Closeable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sba implements kg6, Closeable {
    public final String a;
    public final rba b;
    public boolean c;

    public sba(String str, rba rbaVar) {
        this.a = str;
        this.b = rbaVar;
    }

    public final void a(pq pqVar, fg6 fg6Var) {
        pqVar.getClass();
        fg6Var.getClass();
        if (this.c) {
            w5c.h("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        fg6Var.a(this);
        pqVar.f(this.a, this.b.e);
    }

    @Override // kg6
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        if (dg6Var == dg6.ON_DESTROY) {
            this.c = false;
            ng6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
