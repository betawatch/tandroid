// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
