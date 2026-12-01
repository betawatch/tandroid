// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
