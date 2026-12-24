// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jz6 implements j77, i77 {
    public final fd7 a;
    public final long b;
    public final b73 c;
    public nj0 d;
    public j77 e;
    public i77 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public jz6(fd7 fd7Var, b73 b73Var, long j) {
        this.a = fd7Var;
        this.c = b73Var;
        this.b = j;
    }

    @Override // yqa
    public final void R(zqa zqaVar) {
        i77 i77Var = this.f;
        String str = ayc.a;
        i77Var.R(this);
    }

    public final void a(fd7 fd7Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        nj0 nj0Var = this.d;
        nj0Var.getClass();
        j77 c = nj0Var.c(fd7Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.e();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // j77
    public final long b(long j) {
        j77 j77Var = this.e;
        if (j77Var != null) {
            return j77Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    @Override // j77
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.d(ne4VarArr, zArr, cbaVarArr, zArr2, j);
    }

    @Override // j77
    public final void e() {
        this.n = true;
        j77 j77Var = this.e;
        if (j77Var != null) {
            j77Var.e();
        }
    }

    @Override // zqa
    public final boolean f() {
        j77 j77Var = this.e;
        return j77Var != null && j77Var.f();
    }

    @Override // zqa
    public final long h() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.h();
    }

    @Override // j77
    public final long i(long j, jha jhaVar) {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.i(j, jhaVar);
    }

    @Override // j77
    public final void k() {
        j77 j77Var = this.e;
        if (j77Var != null) {
            j77Var.k();
            return;
        }
        nj0 nj0Var = this.d;
        if (nj0Var != null) {
            nj0Var.k();
        }
    }

    @Override // j77
    public final long m(long j) {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.m(j);
    }

    @Override // j77
    public final void n(long j) {
        j77 j77Var = this.e;
        String str = ayc.a;
        j77Var.n(j);
    }

    @Override // j77
    public final long p() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.p();
    }

    @Override // j77
    public final void q(i77 i77Var, long j) {
        this.f = i77Var;
        j77 j77Var = this.e;
        if (j77Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            j77Var.q(this, j2);
        }
    }

    @Override // i77
    public final void r(j77 j77Var) {
        i77 i77Var = this.f;
        String str = ayc.a;
        i77Var.r(this);
    }

    @Override // j77
    public final smc s() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.s();
    }

    @Override // zqa
    public final boolean t(fo6 fo6Var) {
        j77 j77Var = this.e;
        return j77Var != null && j77Var.t(fo6Var);
    }

    @Override // zqa
    public final long v() {
        j77 j77Var = this.e;
        String str = ayc.a;
        return j77Var.v();
    }

    @Override // zqa
    public final void w(long j) {
        j77 j77Var = this.e;
        String str = ayc.a;
        j77Var.w(j);
    }
}
