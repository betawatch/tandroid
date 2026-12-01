// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class po6 implements cx6, bx6 {
    public final z27 a;
    public final long b;
    public final v07 c;
    public ch0 d;
    public cx6 e;
    public bx6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public po6(z27 z27Var, v07 v07Var, long j) {
        this.a = z27Var;
        this.c = v07Var;
        this.b = j;
    }

    @Override // bx6
    public final void a(cx6 cx6Var) {
        bx6 bx6Var = this.f;
        String str = jhc.a;
        bx6Var.a(this);
    }

    public final void b(z27 z27Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ch0 ch0Var = this.d;
        ch0Var.getClass();
        cx6 c = ch0Var.c(z27Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override // cx6
    public final long c(l84[] l84VarArr, boolean[] zArr, tx9[] tx9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.c(l84VarArr, zArr, tx9VarArr, zArr2, j);
    }

    @Override // cx6
    public final void d() {
        this.n = true;
        cx6 cx6Var = this.e;
        if (cx6Var != null) {
            cx6Var.d();
        }
    }

    @Override // fda
    public final long e() {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.e();
    }

    @Override // fda
    public final boolean f() {
        cx6 cx6Var = this.e;
        return cx6Var != null && cx6Var.f();
    }

    @Override // cx6
    public final long h(long j, u3a u3aVar) {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.h(j, u3aVar);
    }

    @Override // cx6
    public final void j() {
        cx6 cx6Var = this.e;
        if (cx6Var != null) {
            cx6Var.j();
            return;
        }
        ch0 ch0Var = this.d;
        if (ch0Var != null) {
            ch0Var.k();
        }
    }

    @Override // cx6
    public final long k(long j) {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.k(j);
    }

    @Override // cx6
    public final void l(long j) {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        cx6Var.l(j);
    }

    @Override // cx6
    public final long n() {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.n();
    }

    @Override // cx6
    public final void o(bx6 bx6Var, long j) {
        this.f = bx6Var;
        cx6 cx6Var = this.e;
        if (cx6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            cx6Var.o(this, j2);
        }
    }

    @Override // cx6
    public final x6c q() {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.q();
    }

    @Override // fda
    public final boolean r(de6 de6Var) {
        cx6 cx6Var = this.e;
        return cx6Var != null && cx6Var.r(de6Var);
    }

    @Override // fda
    public final long s() {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        return cx6Var.s();
    }

    @Override // fda
    public final void t(long j) {
        cx6 cx6Var = this.e;
        String str = jhc.a;
        cx6Var.t(j);
    }

    @Override // eda
    public final void z(fda fdaVar) {
        bx6 bx6Var = this.f;
        String str = jhc.a;
        bx6Var.z(this);
    }
}
