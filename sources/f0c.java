// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class f0c implements qz6, pz6 {
    public final qz6 a;
    public final long b;
    public pz6 c;

    public f0c(qz6 qz6Var, long j) {
        this.a = qz6Var;
        this.b = j;
    }

    @Override // pz6
    public final void a(qz6 qz6Var) {
        pz6 pz6Var = this.c;
        pz6Var.getClass();
        pz6Var.a(this);
    }

    @Override // qz6
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        x0a[] x0aVarArr2 = new x0a[x0aVarArr.length];
        int i = 0;
        while (true) {
            x0a x0aVar = null;
            if (i >= x0aVarArr.length) {
                break;
            }
            e0c e0cVar = (e0c) x0aVarArr[i];
            if (e0cVar != null) {
                x0aVar = e0cVar.a;
            }
            x0aVarArr2[i] = x0aVar;
            i++;
        }
        qz6 qz6Var = this.a;
        long j2 = this.b;
        long c = qz6Var.c(n94VarArr, zArr, x0aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < x0aVarArr.length; i2++) {
            x0a x0aVar2 = x0aVarArr2[i2];
            if (x0aVar2 == null) {
                x0aVarArr[i2] = null;
            } else {
                x0a x0aVar3 = x0aVarArr[i2];
                if (x0aVar3 == null || ((e0c) x0aVar3).a != x0aVar2) {
                    x0aVarArr[i2] = new e0c(x0aVar2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override // qz6
    public final void d() {
        String str = wkc.a;
        this.a.d();
    }

    @Override // iga
    public final boolean e() {
        return this.a.e();
    }

    @Override // iga
    public final long g() {
        long g = this.a.g();
        if (g == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return g + this.b;
    }

    @Override // qz6
    public final long i(long j, x6a x6aVar) {
        long j2 = this.b;
        return this.a.i(j - j2, x6aVar) + j2;
    }

    @Override // qz6
    public final void k() {
        this.a.k();
    }

    @Override // qz6
    public final long l(long j) {
        long j2 = this.b;
        return this.a.l(j - j2) + j2;
    }

    @Override // qz6
    public final void m(long j) {
        this.a.m(j - this.b);
    }

    @Override // hga
    public final void o(iga igaVar) {
        pz6 pz6Var = this.c;
        pz6Var.getClass();
        pz6Var.o(this);
    }

    @Override // qz6
    public final long p() {
        long p = this.a.p();
        if (p == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p + this.b;
    }

    @Override // qz6
    public final void q(pz6 pz6Var, long j) {
        this.c = pz6Var;
        this.a.q(this, j - this.b);
    }

    @Override // qz6
    public final gac r() {
        return this.a.r();
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        rg6 rg6Var = new rg6();
        long j = sg6Var.a;
        rg6Var.b = sg6Var.b;
        rg6Var.c = sg6Var.c;
        rg6Var.a = j - this.b;
        return this.a.s(new sg6(rg6Var));
    }

    @Override // iga
    public final long t() {
        long t = this.a.t();
        if (t == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return t + this.b;
    }

    @Override // iga
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
