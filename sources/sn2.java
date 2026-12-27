// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sn2 implements o67, n67 {
    public final o67 a;
    public final boolean b;
    public n67 c;
    public rn2[] d = new rn2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public un2 w;
    public boolean x;

    public sn2(o67 o67Var, boolean z, long j, long j2, boolean z2) {
        this.a = o67Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        b(j, j2);
    }

    public static void d(si4 si4Var, long j, long j2) {
        bx4 bx4Var = (bx4) si4Var.c;
        bx4Var.getClass();
        int i = bx4Var.S;
        int i2 = bx4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        ax4 a = bx4Var.a();
        a.Q = i2;
        a.R = i;
        si4Var.c = new bx4(a);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    public final void b(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long c = this.a.c(j2);
            v2h.r(c == Long.MIN_VALUE || c == j2, "Period updating end positions not supported, %s!=%s", c, j2);
            this.x = c == j2;
        }
    }

    @Override // o67
    public final long c(long j) {
        return Long.MIN_VALUE;
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        n67 n67Var = this.c;
        n67Var.getClass();
        n67Var.c0(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // o67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        boolean z;
        fe4 fe4Var;
        this.d = new rn2[v9aVarArr.length];
        v9a[] v9aVarArr2 = new v9a[v9aVarArr.length];
        int i = 0;
        while (true) {
            v9a v9aVar = null;
            if (i >= v9aVarArr.length) {
                break;
            }
            rn2[] rn2VarArr = this.d;
            rn2 rn2Var = (rn2) v9aVarArr[i];
            rn2VarArr[i] = rn2Var;
            if (rn2Var != null) {
                v9aVar = rn2Var.a;
            }
            v9aVarArr2[i] = v9aVar;
            i++;
        }
        long e = this.a.e(fe4VarArr, zArr, v9aVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(e, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= v9aVarArr.length) {
                break;
            }
            v9a v9aVar2 = v9aVarArr2[i2];
            rn2[] rn2VarArr2 = this.d;
            if (v9aVar2 == null) {
                rn2VarArr2[i2] = null;
            } else {
                rn2 rn2Var2 = rn2VarArr2[i2];
                if (rn2Var2 == null || rn2Var2.a != v9aVar2) {
                    if (a()) {
                        if (e < j) {
                            z = true;
                        } else if (e == 0 || (fe4Var = fe4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            bx4 n = fe4Var.n();
                            z = !ht7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    rn2[] rn2VarArr3 = this.d;
                    v9a v9aVar3 = v9aVarArr2[i2];
                    v9aVar3.getClass();
                    rn2VarArr3[i2] = new rn2(this, v9aVar3, z3);
                    z2 |= z3;
                }
            }
            v9aVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // spa
    public final boolean f() {
        return this.a.f();
    }

    @Override // o67
    public final void g() {
        this.h = true;
        this.a.g();
    }

    @Override // spa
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

    @Override // o67
    public final long i(long j, cga cgaVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = ufe.k(cgaVar.a, 0L, j - j2);
        long j3 = cgaVar.b;
        long j4 = this.s;
        long k2 = ufe.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != cgaVar.a || k2 != cgaVar.b) {
            cgaVar = new cga(k, k2);
        }
        return this.a.i(j, cgaVar);
    }

    @Override // o67
    public final void k() {
        un2 un2Var = this.w;
        if (un2Var != null) {
            throw un2Var;
        }
        this.a.k();
    }

    @Override // o67
    public final long l(long j) {
        this.e = -9223372036854775807L;
        for (rn2 rn2Var : this.d) {
            if (rn2Var != null) {
                rn2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // o67
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // o67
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

    @Override // o67
    public final void q(n67 n67Var, long j) {
        this.c = n67Var;
        this.a.q(this, j);
    }

    @Override // o67
    public final j4e r() {
        return this.a.r();
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        return this.a.s(wn6Var);
    }

    @Override // spa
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

    @Override // spa
    public final void v(long j) {
        this.a.v(j);
    }

    @Override // n67
    public final void w(o67 o67Var) {
        if (this.w != null) {
            return;
        }
        n67 n67Var = this.c;
        n67Var.getClass();
        n67Var.w(this);
    }
}
