// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ds6 implements f07, e07 {
    public final a67 a;
    public final long b;
    public final bl2 c;
    public ri0 d;
    public f07 e;
    public e07 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public ds6(a67 a67Var, bl2 bl2Var, long j) {
        this.a = a67Var;
        this.c = bl2Var;
        this.b = j;
    }

    public final void a(a67 a67Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ri0 ri0Var = this.d;
        ri0Var.getClass();
        f07 c = ri0Var.c(a67Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.h();
        }
        if (this.f != null) {
            this.e.r(this, j);
        }
    }

    @Override // f07
    public final long b(long j) {
        f07 f07Var = this.e;
        if (f07Var != null) {
            return f07Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    @Override // e07
    public final void d(f07 f07Var) {
        e07 e07Var = this.f;
        String str = t7f.a;
        e07Var.d(this);
    }

    @Override // oga
    public final boolean f() {
        f07 f07Var = this.e;
        return f07Var != null && f07Var.f();
    }

    @Override // f07
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.g(ra4VarArr, zArr, f1aVarArr, zArr2, j);
    }

    @Override // f07
    public final void h() {
        this.n = true;
        f07 f07Var = this.e;
        if (f07Var != null) {
            f07Var.h();
        }
    }

    @Override // oga
    public final long j() {
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.j();
    }

    @Override // f07
    public final long k(long j, g7a g7aVar) {
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.k(j, g7aVar);
    }

    @Override // f07
    public final void l() {
        f07 f07Var = this.e;
        if (f07Var != null) {
            f07Var.l();
            return;
        }
        ri0 ri0Var = this.d;
        if (ri0Var != null) {
            ri0Var.k();
        }
    }

    @Override // f07
    public final long m(long j) {
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.m(j);
    }

    @Override // f07
    public final void n(long j) {
        f07 f07Var = this.e;
        String str = t7f.a;
        f07Var.n(j);
    }

    @Override // nga
    public final void p(oga ogaVar) {
        e07 e07Var = this.f;
        String str = t7f.a;
        e07Var.p(this);
    }

    @Override // f07
    public final long q() {
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.q();
    }

    @Override // f07
    public final void r(e07 e07Var, long j) {
        this.f = e07Var;
        f07 f07Var = this.e;
        if (f07Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            f07Var.r(this, j2);
        }
    }

    @Override // f07
    public final xwe s() {
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.s();
    }

    @Override // oga
    public final boolean t(sh6 sh6Var) {
        f07 f07Var = this.e;
        return f07Var != null && f07Var.t(sh6Var);
    }

    @Override // oga
    public final long u() {
        f07 f07Var = this.e;
        String str = t7f.a;
        return f07Var.u();
    }

    @Override // oga
    public final void v(long j) {
        f07 f07Var = this.e;
        String str = t7f.a;
        f07Var.v(j);
    }
}
