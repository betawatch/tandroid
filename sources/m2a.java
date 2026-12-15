// default package

import java.io.Closeable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class m2a implements u96, Closeable {
    public final String a;
    public final l2a b;
    public boolean c;

    public m2a(String str, l2a l2aVar) {
        this.a = str;
        this.b = l2aVar;
    }

    public final void a(op opVar, p96 p96Var) {
        opVar.getClass();
        p96Var.getClass();
        if (this.c) {
            prb.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        p96Var.a(this);
        opVar.f(this.a, this.b.e);
    }

    @Override // u96
    public final void b(x96 x96Var, n96 n96Var) {
        if (n96Var == n96.ON_DESTROY) {
            this.c = false;
            x96Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
