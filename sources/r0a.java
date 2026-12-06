// default package

import java.io.Closeable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class r0a implements r76, Closeable {
    public final String a;
    public final q0a b;
    public boolean c;

    public r0a(String str, q0a q0aVar) {
        this.a = str;
        this.b = q0aVar;
    }

    public final void a(gp gpVar, m76 m76Var) {
        gpVar.getClass();
        m76Var.getClass();
        if (this.c) {
            fpb.c("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        m76Var.a(this);
        gpVar.f(this.a, this.b.e);
    }

    @Override // r76
    public final void b(u76 u76Var, k76 k76Var) {
        if (k76Var == k76.ON_DESTROY) {
            this.c = false;
            u76Var.m().b(this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
