// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bl2 implements vx6, ux6 {
    public final vx6 a;
    public ux6 b;
    public al2[] c = new al2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public dl2 s;

    public bl2(vx6 vx6Var, boolean z, long j, long j2, int i) {
        this.a = vx6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // ux6
    public final void a(vx6 vx6Var) {
        if (this.s != null) {
            return;
        }
        ux6 ux6Var = this.b;
        ux6Var.getClass();
        ux6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // vx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(g94[] g94VarArr, boolean[] zArr, ky9[] ky9VarArr, boolean[] zArr2, long j) {
        boolean z;
        g94 g94Var;
        this.c = new al2[ky9VarArr.length];
        ky9[] ky9VarArr2 = new ky9[ky9VarArr.length];
        int i = 0;
        while (true) {
            ky9 ky9Var = null;
            if (i >= ky9VarArr.length) {
                break;
            }
            al2[] al2VarArr = this.c;
            al2 al2Var = (al2) ky9VarArr[i];
            al2VarArr[i] = al2Var;
            if (al2Var != null) {
                ky9Var = al2Var.a;
            }
            ky9VarArr2[i] = ky9Var;
            i++;
        }
        long c = this.a.c(g94VarArr, zArr, ky9VarArr2, zArr2, j);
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
            al2[] al2VarArr2 = this.c;
            if (ky9Var2 == null) {
                al2VarArr2[i2] = null;
            } else {
                al2 al2Var2 = al2VarArr2[i2];
                if (al2Var2 == null || al2Var2.a != ky9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (g94Var = g94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            er4 n = g94Var.n();
                            z = !jk7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    al2[] al2VarArr3 = this.c;
                    ky9 ky9Var3 = ky9VarArr2[i2];
                    ky9Var3.getClass();
                    al2VarArr3[i2] = new al2(this, ky9Var3, z3);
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

    @Override // vx6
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

    @Override // vx6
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

    @Override // vx6
    public final void j() {
        dl2 dl2Var = this.s;
        if (dl2Var != null) {
            throw dl2Var;
        }
        this.a.j();
    }

    @Override // vx6
    public final long k(long j) {
        this.d = -9223372036854775807L;
        for (al2 al2Var : this.c) {
            if (al2Var != null) {
                al2Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(k, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // vx6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // vx6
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

    @Override // vx6
    public final void o(ux6 ux6Var, long j) {
        this.b = ux6Var;
        this.a.o(this, j);
    }

    @Override // vx6
    public final s7c q() {
        return this.a.q();
    }

    @Override // vda
    public final boolean r(ye6 ye6Var) {
        return this.a.r(ye6Var);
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
        ux6 ux6Var = this.b;
        ux6Var.getClass();
        ux6Var.t(this);
    }

    @Override // vda
    public final void u(long j) {
        this.a.u(j);
    }
}
