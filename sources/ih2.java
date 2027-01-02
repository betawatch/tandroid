// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ih2 implements ss9 {
    public final jh2 a;
    public final qs9 b;
    public final int c;
    public boolean d;
    public final /* synthetic */ jh2 e;

    public ih2(jh2 jh2Var, jh2 jh2Var2, qs9 qs9Var, int i) {
        this.e = jh2Var;
        this.a = jh2Var2;
        this.b = qs9Var;
        this.c = i;
    }

    @Override // ss9
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        jh2 jh2Var = this.e;
        yq yqVar = jh2Var.h;
        int[] iArr = jh2Var.b;
        int i = this.c;
        yqVar.n(iArr[i], jh2Var.c[i], 0, null, jh2Var.N);
        this.d = true;
    }

    @Override // ss9
    public final boolean j() {
        jh2 jh2Var = this.e;
        return !jh2Var.z() && this.b.A(jh2Var.V);
    }

    @Override // ss9
    public final int n(long j) {
        jh2 jh2Var = this.e;
        if (jh2Var.z()) {
            return 0;
        }
        boolean z = jh2Var.V;
        qs9 qs9Var = this.b;
        int x = qs9Var.x(j, z);
        ii0 ii0Var = jh2Var.P;
        if (ii0Var != null) {
            x = Math.min(x, ii0Var.e(this.c + 1) - qs9Var.v());
        }
        qs9Var.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // ss9
    public final int o(nf3 nf3Var, d93 d93Var, int i) {
        jh2 jh2Var = this.e;
        if (jh2Var.z()) {
            return -3;
        }
        ii0 ii0Var = jh2Var.P;
        qs9 qs9Var = this.b;
        if (ii0Var != null && ii0Var.e(this.c + 1) <= qs9Var.v()) {
            return -3;
        }
        b();
        return qs9Var.F(nf3Var, d93Var, i, jh2Var.V);
    }

    @Override // ss9
    public final void e() {
    }
}
