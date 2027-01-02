// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jn6 implements hv6, gv6 {
    public final c17 a;
    public final long b;
    public final qg2 c;
    public ki0 d;
    public hv6 e;
    public gv6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public jn6(c17 c17Var, qg2 qg2Var, long j) {
        this.a = c17Var;
        this.c = qg2Var;
        this.b = j;
    }

    @Override // gv6
    public final void a(hv6 hv6Var) {
        gv6 gv6Var = this.f;
        String str = ojf.a;
        gv6Var.a(this);
    }

    @Override // hv6
    public final long b(long j) {
        hv6 hv6Var = this.e;
        if (hv6Var != null) {
            return hv6Var.b(j);
        }
        return Long.MIN_VALUE;
    }

    public final void c(c17 c17Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ki0 ki0Var = this.d;
        ki0Var.getClass();
        hv6 c = ki0Var.c(c17Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.g();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // o7a
    public final boolean d() {
        hv6 hv6Var = this.e;
        return hv6Var != null && hv6Var.d();
    }

    @Override // hv6
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.f(z64VarArr, zArr, ss9VarArr, zArr2, j);
    }

    @Override // hv6
    public final void g() {
        this.n = true;
        hv6 hv6Var = this.e;
        if (hv6Var != null) {
            hv6Var.g();
        }
    }

    @Override // o7a
    public final long h() {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.h();
    }

    @Override // hv6
    public final long i(long j, ry9 ry9Var) {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.i(j, ry9Var);
    }

    @Override // hv6
    public final void k() {
        hv6 hv6Var = this.e;
        if (hv6Var != null) {
            hv6Var.k();
            return;
        }
        ki0 ki0Var = this.d;
        if (ki0Var != null) {
            ki0Var.k();
        }
    }

    @Override // hv6
    public final long l(long j) {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.l(j);
    }

    @Override // hv6
    public final void m(long j) {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        hv6Var.m(j);
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        gv6 gv6Var = this.f;
        String str = ojf.a;
        gv6Var.n(this);
    }

    @Override // hv6
    public final long p() {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.p();
    }

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        this.f = gv6Var;
        hv6 hv6Var = this.e;
        if (hv6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            hv6Var.q(this, j2);
        }
    }

    @Override // hv6
    public final m8f r() {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.r();
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        hv6 hv6Var = this.e;
        return hv6Var != null && hv6Var.s(gc6Var);
    }

    @Override // o7a
    public final long t() {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        return hv6Var.t();
    }

    @Override // o7a
    public final void u(long j) {
        hv6 hv6Var = this.e;
        String str = ojf.a;
        hv6Var.u(j);
    }
}
