// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ip6 implements ux6, tx6 {
    public final s37 a;
    public final long b;
    public final o17 c;
    public ph0 d;
    public ux6 e;
    public tx6 f;
    public long h = -9223372036854775807L;
    public boolean n;

    public ip6(s37 s37Var, o17 o17Var, long j) {
        this.a = s37Var;
        this.c = o17Var;
        this.b = j;
    }

    @Override // tx6
    public final void a(ux6 ux6Var) {
        tx6 tx6Var = this.f;
        String str = hic.a;
        tx6Var.a(this);
    }

    public final void b(s37 s37Var) {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = this.b;
        }
        ph0 ph0Var = this.d;
        ph0Var.getClass();
        ux6 c = ph0Var.c(s37Var, this.c, j);
        this.e = c;
        if (this.n) {
            c.d();
        }
        if (this.f != null) {
            this.e.o(this, j);
        }
    }

    @Override // ux6
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        long j2 = this.h;
        if (j2 != -9223372036854775807L && j == this.b) {
            j = j2;
        }
        this.h = -9223372036854775807L;
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.c(f94VarArr, zArr, ky9VarArr, zArr2, j);
    }

    @Override // ux6
    public final void d() {
        this.n = true;
        ux6 ux6Var = this.e;
        if (ux6Var != null) {
            ux6Var.d();
        }
    }

    @Override // vda
    public final long e() {
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.e();
    }

    @Override // vda
    public final boolean f() {
        ux6 ux6Var = this.e;
        return ux6Var != null && ux6Var.f();
    }

    @Override // ux6
    public final long h(long j, l4a l4aVar) {
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.h(j, l4aVar);
    }

    @Override // ux6
    public final void j() {
        ux6 ux6Var = this.e;
        if (ux6Var != null) {
            ux6Var.j();
            return;
        }
        ph0 ph0Var = this.d;
        if (ph0Var != null) {
            ph0Var.k();
        }
    }

    @Override // ux6
    public final long k(long j) {
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.k(j);
    }

    @Override // ux6
    public final void l(long j) {
        ux6 ux6Var = this.e;
        String str = hic.a;
        ux6Var.l(j);
    }

    @Override // ux6
    public final long n() {
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.n();
    }

    @Override // ux6
    public final void o(tx6 tx6Var, long j) {
        this.f = tx6Var;
        ux6 ux6Var = this.e;
        if (ux6Var != null) {
            long j2 = this.h;
            if (j2 == -9223372036854775807L) {
                j2 = this.b;
            }
            ux6Var.o(this, j2);
        }
    }

    @Override // ux6
    public final s7c q() {
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.q();
    }

    @Override // vda
    public final boolean r(xe6 xe6Var) {
        ux6 ux6Var = this.e;
        return ux6Var != null && ux6Var.r(xe6Var);
    }

    @Override // vda
    public final long s() {
        ux6 ux6Var = this.e;
        String str = hic.a;
        return ux6Var.s();
    }

    @Override // uda
    public final void t(vda vdaVar) {
        tx6 tx6Var = this.f;
        String str = hic.a;
        tx6Var.t(this);
    }

    @Override // vda
    public final void u(long j) {
        ux6 ux6Var = this.e;
        String str = hic.a;
        ux6Var.u(j);
    }
}
