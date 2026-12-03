// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class al2 implements tx6, sx6 {
    public final tx6 a;
    public sx6 b;
    public zk2[] c = new zk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public cl2 s;

    public al2(tx6 tx6Var, boolean z, long j, long j2, int i) {
        this.a = tx6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // sx6
    public final void a(tx6 tx6Var) {
        if (this.s != null) {
            return;
        }
        sx6 sx6Var = this.b;
        sx6Var.getClass();
        sx6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // tx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, jy9[] jy9VarArr, boolean[] zArr2, long j) {
        boolean z;
        f94 f94Var;
        this.c = new zk2[jy9VarArr.length];
        jy9[] jy9VarArr2 = new jy9[jy9VarArr.length];
        int i = 0;
        while (true) {
            jy9 jy9Var = null;
            if (i >= jy9VarArr.length) {
                break;
            }
            zk2[] zk2VarArr = this.c;
            zk2 zk2Var = (zk2) jy9VarArr[i];
            zk2VarArr[i] = zk2Var;
            if (zk2Var != null) {
                jy9Var = zk2Var.a;
            }
            jy9VarArr2[i] = jy9Var;
            i++;
        }
        long c = this.a.c(f94VarArr, zArr, jy9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= jy9VarArr.length) {
                break;
            }
            jy9 jy9Var2 = jy9VarArr2[i2];
            zk2[] zk2VarArr2 = this.c;
            if (jy9Var2 == null) {
                zk2VarArr2[i2] = null;
            } else {
                zk2 zk2Var2 = zk2VarArr2[i2];
                if (zk2Var2 == null || zk2Var2.a != jy9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (f94Var = f94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            cr4 n = f94Var.n();
                            z = !ik7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    zk2[] zk2VarArr3 = this.c;
                    jy9 jy9Var3 = jy9VarArr2[i2];
                    jy9Var3.getClass();
                    zk2VarArr3[i2] = new zk2(this, jy9Var3, z3);
                    z2 |= z3;
                }
            }
            jy9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // tx6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // uda
    public final long e() {
        long e = this.a.e();
        if (e != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || e < j) {
                return e;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // uda
    public final boolean f() {
        return this.a.f();
    }

    @Override // tx6
    public final long h(long j, k4a k4aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = gic.j(k4aVar.a, 0L, j - j2);
        long j4 = k4aVar.b;
        long j5 = this.r;
        long j6 = gic.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != k4aVar.a || j6 != k4aVar.b) {
            k4aVar = new k4a(j3, j6);
        }
        return this.a.h(j, k4aVar);
    }

    @Override // tx6
    public final void j() {
        cl2 cl2Var = this.s;
        if (cl2Var != null) {
            throw cl2Var;
        }
        this.a.j();
    }

    @Override // tx6
    public final long k(long j) {
        this.d = -9223372036854775807L;
        for (zk2 zk2Var : this.c) {
            if (zk2Var != null) {
                zk2Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(k, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // tx6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // tx6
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

    @Override // tx6
    public final void o(sx6 sx6Var, long j) {
        this.b = sx6Var;
        this.a.o(this, j);
    }

    @Override // tx6
    public final r7c q() {
        return this.a.q();
    }

    @Override // uda
    public final boolean r(we6 we6Var) {
        return this.a.r(we6Var);
    }

    @Override // uda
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

    @Override // tda
    public final void t(uda udaVar) {
        sx6 sx6Var = this.b;
        sx6Var.getClass();
        sx6Var.t(this);
    }

    @Override // uda
    public final void u(long j) {
        this.a.u(j);
    }
}
