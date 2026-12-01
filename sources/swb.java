// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class swb implements tx9 {
    public final tx9 a;
    public final long b;

    public swb(tx9 tx9Var, long j) {
        this.a = tx9Var;
        this.b = j;
    }

    @Override // tx9
    public final int a() {
        return this.a.a();
    }

    @Override // tx9
    public final void g() {
        this.a.g();
    }

    @Override // tx9
    public final boolean i() {
        return this.a.i();
    }

    @Override // tx9
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // tx9
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        int p = this.a.p(jl4Var, ya3Var, i);
        if (p == -4) {
            ya3Var.e += this.b;
        }
        return p;
    }
}
