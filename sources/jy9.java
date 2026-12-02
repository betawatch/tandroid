// default package

import java.io.Closeable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class jy9 implements h66, Closeable {
    public final String a;
    public final iy9 b;
    public boolean c;

    public jy9(String str, iy9 iy9Var) {
        this.a = str;
        this.b = iy9Var;
    }

    public final void a(no noVar, c66 c66Var) {
        noVar.getClass();
        c66Var.getClass();
        if (this.c) {
            rmb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        c66Var.a(this);
        noVar.f(this.a, this.b.e);
    }

    @Override // h66
    public final void b(k66 k66Var, a66 a66Var) {
        if (a66Var == a66.ON_DESTROY) {
            this.c = false;
            k66Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
