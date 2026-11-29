// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class in6 implements vv6, uv6 {
    public final s17 a;
    public final long b;
    public final oz6 c;
    public sh0 d;
    public vv6 e;
    public uv6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public in6(s17 s17Var, oz6 oz6Var, long j) {
        this.a = s17Var;
        this.c = oz6Var;
        this.b = j;
    }

    @Override // uv6
    public final void a(vv6 vv6Var) {
        uv6 uv6Var = this.f;
        String str = ifc.a;
        uv6Var.a(this);
    }

    public final void b(s17 s17Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        sh0 sh0Var = this.d;
        sh0Var.getClass();
        vv6 c = sh0Var.c(s17Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override // vv6
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.c(h84VarArr, zArr, tv9VarArr, zArr2, j);
    }

    @Override // vv6
    public final void d() {
        this.n = true;
        vv6 vv6Var = this.e;
        if (vv6Var != null) {
            vv6Var.d();
        }
    }

    @Override // bba
    public final boolean e() {
        vv6 vv6Var = this.e;
        return vv6Var != null && vv6Var.e();
    }

    @Override // bba
    public final long f() {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.f();
    }

    @Override // vv6
    public final long h(long j, t1a t1aVar) {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.h(j, t1aVar);
    }

    @Override // vv6
    public final void j() {
        vv6 vv6Var = this.e;
        if (vv6Var != null) {
            vv6Var.j();
            return;
        }
        sh0 sh0Var = this.d;
        if (sh0Var != null) {
            sh0Var.k();
        }
    }

    @Override // vv6
    public final long k(long j) {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.k(j);
    }

    @Override // vv6
    public final void l(long j) {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        vv6Var.l(j);
    }

    @Override // vv6
    public final long n() {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.n();
    }

    @Override // vv6
    public final void o(uv6 uv6Var, long j) {
        this.f = uv6Var;
        vv6 vv6Var = this.e;
        if (vv6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            vv6Var.o(this, j2);
        }
    }

    @Override // vv6
    public final v4c q() {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.q();
    }

    @Override // aba
    public final void r(bba bbaVar) {
        uv6 uv6Var = this.f;
        String str = ifc.a;
        uv6Var.r(this);
    }

    @Override // bba
    public final boolean s(wc6 wc6Var) {
        vv6 vv6Var = this.e;
        return vv6Var != null && vv6Var.s(wc6Var);
    }

    @Override // bba
    public final long t() {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        return vv6Var.t();
    }

    @Override // bba
    public final void u(long j) {
        vv6 vv6Var = this.e;
        String str = ifc.a;
        vv6Var.u(j);
    }
}
