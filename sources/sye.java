// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sye implements ss9 {
    public final ss9 a;
    public final long b;

    public sye(ss9 ss9Var, long j) {
        this.a = ss9Var;
        this.b = j;
    }

    @Override // ss9
    public final int a() {
        return this.a.a();
    }

    @Override // ss9
    public final void e() {
        this.a.e();
    }

    @Override // ss9
    public final boolean j() {
        return this.a.j();
    }

    @Override // ss9
    public final int n(long j) {
        return this.a.n(j - this.b);
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        int o = this.a.o(nf3Var, d93Var, i);
        if (o == -4) {
            d93Var.e += this.b;
        }
        return o;
    }
}
