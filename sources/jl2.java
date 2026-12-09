// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jl2 implements qz6, pz6 {
    public final qz6 a;
    public pz6 b;
    public il2[] c = new il2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public ll2 s;

    public jl2(qz6 qz6Var, boolean z, long j, long j2, int i) {
        this.a = qz6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // pz6
    public final void a(qz6 qz6Var) {
        if (this.s != null) {
            return;
        }
        pz6 pz6Var = this.b;
        pz6Var.getClass();
        pz6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // qz6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(n94[] n94VarArr, boolean[] zArr, x0a[] x0aVarArr, boolean[] zArr2, long j) {
        boolean z;
        n94 n94Var;
        this.c = new il2[x0aVarArr.length];
        x0a[] x0aVarArr2 = new x0a[x0aVarArr.length];
        int i = 0;
        while (true) {
            x0a x0aVar = null;
            if (i >= x0aVarArr.length) {
                break;
            }
            il2[] il2VarArr = this.c;
            il2 il2Var = (il2) x0aVarArr[i];
            il2VarArr[i] = il2Var;
            if (il2Var != null) {
                x0aVar = il2Var.a;
            }
            x0aVarArr2[i] = x0aVar;
            i++;
        }
        long c = this.a.c(n94VarArr, zArr, x0aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= x0aVarArr.length) {
                break;
            }
            x0a x0aVar2 = x0aVarArr2[i2];
            il2[] il2VarArr2 = this.c;
            if (x0aVar2 == null) {
                il2VarArr2[i2] = null;
            } else {
                il2 il2Var2 = il2VarArr2[i2];
                if (il2Var2 == null || il2Var2.a != x0aVar2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (n94Var = n94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            ur4 n = n94Var.n();
                            z = !gm7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    il2[] il2VarArr3 = this.c;
                    x0a x0aVar3 = x0aVarArr2[i2];
                    x0aVar3.getClass();
                    il2VarArr3[i2] = new il2(this, x0aVar3, z3);
                    z2 |= z3;
                }
            }
            x0aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // qz6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // iga
    public final boolean e() {
        return this.a.e();
    }

    @Override // iga
    public final long g() {
        long g = this.a.g();
        if (g != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || g < j) {
                return g;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // qz6
    public final long i(long j, x6a x6aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = wkc.j(x6aVar.a, 0L, j - j2);
        long j4 = x6aVar.b;
        long j5 = this.r;
        long j6 = wkc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != x6aVar.a || j6 != x6aVar.b) {
            x6aVar = new x6a(j3, j6);
        }
        return this.a.i(j, x6aVar);
    }

    @Override // qz6
    public final void k() {
        ll2 ll2Var = this.s;
        if (ll2Var != null) {
            throw ll2Var;
        }
        this.a.k();
    }

    @Override // qz6
    public final long l(long j) {
        this.d = -9223372036854775807L;
        for (il2 il2Var : this.c) {
            if (il2Var != null) {
                il2Var.c = false;
            }
        }
        long l = this.a.l(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(l, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // qz6
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // hga
    public final void o(iga igaVar) {
        pz6 pz6Var = this.b;
        pz6Var.getClass();
        pz6Var.o(this);
    }

    @Override // qz6
    public final long p() {
        if (b()) {
            this.e = true;
            long j = this.d;
            this.d = -9223372036854775807L;
            this.h = j;
            long p = p();
            return p != -9223372036854775807L ? p : j;
        }
        long p2 = this.a.p();
        if (p2 != -9223372036854775807L) {
            long j2 = this.n;
            long j3 = this.r;
            long max = Math.max(p2, j2);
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

    @Override // qz6
    public final void q(pz6 pz6Var, long j) {
        this.b = pz6Var;
        this.a.q(this, j);
    }

    @Override // qz6
    public final gac r() {
        return this.a.r();
    }

    @Override // iga
    public final boolean s(sg6 sg6Var) {
        return this.a.s(sg6Var);
    }

    @Override // iga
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

    @Override // iga
    public final void u(long j) {
        this.a.u(j);
    }
}
