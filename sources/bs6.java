// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bs6 implements c07, b07 {
    public final z57 a;
    public final long b;
    public final v37 c;
    public bi0 d;
    public c07 e;
    public b07 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public bs6(z57 z57Var, v37 v37Var, long j) {
        this.a = z57Var;
        this.c = v37Var;
        this.b = j;
    }

    @Override // b07
    public final void a(c07 c07Var) {
        b07 b07Var = this.f;
        String str = nmc.a;
        b07Var.a(this);
    }

    public final void b(z57 z57Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        bi0 bi0Var = this.d;
        bi0Var.getClass();
        c07 c = bi0Var.c(z57Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.f();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // hha
    public final void c(iha ihaVar) {
        b07 b07Var = this.f;
        String str = nmc.a;
        b07Var.c(this);
    }

    @Override // iha
    public final boolean d() {
        c07 c07Var = this.e;
        return c07Var != null && c07Var.d();
    }

    @Override // c07
    public final long e(ca4[] ca4VarArr, boolean[] zArr, x1a[] x1aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.e(ca4VarArr, zArr, x1aVarArr, zArr2, j);
    }

    @Override // c07
    public final void f() {
        this.n = true;
        c07 c07Var = this.e;
        if (c07Var != null) {
            c07Var.f();
        }
    }

    @Override // iha
    public final long g() {
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.g();
    }

    @Override // c07
    public final long h(long j, y7a y7aVar) {
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.h(j, y7aVar);
    }

    @Override // c07
    public final void k() {
        c07 c07Var = this.e;
        if (c07Var != null) {
            c07Var.k();
            return;
        }
        bi0 bi0Var = this.d;
        if (bi0Var != null) {
            bi0Var.k();
        }
    }

    @Override // c07
    public final long m(long j) {
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.m(j);
    }

    @Override // c07
    public final void n(long j) {
        c07 c07Var = this.e;
        String str = nmc.a;
        c07Var.n(j);
    }

    @Override // c07
    public final long p() {
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.p();
    }

    @Override // c07
    public final void q(b07 b07Var, long j) {
        this.f = b07Var;
        c07 c07Var = this.e;
        if (c07Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            c07Var.q(this, j2);
        }
    }

    @Override // c07
    public final acc s() {
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.s();
    }

    @Override // iha
    public final boolean u(ph6 ph6Var) {
        c07 c07Var = this.e;
        return c07Var != null && c07Var.u(ph6Var);
    }

    @Override // iha
    public final long v() {
        c07 c07Var = this.e;
        String str = nmc.a;
        return c07Var.v();
    }

    @Override // iha
    public final void w(long j) {
        c07 c07Var = this.e;
        String str = nmc.a;
        c07Var.w(j);
    }
}
