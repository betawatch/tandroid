// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class al2 implements gy6, fy6 {
    public final gy6 a;
    public fy6 b;
    public zk2[] c = new zk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public cl2 s;

    public al2(gy6 gy6Var, boolean z, long j, long j2, int i) {
        this.a = gy6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // fy6
    public final void a(gy6 gy6Var) {
        if (this.s != null) {
            return;
        }
        fy6 fy6Var = this.b;
        fy6Var.getClass();
        fy6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // gy6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        boolean z;
        f94 f94Var;
        this.c = new zk2[rz9VarArr.length];
        rz9[] rz9VarArr2 = new rz9[rz9VarArr.length];
        int i = 0;
        while (true) {
            rz9 rz9Var = null;
            if (i >= rz9VarArr.length) {
                break;
            }
            zk2[] zk2VarArr = this.c;
            zk2 zk2Var = (zk2) rz9VarArr[i];
            zk2VarArr[i] = zk2Var;
            if (zk2Var != null) {
                rz9Var = zk2Var.a;
            }
            rz9VarArr2[i] = rz9Var;
            i++;
        }
        long c = this.a.c(f94VarArr, zArr, rz9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= rz9VarArr.length) {
                break;
            }
            rz9 rz9Var2 = rz9VarArr2[i2];
            zk2[] zk2VarArr2 = this.c;
            if (rz9Var2 == null) {
                zk2VarArr2[i2] = null;
            } else {
                zk2 zk2Var2 = zk2VarArr2[i2];
                if (zk2Var2 == null || zk2Var2.a != rz9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (f94Var = f94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            mr4 n = f94Var.n();
                            z = !uk7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    zk2[] zk2VarArr3 = this.c;
                    rz9 rz9Var3 = rz9VarArr2[i2];
                    rz9Var3.getClass();
                    zk2VarArr3[i2] = new zk2(this, rz9Var3, z3);
                    z2 |= z3;
                }
            }
            rz9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // gy6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // cfa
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

    @Override // cfa
    public final boolean f() {
        return this.a.f();
    }

    @Override // bfa
    public final void g(cfa cfaVar) {
        fy6 fy6Var = this.b;
        fy6Var.getClass();
        fy6Var.g(this);
    }

    @Override // gy6
    public final long h(long j, t5a t5aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = wjc.j(t5aVar.a, 0L, j - j2);
        long j4 = t5aVar.b;
        long j5 = this.r;
        long j6 = wjc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != t5aVar.a || j6 != t5aVar.b) {
            t5aVar = new t5a(j3, j6);
        }
        return this.a.h(j, t5aVar);
    }

    @Override // gy6
    public final void j() {
        cl2 cl2Var = this.s;
        if (cl2Var != null) {
            throw cl2Var;
        }
        this.a.j();
    }

    @Override // gy6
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

    @Override // gy6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // gy6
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

    @Override // gy6
    public final void o(fy6 fy6Var, long j) {
        this.b = fy6Var;
        this.a.o(this, j);
    }

    @Override // gy6
    public final g9c q() {
        return this.a.q();
    }

    @Override // cfa
    public final boolean r(if6 if6Var) {
        return this.a.r(if6Var);
    }

    @Override // cfa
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

    @Override // cfa
    public final void t(long j) {
        this.a.t(j);
    }
}
