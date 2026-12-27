// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ny6 implements o67, n67 {
    public final jc7 a;
    public final long b;
    public final s63 c;
    public kj0 d;
    public o67 e;
    public n67 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public ny6(jc7 jc7Var, s63 s63Var, long j) {
        this.a = jc7Var;
        this.c = s63Var;
        this.b = j;
    }

    public final void a(jc7 jc7Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        kj0 kj0Var = this.d;
        kj0Var.getClass();
        o67 c = kj0Var.c(jc7Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.g();
        }
        if (this.f != null) {
            this.e.q(this, j);
        }
    }

    @Override // o67
    public final long c(long j) {
        o67 o67Var = this.e;
        if (o67Var != null) {
            return o67Var.c(j);
        }
        return Long.MIN_VALUE;
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        n67 n67Var = this.f;
        String str = ufe.a;
        n67Var.c0(this);
    }

    @Override // o67
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.e(fe4VarArr, zArr, v9aVarArr, zArr2, j);
    }

    @Override // spa
    public final boolean f() {
        o67 o67Var = this.e;
        return o67Var != null && o67Var.f();
    }

    @Override // o67
    public final void g() {
        this.n = true;
        o67 o67Var = this.e;
        if (o67Var != null) {
            o67Var.g();
        }
    }

    @Override // spa
    public final long h() {
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.h();
    }

    @Override // o67
    public final long i(long j, cga cgaVar) {
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.i(j, cgaVar);
    }

    @Override // o67
    public final void k() {
        o67 o67Var = this.e;
        if (o67Var != null) {
            o67Var.k();
            return;
        }
        kj0 kj0Var = this.d;
        if (kj0Var != null) {
            kj0Var.k();
        }
    }

    @Override // o67
    public final long l(long j) {
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.l(j);
    }

    @Override // o67
    public final void m(long j) {
        o67 o67Var = this.e;
        String str = ufe.a;
        o67Var.m(j);
    }

    @Override // o67
    public final long o() {
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.o();
    }

    @Override // o67
    public final void q(n67 n67Var, long j) {
        this.f = n67Var;
        o67 o67Var = this.e;
        if (o67Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            o67Var.q(this, j2);
        }
    }

    @Override // o67
    public final j4e r() {
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.r();
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        o67 o67Var = this.e;
        return o67Var != null && o67Var.s(wn6Var);
    }

    @Override // spa
    public final long t() {
        o67 o67Var = this.e;
        String str = ufe.a;
        return o67Var.t();
    }

    @Override // spa
    public final void v(long j) {
        o67 o67Var = this.e;
        String str = ufe.a;
        o67Var.v(j);
    }

    @Override // n67
    public final void w(o67 o67Var) {
        n67 n67Var = this.f;
        String str = ufe.a;
        n67Var.w(this);
    }
}
