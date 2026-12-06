// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kzb implements c0a {
    public final c0a a;
    public final long b;

    public kzb(c0a c0aVar, long j) {
        this.a = c0aVar;
        this.b = j;
    }

    @Override // c0a
    public final int a() {
        return this.a.a();
    }

    @Override // c0a
    public final void f() {
        this.a.f();
    }

    @Override // c0a
    public final boolean i() {
        return this.a.i();
    }

    @Override // c0a
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // c0a
    public final int q(xp4 xp4Var, wb3 wb3Var, int i) {
        int q = this.a.q(xp4Var, wb3Var, i);
        if (q == -4) {
            wb3Var.e += this.b;
        }
        return q;
    }
}
