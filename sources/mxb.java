// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mxb implements ky9 {
    public final ky9 a;
    public final long b;

    public mxb(ky9 ky9Var, long j) {
        this.a = ky9Var;
        this.b = j;
    }

    @Override // ky9
    public final int a() {
        return this.a.a();
    }

    @Override // ky9
    public final void g() {
        this.a.g();
    }

    @Override // ky9
    public final boolean i() {
        return this.a.i();
    }

    @Override // ky9
    public final int m(long j) {
        return this.a.m(j - this.b);
    }

    @Override // ky9
    public final int p(em4 em4Var, sb3 sb3Var, int i) {
        int p = this.a.p(em4Var, sb3Var, i);
        if (p == -4) {
            sb3Var.e += this.b;
        }
        return p;
    }
}
