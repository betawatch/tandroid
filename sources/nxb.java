// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class nxb implements ky9 {
    public final ky9 a;
    public final long b;

    public nxb(ky9 ky9Var, long j) {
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
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        int p = this.a.p(em4Var, rb3Var, i);
        if (p == -4) {
            rb3Var.e += this.b;
        }
        return p;
    }
}
