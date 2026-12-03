// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hp6 implements tx6, sx6 {
    public final r37 a;
    public final long b;
    public final n17 c;
    public ph0 d;
    public tx6 e;
    public sx6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public hp6(r37 r37Var, n17 n17Var, long j) {
        this.a = r37Var;
        this.c = n17Var;
        this.b = j;
    }

    @Override // sx6
    public final void a(tx6 tx6Var) {
        sx6 sx6Var = this.f;
        String str = gic.a;
        sx6Var.a(this);
    }

    public final void b(r37 r37Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ph0 ph0Var = this.d;
        ph0Var.getClass();
        tx6 c = ph0Var.c(r37Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override // tx6
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.c(f94VarArr, zArr, jy9VarArr, zArr2, j);
    }

    @Override // tx6
    public final void d() {
        this.n = true;
        tx6 tx6Var = this.e;
        if (tx6Var != null) {
            tx6Var.d();
        }
    }

    @Override // uda
    public final long e() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.e();
    }

    @Override // uda
    public final boolean f() {
        tx6 tx6Var = this.e;
        return tx6Var != null && tx6Var.f();
    }

    @Override // tx6
    public final long h(long j, k4a k4aVar) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.h(j, k4aVar);
    }

    @Override // tx6
    public final void j() {
        tx6 tx6Var = this.e;
        if (tx6Var != null) {
            tx6Var.j();
            return;
        }
        ph0 ph0Var = this.d;
        if (ph0Var != null) {
            ph0Var.k();
        }
    }

    @Override // tx6
    public final long k(long j) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.k(j);
    }

    @Override // tx6
    public final void l(long j) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        tx6Var.l(j);
    }

    @Override // tx6
    public final long n() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.n();
    }

    @Override // tx6
    public final void o(sx6 sx6Var, long j) {
        this.f = sx6Var;
        tx6 tx6Var = this.e;
        if (tx6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            tx6Var.o(this, j2);
        }
    }

    @Override // tx6
    public final r7c q() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.q();
    }

    @Override // uda
    public final boolean r(we6 we6Var) {
        tx6 tx6Var = this.e;
        return tx6Var != null && tx6Var.r(we6Var);
    }

    @Override // uda
    public final long s() {
        tx6 tx6Var = this.e;
        String str = gic.a;
        return tx6Var.s();
    }

    @Override // tda
    public final void t(uda udaVar) {
        sx6 sx6Var = this.f;
        String str = gic.a;
        sx6Var.t(this);
    }

    @Override // uda
    public final void u(long j) {
        tx6 tx6Var = this.e;
        String str = gic.a;
        tx6Var.u(j);
    }
}
