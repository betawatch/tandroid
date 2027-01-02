// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tye implements hv6, gv6 {
    public final hv6 a;
    public final long b;
    public gv6 c;

    public tye(hv6 hv6Var, long j) {
        this.a = hv6Var;
        this.b = j;
    }

    @Override // gv6
    public final void a(hv6 hv6Var) {
        gv6 gv6Var = this.c;
        gv6Var.getClass();
        gv6Var.a(this);
    }

    @Override // hv6
    public final long b(long j) {
        long j2 = this.b;
        long b = this.a.b(j == Long.MIN_VALUE ? Long.MIN_VALUE : j - j2);
        if (b == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return b + j2;
    }

    @Override // o7a
    public final boolean d() {
        return this.a.d();
    }

    @Override // hv6
    public final long f(z64[] z64VarArr, boolean[] zArr, ss9[] ss9VarArr, boolean[] zArr2, long j) {
        ss9[] ss9VarArr2 = new ss9[ss9VarArr.length];
        int i = 0;
        while (true) {
            ss9 ss9Var = null;
            if (i >= ss9VarArr.length) {
                break;
            }
            sye syeVar = (sye) ss9VarArr[i];
            if (syeVar != null) {
                ss9Var = syeVar.a;
            }
            ss9VarArr2[i] = ss9Var;
            i++;
        }
        hv6 hv6Var = this.a;
        long j2 = this.b;
        long f = hv6Var.f(z64VarArr, zArr, ss9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < ss9VarArr.length; i2++) {
            ss9 ss9Var2 = ss9VarArr2[i2];
            if (ss9Var2 == null) {
                ss9VarArr[i2] = null;
            } else {
                ss9 ss9Var3 = ss9VarArr[i2];
                if (ss9Var3 == null || ((sye) ss9Var3).a != ss9Var2) {
                    ss9VarArr[i2] = new sye(ss9Var2, j2);
                }
            }
        }
        return f + j2;
    }

    @Override // hv6
    public final void g() {
        String str = ojf.a;
        this.a.g();
    }

    @Override // o7a
    public final long h() {
        long h = this.a.h();
        if (h == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return h + this.b;
    }

    @Override // hv6
    public final long i(long j, ry9 ry9Var) {
        long j2 = this.b;
        return this.a.i(j - j2, ry9Var) + j2;
    }

    @Override // hv6
    public final void k() {
        this.a.k();
    }

    @Override // hv6
    public final long l(long j) {
        long j2 = this.b;
        return this.a.l(j - j2) + j2;
    }

    @Override // hv6
    public final void m(long j) {
        this.a.m(j - this.b);
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        gv6 gv6Var = this.c;
        gv6Var.getClass();
        gv6Var.n(this);
    }

    @Override // hv6
    public final long p() {
        long p = this.a.p();
        if (p == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p + this.b;
    }

    @Override // hv6
    public final void q(gv6 gv6Var, long j) {
        this.c = gv6Var;
        this.a.q(this, j - this.b);
    }

    @Override // hv6
    public final m8f r() {
        return this.a.r();
    }

    @Override // o7a
    public final boolean s(gc6 gc6Var) {
        fc6 fc6Var = new fc6();
        long j = gc6Var.a;
        fc6Var.b = gc6Var.b;
        fc6Var.c = gc6Var.c;
        fc6Var.a = j - this.b;
        return this.a.s(new gc6(fc6Var));
    }

    @Override // o7a
    public final long t() {
        long t = this.a.t();
        if (t == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return t + this.b;
    }

    @Override // o7a
    public final void u(long j) {
        this.a.u(j - this.b);
    }
}
