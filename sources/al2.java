// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class al2 implements ux6, tx6 {
    public final ux6 a;
    public tx6 b;
    public zk2[] c = new zk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public cl2 s;

    public al2(ux6 ux6Var, boolean z, long j, long j2, int i) {
        this.a = ux6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // tx6
    public final void a(ux6 ux6Var) {
        if (this.s != null) {
            return;
        }
        tx6 tx6Var = this.b;
        tx6Var.getClass();
        tx6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // ux6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        boolean z;
        f94 f94Var;
        this.c = new zk2[ky9VarArr.length];
        ky9[] ky9VarArr2 = new ky9[ky9VarArr.length];
        int i = 0;
        while (true) {
            ky9 ky9Var = null;
            if (i >= ky9VarArr.length) {
                break;
            }
            zk2[] zk2VarArr = this.c;
            zk2 zk2Var = (zk2) ky9VarArr[i];
            zk2VarArr[i] = zk2Var;
            if (zk2Var != null) {
                ky9Var = zk2Var.a;
            }
            ky9VarArr2[i] = ky9Var;
            i++;
        }
        long c = this.a.c(f94VarArr, zArr, ky9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= ky9VarArr.length) {
                break;
            }
            ky9 ky9Var2 = ky9VarArr2[i2];
            zk2[] zk2VarArr2 = this.c;
            if (ky9Var2 == null) {
                zk2VarArr2[i2] = null;
            } else {
                zk2 zk2Var2 = zk2VarArr2[i2];
                if (zk2Var2 == null || zk2Var2.a != ky9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (f94Var = f94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            dr4 n = f94Var.n();
                            z = !jk7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    zk2[] zk2VarArr3 = this.c;
                    ky9 ky9Var3 = ky9VarArr2[i2];
                    ky9Var3.getClass();
                    zk2VarArr3[i2] = new zk2(this, ky9Var3, z3);
                    z2 |= z3;
                }
            }
            ky9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // ux6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // vda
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

    @Override // vda
    public final boolean f() {
        return this.a.f();
    }

    @Override // ux6
    public final long h(long j, l4a l4aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = hic.j(l4aVar.a, 0L, j - j2);
        long j4 = l4aVar.b;
        long j5 = this.r;
        long j6 = hic.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != l4aVar.a || j6 != l4aVar.b) {
            l4aVar = new l4a(j3, j6);
        }
        return this.a.h(j, l4aVar);
    }

    @Override // ux6
    public final void j() {
        cl2 cl2Var = this.s;
        if (cl2Var != null) {
            throw cl2Var;
        }
        this.a.j();
    }

    @Override // ux6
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

    @Override // ux6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // ux6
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

    @Override // ux6
    public final void o(tx6 tx6Var, long j) {
        this.b = tx6Var;
        this.a.o(this, j);
    }

    @Override // ux6
    public final s7c q() {
        return this.a.q();
    }

    @Override // vda
    public final boolean r(xe6 xe6Var) {
        return this.a.r(xe6Var);
    }

    @Override // vda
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

    @Override // uda
    public final void t(vda vdaVar) {
        tx6 tx6Var = this.b;
        tx6Var.getClass();
        tx6Var.t(this);
    }

    @Override // vda
    public final void u(long j) {
        this.a.u(j);
    }
}
