// default package

import java.io.Closeable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class iy9 implements i66, Closeable {
    public final String a;
    public final hy9 b;
    public boolean c;

    public iy9(String str, hy9 hy9Var) {
        this.a = str;
        this.b = hy9Var;
    }

    public final void a(no noVar, d66 d66Var) {
        noVar.getClass();
        d66Var.getClass();
        if (this.c) {
            qmb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        d66Var.a(this);
        noVar.f(this.a, this.b.e);
    }

    @Override // i66
    public final void b(l66 l66Var, b66 b66Var) {
        if (b66Var == b66.ON_DESTROY) {
            this.c = false;
            l66Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
