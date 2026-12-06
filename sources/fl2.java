// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fl2 implements ly6, ky6 {
    public final ly6 a;
    public ky6 b;
    public el2[] c = new el2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public hl2 s;

    public fl2(ly6 ly6Var, boolean z, long j, long j2, int i) {
        this.a = ly6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // ky6
    public final void a(ly6 ly6Var) {
        if (this.s != null) {
            return;
        }
        ky6 ky6Var = this.b;
        ky6Var.getClass();
        ky6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // ly6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(j94[] j94VarArr, boolean[] zArr, c0a[] c0aVarArr, boolean[] zArr2, long j) {
        boolean z;
        j94 j94Var;
        this.c = new el2[c0aVarArr.length];
        c0a[] c0aVarArr2 = new c0a[c0aVarArr.length];
        int i = 0;
        while (true) {
            c0a c0aVar = null;
            if (i >= c0aVarArr.length) {
                break;
            }
            el2[] el2VarArr = this.c;
            el2 el2Var = (el2) c0aVarArr[i];
            el2VarArr[i] = el2Var;
            if (el2Var != null) {
                c0aVar = el2Var.a;
            }
            c0aVarArr2[i] = c0aVar;
            i++;
        }
        long c = this.a.c(j94VarArr, zArr, c0aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= c0aVarArr.length) {
                break;
            }
            c0a c0aVar2 = c0aVarArr2[i2];
            el2[] el2VarArr2 = this.c;
            if (c0aVar2 == null) {
                el2VarArr2[i2] = null;
            } else {
                el2 el2Var2 = el2VarArr2[i2];
                if (el2Var2 == null || el2Var2.a != c0aVar2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (j94Var = j94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            or4 n = j94Var.n();
                            z = !al7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    el2[] el2VarArr3 = this.c;
                    c0a c0aVar3 = c0aVarArr2[i2];
                    c0aVar3.getClass();
                    el2VarArr3[i2] = new el2(this, c0aVar3, z3);
                    z2 |= z3;
                }
            }
            c0aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // ly6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // nfa
    public final boolean e() {
        return this.a.e();
    }

    @Override // nfa
    public final long g() {
        long g = this.a.g();
        if (g != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || g < j) {
                return g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // ly6
    public final long h(long j, d6a d6aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = dkc.j(d6aVar.a, 0L, j - j2);
        long j4 = d6aVar.b;
        long j5 = this.r;
        long j6 = dkc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != d6aVar.a || j6 != d6aVar.b) {
            d6aVar = new d6a(j3, j6);
        }
        return this.a.h(j, d6aVar);
    }

    @Override // ly6
    public final void j() {
        hl2 hl2Var = this.s;
        if (hl2Var != null) {
            throw hl2Var;
        }
        this.a.j();
    }

    @Override // ly6
    public final long k(long j) {
        this.d = -9223372036854775807L;
        for (el2 el2Var : this.c) {
            if (el2Var != null) {
                el2Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(k, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // ly6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // ly6
    public final long n() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long n = n();
            return n != -9223372036854775807L ? n : j;
        }
        long n2 = this.a.n();
        if (n2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(n2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.h) {
                this.h = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override // ly6
    public final void o(ky6 ky6Var, long j) {
        this.b = ky6Var;
        this.a.o(this, j);
    }

    @Override // ly6
    public final m9c p() {
        return this.a.p();
    }

    @Override // mfa
    public final void q(nfa nfaVar) {
        ky6 ky6Var = this.b;
        ky6Var.getClass();
        ky6Var.q(this);
    }

    @Override // nfa
    public final boolean r(nf6 nf6Var) {
        return this.a.r(nf6Var);
    }

    @Override // nfa
    public final long s() {
        long s = this.a.s();
        if (s != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || s < j) {
                return s;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // nfa
    public final void t(long j) {
        this.a.t(j);
    }
}
