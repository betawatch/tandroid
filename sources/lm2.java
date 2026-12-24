// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class lm2 implements cba {
    public final mm2 a;
    public final aba b;
    public final int c;
    public boolean d;
    public final /* synthetic */ mm2 e;

    public lm2(mm2 mm2Var, mm2 mm2Var2, aba abaVar, int i) {
        this.e = mm2Var;
        this.a = mm2Var2;
        this.b = abaVar;
        this.c = i;
    }

    @Override // cba
    public final int a() {
        return 0;
    }

    public final void b() {
        if (this.d) {
            return;
        }
        mm2 mm2Var = this.e;
        lr lrVar = mm2Var.h;
        int[] iArr = mm2Var.b;
        int i = this.c;
        lrVar.j(iArr[i], mm2Var.c[i], 0, null, mm2Var.N);
        this.d = true;
    }

    @Override // cba
    public final boolean j() {
        mm2 mm2Var = this.e;
        return !mm2Var.A() && this.b.A(mm2Var.V);
    }

    @Override // cba
    public final int o(long j) {
        mm2 mm2Var = this.e;
        if (mm2Var.A()) {
            return 0;
        }
        boolean z = mm2Var.V;
        aba abaVar = this.b;
        int x = abaVar.x(j, z);
        lj0 lj0Var = mm2Var.P;
        if (lj0Var != null) {
            x = Math.min(x, lj0Var.d(this.c + 1) - abaVar.v());
        }
        abaVar.L(x);
        if (x > 0) {
            b();
        }
        return x;
    }

    @Override // cba
    public final int r(aj4 aj4Var, bf3 bf3Var, int i) {
        mm2 mm2Var = this.e;
        if (mm2Var.A()) {
            return -3;
        }
        lj0 lj0Var = mm2Var.P;
        aba abaVar = this.b;
        if (lj0Var != null && lj0Var.d(this.c + 1) <= abaVar.v()) {
            return -3;
        }
        b();
        return abaVar.F(aj4Var, bf3Var, i, mm2Var.V);
    }

    @Override // cba
    public final void g() {
    }
}
