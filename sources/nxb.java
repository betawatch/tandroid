// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class nxb implements tx6, sx6 {
    public final tx6 a;
    public final long b;
    public sx6 c;

    public nxb(tx6 tx6Var, long j) {
        this.a = tx6Var;
        this.b = j;
    }

    @Override // sx6
    public final void a(tx6 tx6Var) {
        sx6 sx6Var = this.c;
        sx6Var.getClass();
        sx6Var.a(this);
    }

    @Override // tx6
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        jy9[] jy9VarArr2 = new jy9[jy9VarArr.length];
        int i = 0;
        while (true) {
            jy9 jy9Var = null;
            if (i >= jy9VarArr.length) {
                break;
            }
            mxb mxbVar = (mxb) jy9VarArr[i];
            if (mxbVar != null) {
                jy9Var = mxbVar.a;
            }
            jy9VarArr2[i] = jy9Var;
            i++;
        }
        tx6 tx6Var = this.a;
        long j2 = this.b;
        long c = tx6Var.c(f94VarArr, zArr, jy9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < jy9VarArr.length; i2++) {
            jy9 jy9Var2 = jy9VarArr2[i2];
            if (jy9Var2 == null) {
                jy9VarArr[i2] = null;
            } else {
                jy9 jy9Var3 = jy9VarArr[i2];
                if (jy9Var3 == null || ((mxb) jy9Var3).a != jy9Var2) {
                    jy9VarArr[i2] = new mxb(jy9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override // tx6
    public final void d() {
        String str = gic.a;
        this.a.d();
    }

    @Override // uda
    public final long e() {
        long e = this.a.e();
        if (e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e + this.b;
    }

    @Override // uda
    public final boolean f() {
        return this.a.f();
    }

    @Override // tx6
    public final long h(long j, k4a k4aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, k4aVar) + j2;
    }

    @Override // tx6
    public final void j() {
        this.a.j();
    }

    @Override // tx6
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // tx6
    public final void l(long j) {
        this.a.l(j - this.b);
    }

    @Override // tx6
    public final long n() {
        long n = this.a.n();
        if (n == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return n + this.b;
    }

    @Override // tx6
    public final void o(sx6 sx6Var, long j) {
        this.c = sx6Var;
        this.a.o(this, j - this.b);
    }

    @Override // tx6
    public final r7c q() {
        return this.a.q();
    }

    @Override // uda
    public final boolean r(we6 we6Var) {
        ve6 ve6Var = new ve6();
        long j = we6Var.a;
        ve6Var.b = we6Var.b;
        ve6Var.c = we6Var.c;
        ve6Var.a = j - this.b;
        return this.a.r(new we6(ve6Var));
    }

    @Override // uda
    public final long s() {
        long s = this.a.s();
        if (s == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s + this.b;
    }

    @Override // tda
    public final void t(uda udaVar) {
        sx6 sx6Var = this.c;
        sx6Var.getClass();
        sx6Var.t(this);
    }

    @Override // uda
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
