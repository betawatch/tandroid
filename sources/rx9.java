// default package

import java.io.Closeable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rx9 implements t66, Closeable {
    public final String a;
    public final qx9 b;
    public boolean c;

    public rx9(String str, qx9 qx9Var) {
        this.a = str;
        this.b = qx9Var;
    }

    public final void a(cq cqVar, o66 o66Var) {
        cqVar.getClass();
        o66Var.getClass();
        if (this.c) {
            une.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        o66Var.a(this);
        cqVar.f(this.a, this.b.e);
    }

    @Override // t66
    public final void b(w66 w66Var, m66 m66Var) {
        if (m66Var == m66.ON_DESTROY) {
            this.c = false;
            w66Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
