// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class abc implements caa {
    public final caa a;
    public final long b;

    public abc(caa caaVar, long j) {
        this.a = caaVar;
        this.b = j;
    }

    @Override // caa
    public final int a() {
        return this.a.a();
    }

    @Override // caa
    public final void g() {
        this.a.g();
    }

    @Override // caa
    public final boolean j() {
        return this.a.j();
    }

    @Override // caa
    public final int o(long j) {
        return this.a.o(j - this.b);
    }

    @Override // caa
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        int r = this.a.r(yi4Var, ze3Var, i);
        if (r == -4) {
            ze3Var.e += this.b;
        }
        return r;
    }
}
