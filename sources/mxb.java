// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mxb implements jy9 {
    public final jy9 a;
    public final long b;

    public mxb(jy9 jy9Var, long j) {
        this.a = jy9Var;
        this.b = j;
    }

    @Override // jy9
    public final int a() {
        return this.a.a();
    }

    @Override // jy9
    public final void g() {
        this.a.g();
    }

    @Override // jy9
    public final boolean i() {
        return this.a.i();
    }

    @Override // jy9
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // jy9
    public final int p(dm4 dm4Var, rb3 rb3Var, int i) {
        int p = this.a.p(dm4Var, rb3Var, i);
        if (p == -4) {
            rb3Var.e += this.b;
        }
        return p;
    }
}
