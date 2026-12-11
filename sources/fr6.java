// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class fr6 implements ez6, dz6 {
    public final b57 a;
    public final long b;
    public final x27 c;
    public bi0 d;
    public ez6 e;
    public dz6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public fr6(b57 b57Var, x27 x27Var, long j) {
        this.a = b57Var;
        this.c = x27Var;
        this.b = j;
    }

    @Override // dz6
    public final void a(ez6 ez6Var) {
        dz6 dz6Var = this.f;
        String str = nkc.a;
        dz6Var.a(this);
    }

    public final void b(b57 b57Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        bi0 bi0Var = this.d;
        bi0Var.getClass();
        ez6 c = bi0Var.c(b57Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.p(this, j);
        }
    }

    @Override // ez6
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.c(m94VarArr, zArr, o0aVarArr, zArr2, j);
    }

    @Override // ez6
    public final void d() {
        this.n = true;
        ez6 ez6Var = this.e;
        if (ez6Var != null) {
            ez6Var.d();
        }
    }

    @Override // aga
    public final long e() {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.e();
    }

    @Override // zfa
    public final void f(aga agaVar) {
        dz6 dz6Var = this.f;
        String str = nkc.a;
        dz6Var.f(this);
    }

    @Override // aga
    public final boolean g() {
        ez6 ez6Var = this.e;
        return ez6Var != null && ez6Var.g();
    }

    @Override // ez6
    public final long i(long j, r6a r6aVar) {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.i(j, r6aVar);
    }

    @Override // ez6
    public final void k() {
        ez6 ez6Var = this.e;
        if (ez6Var != null) {
            ez6Var.k();
            return;
        }
        bi0 bi0Var = this.d;
        if (bi0Var != null) {
            bi0Var.k();
        }
    }

    @Override // ez6
    public final long l(long j) {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.l(j);
    }

    @Override // ez6
    public final void m(long j) {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        ez6Var.m(j);
    }

    @Override // ez6
    public final long o() {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.o();
    }

    @Override // ez6
    public final void p(dz6 dz6Var, long j) {
        this.f = dz6Var;
        ez6 ez6Var = this.e;
        if (ez6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            ez6Var.p(this, j2);
        }
    }

    @Override // ez6
    public final aac q() {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.q();
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        ez6 ez6Var = this.e;
        return ez6Var != null && ez6Var.s(rg6Var);
    }

    @Override // aga
    public final long t() {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        return ez6Var.t();
    }

    @Override // aga
    public final void u(long j) {
        ez6 ez6Var = this.e;
        String str = nkc.a;
        ez6Var.u(j);
    }
}
