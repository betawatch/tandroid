// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uj2 implements ew6, dw6 {
    public final ew6 a;
    public dw6 b;
    public tj2[] c = new tj2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public wj2 s;

    public uj2(ew6 ew6Var, boolean z, long j, long j2, int i) {
        this.a = ew6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // dw6
    public final void a(ew6 ew6Var) {
        if (this.s != null) {
            return;
        }
        dw6 dw6Var = this.b;
        dw6Var.getClass();
        dw6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // ew6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        boolean z;
        p74 p74Var;
        this.c = new tj2[rw9VarArr.length];
        rw9[] rw9VarArr2 = new rw9[rw9VarArr.length];
        int i = 0;
        while (true) {
            rw9 rw9Var = null;
            if (i >= rw9VarArr.length) {
                break;
            }
            tj2[] tj2VarArr = this.c;
            tj2 tj2Var = (tj2) rw9VarArr[i];
            tj2VarArr[i] = tj2Var;
            if (tj2Var != null) {
                rw9Var = tj2Var.a;
            }
            rw9VarArr2[i] = rw9Var;
            i++;
        }
        long c = this.a.c(p74VarArr, zArr, rw9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= rw9VarArr.length) {
                break;
            }
            rw9 rw9Var2 = rw9VarArr2[i2];
            tj2[] tj2VarArr2 = this.c;
            if (rw9Var2 == null) {
                tj2VarArr2[i2] = null;
            } else {
                tj2 tj2Var2 = tj2VarArr2[i2];
                if (tj2Var2 == null || tj2Var2.a != rw9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (p74Var = p74VarArr[i2]) == null) {
                            z = false;
                        } else {
                            np4 n = p74Var.n();
                            z = !oi7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    tj2[] tj2VarArr3 = this.c;
                    rw9 rw9Var3 = rw9VarArr2[i2];
                    rw9Var3.getClass();
                    tj2VarArr3[i2] = new tj2(this, rw9Var3, z3);
                    z2 |= z3;
                }
            }
            rw9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // ew6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // bca
    public final boolean e() {
        return this.a.e();
    }

    @Override // bca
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

    @Override // aca
    public final void h(bca bcaVar) {
        dw6 dw6Var = this.b;
        dw6Var.getClass();
        dw6Var.h(this);
    }

    @Override // ew6
    public final long i(long j, s2a s2aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = egc.j(s2aVar.a, 0L, j - j2);
        long j4 = s2aVar.b;
        long j5 = this.r;
        long j6 = egc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != s2aVar.a || j6 != s2aVar.b) {
            s2aVar = new s2a(j3, j6);
        }
        return this.a.i(j, s2aVar);
    }

    @Override // ew6
    public final void k() {
        wj2 wj2Var = this.s;
        if (wj2Var != null) {
            throw wj2Var;
        }
        this.a.k();
    }

    @Override // ew6
    public final long l(long j) {
        this.d = -9223372036854775807L;
        for (tj2 tj2Var : this.c) {
            if (tj2Var != null) {
                tj2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // ew6
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // ew6
    public final long o() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long o = o();
            return o != -9223372036854775807L ? o : j;
        }
        long o2 = this.a.o();
        if (o2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(o2, j2);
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

    @Override // ew6
    public final void p(dw6 dw6Var, long j) {
        this.b = dw6Var;
        this.a.p(this, j);
    }

    @Override // ew6
    public final s5c q() {
        return this.a.q();
    }

    @Override // bca
    public final boolean r(fd6 fd6Var) {
        return this.a.r(fd6Var);
    }

    @Override // bca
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

    @Override // bca
    public final void t(long j) {
        this.a.t(j);
    }
}
