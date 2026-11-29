// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sk2 implements vv6, uv6 {
    public final vv6 a;
    public uv6 b;
    public rk2[] c = new rk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public uk2 s;

    public sk2(vv6 vv6Var, boolean z, long j, long j2, int i) {
        this.a = vv6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // uv6
    public final void a(vv6 vv6Var) {
        if (this.s != null) {
            return;
        }
        uv6 uv6Var = this.b;
        uv6Var.getClass();
        uv6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // vv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(h84[] h84VarArr, boolean[] zArr, tv9[] tv9VarArr, boolean[] zArr2, long j) {
        boolean z;
        h84 h84Var;
        this.c = new rk2[tv9VarArr.length];
        tv9[] tv9VarArr2 = new tv9[tv9VarArr.length];
        int i = 0;
        while (true) {
            tv9 tv9Var = null;
            if (i >= tv9VarArr.length) {
                break;
            }
            rk2[] rk2VarArr = this.c;
            rk2 rk2Var = (rk2) tv9VarArr[i];
            rk2VarArr[i] = rk2Var;
            if (rk2Var != null) {
                tv9Var = rk2Var.a;
            }
            tv9VarArr2[i] = tv9Var;
            i++;
        }
        long c = this.a.c(h84VarArr, zArr, tv9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= tv9VarArr.length) {
                break;
            }
            tv9 tv9Var2 = tv9VarArr2[i2];
            rk2[] rk2VarArr2 = this.c;
            if (tv9Var2 == null) {
                rk2VarArr2[i2] = null;
            } else {
                rk2 rk2Var2 = rk2VarArr2[i2];
                if (rk2Var2 == null || rk2Var2.a != tv9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (h84Var = h84VarArr[i2]) == null) {
                            z = false;
                        } else {
                            np4 n = h84Var.n();
                            z = !hi7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    rk2[] rk2VarArr3 = this.c;
                    tv9 tv9Var3 = tv9VarArr2[i2];
                    tv9Var3.getClass();
                    rk2VarArr3[i2] = new rk2(this, tv9Var3, z3);
                    z2 |= z3;
                }
            }
            tv9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // vv6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // bba
    public final boolean e() {
        return this.a.e();
    }

    @Override // bba
    public final long f() {
        long f = this.a.f();
        if (f != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || f < j) {
                return f;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // vv6
    public final long h(long j, t1a t1aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = ifc.j(t1aVar.a, 0L, j - j2);
        long j4 = t1aVar.b;
        long j5 = this.r;
        long j6 = ifc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != t1aVar.a || j6 != t1aVar.b) {
            t1aVar = new t1a(j3, j6);
        }
        return this.a.h(j, t1aVar);
    }

    @Override // vv6
    public final void j() {
        uk2 uk2Var = this.s;
        if (uk2Var != null) {
            throw uk2Var;
        }
        this.a.j();
    }

    @Override // vv6
    public final long k(long j) {
        this.d = -9223372036854775807L;
        for (rk2 rk2Var : this.c) {
            if (rk2Var != null) {
                rk2Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(k, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // vv6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // vv6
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

    @Override // vv6
    public final void o(uv6 uv6Var, long j) {
        this.b = uv6Var;
        this.a.o(this, j);
    }

    @Override // vv6
    public final v4c q() {
        return this.a.q();
    }

    @Override // aba
    public final void r(bba bbaVar) {
        uv6 uv6Var = this.b;
        uv6Var.getClass();
        uv6Var.r(this);
    }

    @Override // bba
    public final boolean s(wc6 wc6Var) {
        return this.a.s(wc6Var);
    }

    @Override // bba
    public final long t() {
        long t = this.a.t();
        if (t != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || t < j) {
                return t;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // bba
    public final void u(long j) {
        this.a.u(j);
    }
}
