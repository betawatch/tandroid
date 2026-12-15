// default package

import java.io.Closeable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class p2a implements x96, Closeable {
    public final String a;
    public final o2a b;
    public boolean c;

    public p2a(String str, o2a o2aVar) {
        this.a = str;
        this.b = o2aVar;
    }

    public final void a(op opVar, s96 s96Var) {
        opVar.getClass();
        s96Var.getClass();
        if (this.c) {
            vrb.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        s96Var.a(this);
        opVar.f(this.a, this.b.e);
    }

    @Override // x96
    public final void b(aa6 aa6Var, q96 q96Var) {
        if (q96Var == q96.ON_DESTROY) {
            this.c = false;
            aa6Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
