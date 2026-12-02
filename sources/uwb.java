// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class uwb implements ux9 {
    public final ux9 a;
    public final long b;

    public uwb(ux9 ux9Var, long j) {
        this.a = ux9Var;
        this.b = j;
    }

    @Override // ux9
    public final int a() {
        return this.a.a();
    }

    @Override // ux9
    public final void g() {
        this.a.g();
    }

    @Override // ux9
    public final boolean i() {
        return this.a.i();
    }

    @Override // ux9
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // ux9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        int p = this.a.p(jl4Var, ya3Var, i);
        if (p == -4) {
            ya3Var.e += this.b;
        }
        return p;
    }
}
