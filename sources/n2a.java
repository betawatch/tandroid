// default package

import java.io.Closeable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class n2a implements v96, Closeable {
    public final String a;
    public final m2a b;
    public boolean c;

    public n2a(String str, m2a m2aVar) {
        this.a = str;
        this.b = m2aVar;
    }

    public final void a(op opVar, q96 q96Var) {
        opVar.getClass();
        q96Var.getClass();
        if (this.c) {
            trb.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        q96Var.a(this);
        opVar.f(this.a, this.b.e);
    }

    @Override // v96
    public final void b(y96 y96Var, o96 o96Var) {
        if (o96Var == o96.ON_DESTROY) {
            this.c = false;
            y96Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
