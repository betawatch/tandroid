// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fl2 implements m17, l17 {
    public final m17 a;
    public final boolean b;
    public l17 c;
    public el2[] d = new el2[0];
    public long e;
    public boolean f;
    public boolean h;
    public long n;
    public long r;
    public long s;
    public hl2 w;
    public boolean x;

    public fl2(m17 m17Var, boolean z, long j, long j2, boolean z2) {
        this.a = m17Var;
        this.e = z ? j : -9223372036854775807L;
        this.n = -9223372036854775807L;
        this.b = z2;
        c(j, j2);
    }

    public static void e(ey3 ey3Var, long j, long j2) {
        et4 et4Var = (et4) ey3Var.c;
        et4Var.getClass();
        int i = et4Var.S;
        int i2 = et4Var.R;
        if (i2 == 0 && i == 0) {
            return;
        }
        if (j != 0) {
            i2 = 0;
        }
        if (j2 != Long.MIN_VALUE) {
            i = 0;
        }
        dt4 a = et4Var.a();
        a.Q = i2;
        a.R = i;
        ey3Var.c = new et4(a);
    }

    public final boolean a() {
        return (this.e == -9223372036854775807L || this.f) ? false : true;
    }

    @Override // m17
    public final long b(long j) {
        return Long.MIN_VALUE;
    }

    public final void c(long j, long j2) {
        this.r = j;
        this.s = j2;
        if (this.b) {
            long b = this.a.b(j2);
            wyh.r(b == Long.MIN_VALUE || b == j2, "Period updating end positions not supported, %s!=%s", b, j2);
            this.x = b == j2;
        }
    }

    @Override // l17
    public final void d(m17 m17Var) {
        if (this.w != null) {
            return;
        }
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.d(this);
    }

    @Override // iia
    public final boolean f() {
        return this.a.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // m17
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long g(sa4[] sa4VarArr, boolean[] zArr, y2a[] y2aVarArr, boolean[] zArr2, long j) {
        boolean z;
        sa4 sa4Var;
        this.d = new el2[y2aVarArr.length];
        y2a[] y2aVarArr2 = new y2a[y2aVarArr.length];
        int i = 0;
        while (true) {
            y2a y2aVar = null;
            if (i >= y2aVarArr.length) {
                break;
            }
            el2[] el2VarArr = this.d;
            el2 el2Var = (el2) y2aVarArr[i];
            el2VarArr[i] = el2Var;
            if (el2Var != null) {
                y2aVar = el2Var.a;
            }
            y2aVarArr2[i] = y2aVar;
            i++;
        }
        long g = this.a.g(sa4VarArr, zArr, y2aVarArr2, zArr2, j);
        long j2 = this.s;
        long max = Math.max(g, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= y2aVarArr.length) {
                break;
            }
            y2a y2aVar2 = y2aVarArr2[i2];
            el2[] el2VarArr2 = this.d;
            if (y2aVar2 == null) {
                el2VarArr2[i2] = null;
            } else {
                el2 el2Var2 = el2VarArr2[i2];
                if (el2Var2 == null || el2Var2.a != y2aVar2) {
                    if (a()) {
                        if (g < j) {
                            z = true;
                        } else if (g == 0 || (sa4Var = sa4VarArr[i2]) == null) {
                            z = false;
                        } else {
                            et4 n = sa4Var.n();
                            z = !xn7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    el2[] el2VarArr3 = this.d;
                    y2a y2aVar3 = y2aVarArr2[i2];
                    y2aVar3.getClass();
                    el2VarArr3[i2] = new el2(this, y2aVar3, z3);
                    z2 |= z3;
                }
            }
            y2aVarArr[i2] = this.d[i2];
            i2++;
        }
        this.e = z2 ? max : -9223372036854775807L;
        if (this.h) {
            this.f = true;
        }
        return max;
    }

    @Override // m17
    public final void h() {
        this.h = true;
        this.a.h();
    }

    @Override // iia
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

    @Override // m17
    public final long k(long j, c9a c9aVar) {
        long j2 = this.r;
        if (j == j2) {
            return j2;
        }
        long k = lbf.k(c9aVar.a, 0L, j - j2);
        long j3 = c9aVar.b;
        long j4 = this.s;
        long k2 = lbf.k(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (k != c9aVar.a || k2 != c9aVar.b) {
            c9aVar = new c9a(k, k2);
        }
        return this.a.k(j, c9aVar);
    }

    @Override // m17
    public final void l() {
        hl2 hl2Var = this.w;
        if (hl2Var != null) {
            throw hl2Var;
        }
        this.a.l();
    }

    @Override // m17
    public final long m(long j) {
        this.e = -9223372036854775807L;
        for (el2 el2Var : this.d) {
            if (el2Var != null) {
                el2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.r;
        long j3 = this.s;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // m17
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // hia
    public final void p(iia iiaVar) {
        l17 l17Var = this.c;
        l17Var.getClass();
        l17Var.p(this);
    }

    @Override // m17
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

    @Override // m17
    public final void r(l17 l17Var, long j) {
        this.c = l17Var;
        this.a.r(this, j);
    }

    @Override // m17
    public final b0f s() {
        return this.a.s();
    }

    @Override // iia
    public final boolean t(wh6 wh6Var) {
        return this.a.t(wh6Var);
    }

    @Override // iia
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

    @Override // iia
    public final void v(long j) {
        this.a.v(j);
    }
}
