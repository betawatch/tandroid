// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sub implements tv9 {
    public final tv9 a;
    public final long b;

    public sub(tv9 tv9Var, long j) {
        this.a = tv9Var;
        this.b = j;
    }

    @Override // tv9
    public final int a() {
        return this.a.a();
    }

    @Override // tv9
    public final void g() {
        this.a.g();
    }

    @Override // tv9
    public final boolean i() {
        return this.a.i();
    }

    @Override // tv9
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // tv9
    public final int p(pk4 pk4Var, ab3 ab3Var, int i) {
        int p = this.a.p(pk4Var, ab3Var, i);
        if (p == -4) {
            ab3Var.e += this.b;
        }
        return p;
    }
}
