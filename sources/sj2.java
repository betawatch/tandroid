// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sj2 implements px6, ox6 {
    public final px6 a;
    public final boolean b;
    public ox6 c;
    public rj2[] d = new rj2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public uj2 w;
    public boolean x;

    public sj2(px6 px6Var, boolean z, long j, long j2, boolean z2) {
        this.a = px6Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void e(oj3 oj3Var, long j, long j2) {
        qq4 qq4Var = (qq4) oj3Var.c;
        qq4Var.getClass();
        int i = qq4Var.S;
        int i2 = qq4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        pq4 a = qq4Var.a();
        a.Q = i2;
        a.R = i;
        oj3Var.c = new qq4(a);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // px6
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            a7i.r(b == Long.MIN_VALUE || b == j2, "Period updating end positions not supported, %s!=%s", b, j2);
            this.x = b == j2;
        }
    }

    @Override // bca
    public final boolean d() {
        return this.a.d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // px6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long f(r84[] r84VarArr, boolean[] zArr, ax9[] ax9VarArr, boolean[] zArr2, long j) {
        boolean z;
        r84 r84Var;
        this.d = new rj2[ax9VarArr.length];
        ax9[] ax9VarArr2 = new ax9[ax9VarArr.length];
        int i = 0;
        while (true) {
            ax9 ax9Var = null;
            if (i >= ax9VarArr.length) {
                break;
            }
            rj2[] rj2VarArr = this.d;
            rj2 rj2Var = (rj2) ax9VarArr[i];
            rj2VarArr[i] = rj2Var;
            if (rj2Var != null) {
                ax9Var = rj2Var.a;
            }
            ax9VarArr2[i] = ax9Var;
            i++;
        }
        long f = this.a.f(r84VarArr, zArr, ax9VarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(f, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= ax9VarArr.length) {
                break;
            }
            ax9 ax9Var2 = ax9VarArr2[i2];
            rj2[] rj2VarArr2 = this.d;
            if (ax9Var2 == null) {
                rj2VarArr2[i2] = null;
            } else {
                rj2 rj2Var2 = rj2VarArr2[i2];
                if (rj2Var2 == null || rj2Var2.a != ax9Var2) {
                    if (a()) {
                        if (f < j) {
                            z = true;
                        } else if (f == 0 || (r84Var = r84VarArr[i2]) == null) {
                            z = false;
                        } else {
                            qq4 n = r84Var.n();
                            z = !rj7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    rj2[] rj2VarArr3 = this.d;
                    ax9 ax9Var3 = ax9VarArr2[i2];
                    ax9Var3.getClass();
                    rj2VarArr3[i2] = new rj2(this, ax9Var3, z3);
                    z2 |= z3;
                }
            }
            ax9VarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // px6
    public final void g() {
        this.h = true;
        this.a.g();
    }

    @Override // bca
    public final long h() {
        long h = this.a.h();
        if (!this.x) {
            if (h != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || h < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && h != Long.MIN_VALUE) {
            return Math.min(j2, h);
        }
        return h;
    }

    @Override // px6
    public final long i(long j, b3a b3aVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = pjf.k(b3aVar.a, 0L, j - j2);
        long j3 = b3aVar.b;
        long j4 = this.s;
        long k2 = pjf.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != b3aVar.a || k2 != b3aVar.b) {
            b3aVar = new b3a(k, k2);
        }
        return this.a.i(j, b3aVar);
    }

    @Override // px6
    public final void k() {
        uj2 uj2Var = this.w;
        if (uj2Var != null) {
            throw uj2Var;
        }
        this.a.k();
    }

    @Override // px6
    public final long l(long j) {
        this.e = -9223372036854775807L;
        for (rj2 rj2Var : this.d) {
            if (rj2Var != null) {
                rj2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // px6
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // px6
    public final long o() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long o = o();
            return o != -9223372036854775807L ? o : j;
        }
        long o2 = this.a.o();
        if (o2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(o2, j2);
            if (j3 != Long.MIN_VALUE) {
                max = Math.min(max, j3);
            }
            if (max != this.n) {
                this.n = max;
                return max;
            }
        }
        return -9223372036854775807L;
    }

    @Override // ox6
    public final void p(px6 px6Var) {
        if (this.w != null) {
            return;
        }
        ox6 ox6Var = this.c;
        ox6Var.getClass();
        ox6Var.p(this);
    }

    @Override // px6
    public final void q(ox6 ox6Var, long j) {
        this.c = ox6Var;
        this.a.q(this, j);
    }

    @Override // aca
    public final void r(bca bcaVar) {
        ox6 ox6Var = this.c;
        ox6Var.getClass();
        ox6Var.r(this);
    }

    @Override // px6
    public final j8f s() {
        return this.a.s();
    }

    @Override // bca
    public final boolean u(ie6 ie6Var) {
        return this.a.u(ie6Var);
    }

    @Override // bca
    public final long v() {
        long v = this.a.v();
        if (!this.x) {
            if (v != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || v < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && v != Long.MIN_VALUE) {
            return Math.min(j2, v);
        }
        return v;
    }

    @Override // bca
    public final void w(long j) {
        this.a.w(j);
    }
}
