// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tn2 implements c77, b77 {
    public final c77 a;
    public final boolean b;
    public b77 c;
    public sn2[] d = new sn2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public vn2 w;
    public boolean x;

    public tn2(c77 c77Var, boolean z, long j, long j2, boolean z2) {
        this.a = c77Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        b(j, j2);
    }

    public static void d(ti4 ti4Var, long j, long j2) {
        cx4 cx4Var = (cx4) ti4Var.c;
        cx4Var.getClass();
        int i = cx4Var.S;
        int i2 = cx4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        bx4 a = cx4Var.a();
        a.Q = i2;
        a.R = i;
        ti4Var.c = new cx4(a);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    public final void b(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long c = this.a.c(j2);
            i4h.r(c == Long.MIN_VALUE || c == j2, "Period updating end positions not supported, %s!=%s", c, j2);
            this.x = c == j2;
        }
    }

    @Override // qqa
    public final void b0(rqa rqaVar) {
        b77 b77Var = this.c;
        b77Var.getClass();
        b77Var.b0(this);
    }

    @Override // c77
    public final long c(long j) {
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // c77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        boolean z;
        ge4 ge4Var;
        this.d = new sn2[uaaVarArr.length];
        uaa[] uaaVarArr2 = new uaa[uaaVarArr.length];
        int i = 0;
        while (true) {
            uaa uaaVar = null;
            if (i >= uaaVarArr.length) {
                break;
            }
            sn2[] sn2VarArr = this.d;
            sn2 sn2Var = (sn2) uaaVarArr[i];
            sn2VarArr[i] = sn2Var;
            if (sn2Var != null) {
                uaaVar = sn2Var.a;
            }
            uaaVarArr2[i] = uaaVar;
            i++;
        }
        long e = this.a.e(ge4VarArr, zArr, uaaVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= uaaVarArr.length) {
                break;
            }
            uaa uaaVar2 = uaaVarArr2[i2];
            sn2[] sn2VarArr2 = this.d;
            if (uaaVar2 == null) {
                sn2VarArr2[i2] = null;
            } else {
                sn2 sn2Var2 = sn2VarArr2[i2];
                if (sn2Var2 == null || sn2Var2.a != uaaVar2) {
                    if (a()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (ge4Var = ge4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            cx4 n = ge4Var.n();
                            z = !vt7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    sn2[] sn2VarArr3 = this.d;
                    uaa uaaVar3 = uaaVarArr2[i2];
                    uaaVar3.getClass();
                    sn2VarArr3[i2] = new sn2(this, uaaVar3, z3);
                    z2 |= z3;
                }
            }
            uaaVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // rqa
    public final boolean f() {
        return this.a.f();
    }

    @Override // c77
    public final void g() {
        this.h = true;
        this.a.g();
    }

    @Override // rqa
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

    @Override // c77
    public final long i(long j, bha bhaVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = ghe.k(bhaVar.a, 0L, j - j2);
        long j3 = bhaVar.b;
        long j4 = this.s;
        long k2 = ghe.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != bhaVar.a || k2 != bhaVar.b) {
            bhaVar = new bha(k, k2);
        }
        return this.a.i(j, bhaVar);
    }

    @Override // c77
    public final void k() {
        vn2 vn2Var = this.w;
        if (vn2Var != null) {
            throw vn2Var;
        }
        this.a.k();
    }

    @Override // c77
    public final long l(long j) {
        this.e = -9223372036854775807L;
        for (sn2 sn2Var : this.d) {
            if (sn2Var != null) {
                sn2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // c77
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // c77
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

    @Override // c77
    public final void q(b77 b77Var, long j) {
        this.c = b77Var;
        this.a.q(this, j);
    }

    @Override // c77
    public final w5e r() {
        return this.a.r();
    }

    @Override // rqa
    public final boolean s(yn6 yn6Var) {
        return this.a.s(yn6Var);
    }

    @Override // rqa
    public final long t() {
        long t = this.a.t();
        if (!this.x) {
            if (t != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || t < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && t != Long.MIN_VALUE) {
            return Math.min(j2, t);
        }
        return t;
    }

    @Override // rqa
    public final void v(long j) {
        this.a.v(j);
    }

    @Override // b77
    public final void w(c77 c77Var) {
        if (this.w != null) {
            return;
        }
        b77 b77Var = this.c;
        b77Var.getClass();
        b77Var.w(this);
    }
}
