// default package

import java.io.Closeable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jt9 implements o46, Closeable {
    public final String a;
    public final it9 b;
    public boolean c;

    public jt9(String str, it9 it9Var) {
        this.a = str;
        this.b = it9Var;
    }

    public final void a(cq cqVar, j46 j46Var) {
        cqVar.getClass();
        j46Var.getClass();
        if (this.c) {
            fce.b("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        j46Var.a(this);
        cqVar.f(this.a, this.b.e);
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        if (h46Var == h46.ON_DESTROY) {
            this.c = false;
            r46Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
