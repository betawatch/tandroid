// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class el2 implements f07, e07 {
    public final f07 a;
    public final boolean b;
    public e07 c;
    public dl2[] d = new dl2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public gl2 w;
    public boolean x;

    public el2(f07 f07Var, boolean z, long j, long j2, boolean z2) {
        this.a = f07Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void e(dy3 dy3Var, long j, long j2) {
        dt4 dt4Var = (dt4) dy3Var.c;
        dt4Var.getClass();
        int i = dt4Var.S;
        int i2 = dt4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        ct4 a = dt4Var.a();
        a.Q = i2;
        a.R = i;
        dy3Var.c = new dt4(a);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // f07
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            evh.r(b == Long.MIN_VALUE || b == j2, "Period updating end positions not supported, %s!=%s", b, j2);
            this.x = b == j2;
        }
    }

    @Override // e07
    public final void d(f07 f07Var) {
        if (this.w != null) {
            return;
        }
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.d(this);
    }

    @Override // oga
    public final boolean f() {
        return this.a.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // f07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(ra4[] ra4VarArr, boolean[] zArr, f1a[] f1aVarArr, boolean[] zArr2, long j) {
        boolean z;
        ra4 ra4Var;
        this.d = new dl2[f1aVarArr.length];
        f1a[] f1aVarArr2 = new f1a[f1aVarArr.length];
        int i = 0;
        while (true) {
            f1a f1aVar = null;
            if (i >= f1aVarArr.length) {
                break;
            }
            dl2[] dl2VarArr = this.d;
            dl2 dl2Var = (dl2) f1aVarArr[i];
            dl2VarArr[i] = dl2Var;
            if (dl2Var != null) {
                f1aVar = dl2Var.a;
            }
            f1aVarArr2[i] = f1aVar;
            i++;
        }
        long g = this.a.g(ra4VarArr, zArr, f1aVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(g, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= f1aVarArr.length) {
                break;
            }
            f1a f1aVar2 = f1aVarArr2[i2];
            dl2[] dl2VarArr2 = this.d;
            if (f1aVar2 == null) {
                dl2VarArr2[i2] = null;
            } else {
                dl2 dl2Var2 = dl2VarArr2[i2];
                if (dl2Var2 == null || dl2Var2.a != f1aVar2) {
                    if (a()) {
                        if (g < j) {
                            z = true;
                        } else if (g == 0 || (ra4Var = ra4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            dt4 n = ra4Var.n();
                            z = !sm7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    dl2[] dl2VarArr3 = this.d;
                    f1a f1aVar3 = f1aVarArr2[i2];
                    f1aVar3.getClass();
                    dl2VarArr3[i2] = new dl2(this, f1aVar3, z3);
                    z2 |= z3;
                }
            }
            f1aVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // f07
    public final void h() {
        this.h = true;
        this.a.h();
    }

    @Override // oga
    public final long j() {
        long j = this.a.j();
        if (!this.x) {
            if (j != Long.MIN_VALUE) {
                long j2 = this.s;
                if (j2 == Long.MIN_VALUE || j < j2) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j3 = this.s;
        if (j3 != Long.MIN_VALUE && j != Long.MIN_VALUE) {
            return Math.min(j3, j);
        }
        return j;
    }

    @Override // f07
    public final long k(long j, g7a g7aVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = t7f.k(g7aVar.a, 0L, j - j2);
        long j3 = g7aVar.b;
        long j4 = this.s;
        long k2 = t7f.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != g7aVar.a || k2 != g7aVar.b) {
            g7aVar = new g7a(k, k2);
        }
        return this.a.k(j, g7aVar);
    }

    @Override // f07
    public final void l() {
        gl2 gl2Var = this.w;
        if (gl2Var != null) {
            throw gl2Var;
        }
        this.a.l();
    }

    @Override // f07
    public final long m(long j) {
        this.e = -9223372036854775807L;
        for (dl2 dl2Var : this.d) {
            if (dl2Var != null) {
                dl2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // f07
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // nga
    public final void p(oga ogaVar) {
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.p(this);
    }

    @Override // f07
    public final long q() {
        if (a()) {
            this.f = true;
            long j = this.e;
            this.e = -9223372036854775807L;
            this.n = j;
            long q = q();
            return q != -9223372036854775807L ? q : j;
        }
        long q2 = this.a.q();
        if (q2 != -9223372036854775807L) {
            long j2 = this.r;
            long j3 = this.s;
            long max = Math.max(q2, j2);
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

    @Override // f07
    public final void r(e07 e07Var, long j) {
        this.c = e07Var;
        this.a.r(this, j);
    }

    @Override // f07
    public final xwe s() {
        return this.a.s();
    }

    @Override // oga
    public final boolean t(sh6 sh6Var) {
        return this.a.t(sh6Var);
    }

    @Override // oga
    public final long u() {
        long u = this.a.u();
        if (!this.x) {
            if (u != Long.MIN_VALUE) {
                long j = this.s;
                if (j == Long.MIN_VALUE || u < j) {
                }
            }
            return Long.MIN_VALUE;
        }
        long j2 = this.s;
        if (j2 != Long.MIN_VALUE && u != Long.MIN_VALUE) {
            return Math.min(j2, u);
        }
        return u;
    }

    @Override // oga
    public final void v(long j) {
        this.a.v(j);
    }
}
