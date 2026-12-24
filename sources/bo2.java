// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bo2 implements j77, i77 {
    public final j77 a;
    public final boolean b;
    public i77 c;
    public ao2[] d = new ao2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public do2 w;
    public boolean x;

    public bo2(j77 j77Var, boolean z, long j, long j2, boolean z2) {
        this.a = j77Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void g(aj4 aj4Var, long j, long j2) {
        ix4 ix4Var = (ix4) aj4Var.c;
        ix4Var.getClass();
        int i = ix4Var.S;
        int i2 = ix4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        hx4 a = ix4Var.a();
        a.Q = i2;
        a.R = i;
        aj4Var.c = new ix4(a);
    }

    @Override // yqa
    public final void R(zqa zqaVar) {
        i77 i77Var = this.c;
        i77Var.getClass();
        i77Var.R(this);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // j77
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            alf.r(b == Long.MIN_VALUE || b == j2, "Period updating end positions not supported, %s!=%s", b, j2);
            this.x = b == j2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // j77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long d(ne4[] ne4VarArr, boolean[] zArr, cba[] cbaVarArr, boolean[] zArr2, long j) {
        boolean z;
        ne4 ne4Var;
        this.d = new ao2[cbaVarArr.length];
        cba[] cbaVarArr2 = new cba[cbaVarArr.length];
        int i = 0;
        while (true) {
            cba cbaVar = null;
            if (i >= cbaVarArr.length) {
                break;
            }
            ao2[] ao2VarArr = this.d;
            ao2 ao2Var = (ao2) cbaVarArr[i];
            ao2VarArr[i] = ao2Var;
            if (ao2Var != null) {
                cbaVar = ao2Var.a;
            }
            cbaVarArr2[i] = cbaVar;
            i++;
        }
        long d = this.a.d(ne4VarArr, zArr, cbaVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(d, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= cbaVarArr.length) {
                break;
            }
            cba cbaVar2 = cbaVarArr2[i2];
            ao2[] ao2VarArr2 = this.d;
            if (cbaVar2 == null) {
                ao2VarArr2[i2] = null;
            } else {
                ao2 ao2Var2 = ao2VarArr2[i2];
                if (ao2Var2 == null || ao2Var2.a != cbaVar2) {
                    if (a()) {
                        if (d < j) {
                            z = true;
                        } else if (d == 0 || (ne4Var = ne4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            ix4 n = ne4Var.n();
                            z = !zt7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    ao2[] ao2VarArr3 = this.d;
                    cba cbaVar3 = cbaVarArr2[i2];
                    cbaVar3.getClass();
                    ao2VarArr3[i2] = new ao2(this, cbaVar3, z3);
                    z2 |= z3;
                }
            }
            cbaVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // j77
    public final void e() {
        this.h = true;
        this.a.e();
    }

    @Override // zqa
    public final boolean f() {
        return this.a.f();
    }

    @Override // zqa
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

    @Override // j77
    public final long i(long j, jha jhaVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = ayc.k(jhaVar.a, 0L, j - j2);
        long j3 = jhaVar.b;
        long j4 = this.s;
        long k2 = ayc.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != jhaVar.a || k2 != jhaVar.b) {
            jhaVar = new jha(k, k2);
        }
        return this.a.i(j, jhaVar);
    }

    @Override // j77
    public final void k() {
        do2 do2Var = this.w;
        if (do2Var != null) {
            throw do2Var;
        }
        this.a.k();
    }

    @Override // j77
    public final long m(long j) {
        this.e = -9223372036854775807L;
        for (ao2 ao2Var : this.d) {
            if (ao2Var != null) {
                ao2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // j77
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // j77
    public final long p() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long p = p();
            return p != -9223372036854775807L ? p : j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(p2, j2);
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

    @Override // j77
    public final void q(i77 i77Var, long j) {
        this.c = i77Var;
        this.a.q(this, j);
    }

    @Override // i77
    public final void r(j77 j77Var) {
        if (this.w != null) {
            return;
        }
        i77 i77Var = this.c;
        i77Var.getClass();
        i77Var.r(this);
    }

    @Override // j77
    public final smc s() {
        return this.a.s();
    }

    @Override // zqa
    public final boolean t(fo6 fo6Var) {
        return this.a.t(fo6Var);
    }

    @Override // zqa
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

    @Override // zqa
    public final void w(long j) {
        this.a.w(j);
    }
}
