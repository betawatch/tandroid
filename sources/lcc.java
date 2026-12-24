// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lcc implements cba {
    public final cba a;
    public final long b;

    public lcc(cba cbaVar, long j) {
        this.a = cbaVar;
        this.b = j;
    }

    @Override // cba
    public final int a() {
        return this.a.a();
    }

    @Override // cba
    public final void g() {
        this.a.g();
    }

    @Override // cba
    public final boolean j() {
        return this.a.j();
    }

    @Override // cba
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // cba
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        int r = this.a.r(aj4Var, bf3Var, i);
        if (r == -4) {
            bf3Var.e += this.b;
        }
        return r;
    }
}
