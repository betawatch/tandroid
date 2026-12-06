// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lzb implements ly6, ky6 {
    public final ly6 a;
    public final long b;
    public ky6 c;

    public lzb(ly6 ly6Var, long j) {
        this.a = ly6Var;
        this.b = j;
    }

    @Override // ky6
    public final void a(ly6 ly6Var) {
        ky6 ky6Var = this.c;
        ky6Var.getClass();
        ky6Var.a(this);
    }

    @Override // ly6
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        c0a[] c0aVarArr2 = new c0a[c0aVarArr.length];
        int i = 0;
        while (true) {
            c0a c0aVar = null;
            if (i >= c0aVarArr.length) {
                break;
            }
            kzb kzbVar = (kzb) c0aVarArr[i];
            if (kzbVar != null) {
                c0aVar = kzbVar.a;
            }
            c0aVarArr2[i] = c0aVar;
            i++;
        }
        ly6 ly6Var = this.a;
        long j2 = this.b;
        long c = ly6Var.c(j94VarArr, zArr, c0aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < c0aVarArr.length; i2++) {
            c0a c0aVar2 = c0aVarArr2[i2];
            if (c0aVar2 == null) {
                c0aVarArr[i2] = null;
            } else {
                c0a c0aVar3 = c0aVarArr[i2];
                if (c0aVar3 == null || ((kzb) c0aVar3).a != c0aVar2) {
                    c0aVarArr[i2] = new kzb(c0aVar2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override // ly6
    public final void d() {
        String str = dkc.a;
        this.a.d();
    }

    @Override // nfa
    public final boolean e() {
        return this.a.e();
    }

    @Override // nfa
    public final long g() {
        long g = this.a.g();
        if (g == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return g + this.b;
    }

    @Override // ly6
    public final long h(long j, d6a d6aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, d6aVar) + j2;
    }

    @Override // ly6
    public final void j() {
        this.a.j();
    }

    @Override // ly6
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // ly6
    public final void l(long j) {
        this.a.l(j - this.b);
    }

    @Override // ly6
    public final long n() {
        long n = this.a.n();
        if (n == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return n + this.b;
    }

    @Override // ly6
    public final void o(ky6 ky6Var, long j) {
        this.c = ky6Var;
        this.a.o(this, j - this.b);
    }

    @Override // ly6
    public final m9c p() {
        return this.a.p();
    }

    @Override // mfa
    public final void q(nfa nfaVar) {
        ky6 ky6Var = this.c;
        ky6Var.getClass();
        ky6Var.q(this);
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        mf6 mf6Var = new mf6();
        long j = nf6Var.a;
        mf6Var.b = nf6Var.b;
        mf6Var.c = nf6Var.c;
        mf6Var.a = j - this.b;
        return this.a.r(new nf6(mf6Var));
    }

    @Override // nfa
    public final long s() {
        long s = this.a.s();
        if (s == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s + this.b;
    }

    @Override // nfa
    public final void t(long j) {
        this.a.t(j - this.b);
    }
}
