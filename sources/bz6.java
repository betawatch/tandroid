// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bz6 implements c77, b77 {
    public final xc7 a;
    public final long b;
    public final t63 c;
    public kj0 d;
    public c77 e;
    public b77 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public bz6(xc7 xc7Var, t63 t63Var, long j) {
        this.a = xc7Var;
        this.c = t63Var;
        this.b = j;
    }

    public final void a(xc7 xc7Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        kj0 kj0Var = this.d;
        kj0Var.getClass();
        c77 c = kj0Var.c(xc7Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.g();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // qqa
    public final void b0(rqa rqaVar) {
        b77 b77Var = this.f;
        String str = ghe.a;
        b77Var.b0(this);
    }

    @Override // c77
    public final long c(long j) {
        c77 c77Var = this.e;
        if (c77Var != null) {
            return c77Var.c(j);
        }
        return Long.MIN_VALUE;
    }

    @Override // c77
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.e(ge4VarArr, zArr, uaaVarArr, zArr2, j);
    }

    @Override // rqa
    public final boolean f() {
        c77 c77Var = this.e;
        return c77Var != null && c77Var.f();
    }

    @Override // c77
    public final void g() {
        this.n = true;
        c77 c77Var = this.e;
        if (c77Var != null) {
            c77Var.g();
        }
    }

    @Override // rqa
    public final long h() {
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.h();
    }

    @Override // c77
    public final long i(long j, bha bhaVar) {
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.i(j, bhaVar);
    }

    @Override // c77
    public final void k() {
        c77 c77Var = this.e;
        if (c77Var != null) {
            c77Var.k();
            return;
        }
        kj0 kj0Var = this.d;
        if (kj0Var != null) {
            kj0Var.k();
        }
    }

    @Override // c77
    public final long l(long j) {
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.l(j);
    }

    @Override // c77
    public final void m(long j) {
        c77 c77Var = this.e;
        String str = ghe.a;
        c77Var.m(j);
    }

    @Override // c77
    public final long o() {
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.o();
    }

    @Override // c77
    public final void q(b77 b77Var, long j) {
        this.f = b77Var;
        c77 c77Var = this.e;
        if (c77Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            c77Var.q(this, j2);
        }
    }

    @Override // c77
    public final w5e r() {
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.r();
    }

    @Override // rqa
    public final boolean s(yn6 yn6Var) {
        c77 c77Var = this.e;
        return c77Var != null && c77Var.s(yn6Var);
    }

    @Override // rqa
    public final long t() {
        c77 c77Var = this.e;
        String str = ghe.a;
        return c77Var.t();
    }

    @Override // rqa
    public final void v(long j) {
        c77 c77Var = this.e;
        String str = ghe.a;
        c77Var.v(j);
    }

    @Override // b77
    public final void w(c77 c77Var) {
        b77 b77Var = this.f;
        String str = ghe.a;
        b77Var.w(this);
    }
}
