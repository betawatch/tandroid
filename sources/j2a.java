// default package

import java.io.Closeable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j2a implements s96, Closeable {
    public final String a;
    public final i2a b;
    public boolean c;

    public j2a(String str, i2a i2aVar) {
        this.a = str;
        this.b = i2aVar;
    }

    public final void a(op opVar, n96 n96Var) {
        opVar.getClass();
        n96Var.getClass();
        if (this.c) {
            irb.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        n96Var.a(this);
        opVar.f(this.a, this.b.e);
    }

    @Override // s96
    public final void b(v96 v96Var, l96 l96Var) {
        if (l96Var == l96.ON_DESTROY) {
            this.c = false;
            v96Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
