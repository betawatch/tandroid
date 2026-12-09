// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class gr6 implements qz6, pz6 {
    public final n57 a;
    public final long b;
    public final j37 c;
    public ai0 d;
    public qz6 e;
    public pz6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public gr6(n57 n57Var, j37 j37Var, long j) {
        this.a = n57Var;
        this.c = j37Var;
        this.b = j;
    }

    @Override // pz6
    public final void a(qz6 qz6Var) {
        pz6 pz6Var = this.f;
        String str = wkc.a;
        pz6Var.a(this);
    }

    public final void b(n57 n57Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ai0 ai0Var = this.d;
        ai0Var.getClass();
        qz6 c = ai0Var.c(n57Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // qz6
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.c(n94VarArr, zArr, x0aVarArr, zArr2, j);
    }

    @Override // qz6
    public final void d() {
        this.n = true;
        qz6 qz6Var = this.e;
        if (qz6Var != null) {
            qz6Var.d();
        }
    }

    @Override // iga
    public final boolean e() {
        qz6 qz6Var = this.e;
        return qz6Var != null && qz6Var.e();
    }

    @Override // iga
    public final long g() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.g();
    }

    @Override // qz6
    public final long i(long j, x6a x6aVar) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.i(j, x6aVar);
    }

    @Override // qz6
    public final void k() {
        qz6 qz6Var = this.e;
        if (qz6Var != null) {
            qz6Var.k();
            return;
        }
        ai0 ai0Var = this.d;
        if (ai0Var != null) {
            ai0Var.k();
        }
    }

    @Override // qz6
    public final long l(long j) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.l(j);
    }

    @Override // qz6
    public final void m(long j) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        qz6Var.m(j);
    }

    @Override // hga
    public final void o(iga igaVar) {
        pz6 pz6Var = this.f;
        String str = wkc.a;
        pz6Var.o(this);
    }

    @Override // qz6
    public final long p() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.p();
    }

    @Override // qz6
    public final void q(pz6 pz6Var, long j) {
        this.f = pz6Var;
        qz6 qz6Var = this.e;
        if (qz6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            qz6Var.q(this, j2);
        }
    }

    @Override // qz6
    public final gac r() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.r();
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        qz6 qz6Var = this.e;
        return qz6Var != null && qz6Var.s(sg6Var);
    }

    @Override // iga
    public final long t() {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        return qz6Var.t();
    }

    @Override // iga
    public final void u(long j) {
        qz6 qz6Var = this.e;
        String str = wkc.a;
        qz6Var.u(j);
    }
}
