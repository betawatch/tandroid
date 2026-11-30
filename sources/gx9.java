// default package

import java.io.Closeable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gx9 implements k56, Closeable {
    public final String a;
    public final fx9 b;
    public boolean c;

    public gx9(String str, fx9 fx9Var) {
        this.a = str;
        this.b = fx9Var;
    }

    public final void a(oo ooVar, f56 f56Var) {
        ooVar.getClass();
        f56Var.getClass();
        if (this.c) {
            llb.g("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        f56Var.a(this);
        ooVar.f(this.a, this.b.e);
    }

    @Override // k56
    public final void b(n56 n56Var, d56 d56Var) {
        if (d56Var == d56.ON_DESTROY) {
            this.c = false;
            n56Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
