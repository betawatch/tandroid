// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nk2 implements bx6, ax6 {
    public final bx6 a;
    public ax6 b;
    public mk2[] c = new mk2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public pk2 s;

    public nk2(bx6 bx6Var, boolean z, long j, long j2, int i) {
        this.a = bx6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // ax6
    public final void a(bx6 bx6Var) {
        if (this.s != null) {
            return;
        }
        ax6 ax6Var = this.b;
        ax6Var.getClass();
        ax6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // bx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(k84[] k84VarArr, boolean[] zArr, ux9[] ux9VarArr, boolean[] zArr2, long j) {
        boolean z;
        k84 k84Var;
        this.c = new mk2[ux9VarArr.length];
        ux9[] ux9VarArr2 = new ux9[ux9VarArr.length];
        int i = 0;
        while (true) {
            ux9 ux9Var = null;
            if (i >= ux9VarArr.length) {
                break;
            }
            mk2[] mk2VarArr = this.c;
            mk2 mk2Var = (mk2) ux9VarArr[i];
            mk2VarArr[i] = mk2Var;
            if (mk2Var != null) {
                ux9Var = mk2Var.a;
            }
            ux9VarArr2[i] = ux9Var;
            i++;
        }
        long c = this.a.c(k84VarArr, zArr, ux9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= ux9VarArr.length) {
                break;
            }
            ux9 ux9Var2 = ux9VarArr2[i2];
            mk2[] mk2VarArr2 = this.c;
            if (ux9Var2 == null) {
                mk2VarArr2[i2] = null;
            } else {
                mk2 mk2Var2 = mk2VarArr2[i2];
                if (mk2Var2 == null || mk2Var2.a != ux9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (k84Var = k84VarArr[i2]) == null) {
                            z = false;
                        } else {
                            jq4 n = k84Var.n();
                            z = !pj7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    mk2[] mk2VarArr3 = this.c;
                    ux9 ux9Var3 = ux9VarArr2[i2];
                    ux9Var3.getClass();
                    mk2VarArr3[i2] = new mk2(this, ux9Var3, z3);
                    z2 |= z3;
                }
            }
            ux9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // bx6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // gda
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

    @Override // gda
    public final boolean f() {
        return this.a.f();
    }

    @Override // bx6
    public final long h(long j, v3a v3aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = mhc.j(v3aVar.a, 0L, j - j2);
        long j4 = v3aVar.b;
        long j5 = this.r;
        long j6 = mhc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != v3aVar.a || j6 != v3aVar.b) {
            v3aVar = new v3a(j3, j6);
        }
        return this.a.h(j, v3aVar);
    }

    @Override // bx6
    public final void j() {
        pk2 pk2Var = this.s;
        if (pk2Var != null) {
            throw pk2Var;
        }
        this.a.j();
    }

    @Override // bx6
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

    @Override // bx6
    public final void l(long j) {
        this.a.l(j);
    }

    @Override // bx6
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

    @Override // bx6
    public final void o(ax6 ax6Var, long j) {
        this.b = ax6Var;
        this.a.o(this, j);
    }

    @Override // bx6
    public final z6c q() {
        return this.a.q();
    }

    @Override // gda
    public final boolean r(ce6 ce6Var) {
        return this.a.r(ce6Var);
    }

    @Override // gda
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

    @Override // gda
    public final void t(long j) {
        this.a.t(j);
    }

    @Override // fda
    public final void z(gda gdaVar) {
        ax6 ax6Var = this.b;
        ax6Var.getClass();
        ax6Var.z(this);
    }
}
