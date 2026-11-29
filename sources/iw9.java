// default package

import java.io.Closeable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class iw9 implements c56, Closeable {
    public final String a;
    public final hw9 b;
    public boolean c;

    public iw9(String str, hw9 hw9Var) {
        this.a = str;
        this.b = hw9Var;
    }

    public final void a(op opVar, x46 x46Var) {
        opVar.getClass();
        x46Var.getClass();
        if (this.c) {
            okb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        x46Var.a(this);
        opVar.f(this.a, this.b.e);
    }

    @Override // c56
    public final void b(f56 f56Var, v46 v46Var) {
        if (v46Var == v46.ON_DESTROY) {
            this.c = false;
            f56Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
