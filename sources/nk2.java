// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nk2 implements cx6, bx6 {
    public final cx6 a;
    public bx6 b;
    public mk2[] c = new mk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public pk2 s;

    public nk2(cx6 cx6Var, boolean z, long j, long j2, int i) {
        this.a = cx6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // bx6
    public final void a(cx6 cx6Var) {
        if (this.s != null) {
            return;
        }
        bx6 bx6Var = this.b;
        bx6Var.getClass();
        bx6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // cx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(l84[] l84VarArr, boolean[] zArr, tx9[] tx9VarArr, boolean[] zArr2, long j) {
        boolean z;
        l84 l84Var;
        this.c = new mk2[tx9VarArr.length];
        tx9[] tx9VarArr2 = new tx9[tx9VarArr.length];
        int i = 0;
        while (true) {
            tx9 tx9Var = null;
            if (i >= tx9VarArr.length) {
                break;
            }
            mk2[] mk2VarArr = this.c;
            mk2 mk2Var = (mk2) tx9VarArr[i];
            mk2VarArr[i] = mk2Var;
            if (mk2Var != null) {
                tx9Var = mk2Var.a;
            }
            tx9VarArr2[i] = tx9Var;
            i++;
        }
        long c = this.a.c(l84VarArr, zArr, tx9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= tx9VarArr.length) {
                break;
            }
            tx9 tx9Var2 = tx9VarArr2[i2];
            mk2[] mk2VarArr2 = this.c;
            if (tx9Var2 == null) {
                mk2VarArr2[i2] = null;
            } else {
                mk2 mk2Var2 = mk2VarArr2[i2];
                if (mk2Var2 == null || mk2Var2.a != tx9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (l84Var = l84VarArr[i2]) == null) {
                            z = false;
                        } else {
                            kq4 n = l84Var.n();
                            z = !pj7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    mk2[] mk2VarArr3 = this.c;
                    tx9 tx9Var3 = tx9VarArr2[i2];
                    tx9Var3.getClass();
                    mk2VarArr3[i2] = new mk2(this, tx9Var3, z3);
                    z2 |= z3;
                }
            }
            tx9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // cx6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // fda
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

    @Override // fda
    public final boolean f() {
        return this.a.f();
    }

    @Override // cx6
    public final long h(long j, u3a u3aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = jhc.j(u3aVar.a, 0L, j - j2);
        long j4 = u3aVar.b;
        long j5 = this.r;
        long j6 = jhc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != u3aVar.a || j6 != u3aVar.b) {
            u3aVar = new u3a(j3, j6);
        }
        return this.a.h(j, u3aVar);
    }

    @Override // cx6
    public final void j() {
        pk2 pk2Var = this.s;
        if (pk2Var != null) {
            throw pk2Var;
        }
        this.a.j();
    }

    @Override // cx6
    public final long k(long j) {
        this.d = -9223372036854775807L;
        for (mk2 mk2Var : this.c) {
            if (mk2Var != null) {
                mk2Var.c = false;
            }
        }
        long k = this.a.k(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(k, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // cx6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // cx6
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

    @Override // cx6
    public final void o(bx6 bx6Var, long j) {
        this.b = bx6Var;
        this.a.o(this, j);
    }

    @Override // cx6
    public final x6c q() {
        return this.a.q();
    }

    @Override // fda
    public final boolean r(de6 de6Var) {
        return this.a.r(de6Var);
    }

    @Override // fda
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

    @Override // fda
    public final void t(long j) {
        this.a.t(j);
    }

    @Override // eda
    public final void z(fda fdaVar) {
        bx6 bx6Var = this.b;
        bx6Var.getClass();
        bx6Var.z(this);
    }
}
