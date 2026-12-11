// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jl2 implements ez6, dz6 {
    public final ez6 a;
    public dz6 b;
    public il2[] c = new il2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public ll2 s;

    public jl2(ez6 ez6Var, boolean z, long j, long j2, int i) {
        this.a = ez6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // dz6
    public final void a(ez6 ez6Var) {
        if (this.s != null) {
            return;
        }
        dz6 dz6Var = this.b;
        dz6Var.getClass();
        dz6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // ez6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(m94[] m94VarArr, boolean[] zArr, o0a[] o0aVarArr, boolean[] zArr2, long j) {
        boolean z;
        m94 m94Var;
        this.c = new il2[o0aVarArr.length];
        o0a[] o0aVarArr2 = new o0a[o0aVarArr.length];
        int i = 0;
        while (true) {
            o0a o0aVar = null;
            if (i >= o0aVarArr.length) {
                break;
            }
            il2[] il2VarArr = this.c;
            il2 il2Var = (il2) o0aVarArr[i];
            il2VarArr[i] = il2Var;
            if (il2Var != null) {
                o0aVar = il2Var.a;
            }
            o0aVarArr2[i] = o0aVar;
            i++;
        }
        long c = this.a.c(m94VarArr, zArr, o0aVarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= o0aVarArr.length) {
                break;
            }
            o0a o0aVar2 = o0aVarArr2[i2];
            il2[] il2VarArr2 = this.c;
            if (o0aVar2 == null) {
                il2VarArr2[i2] = null;
            } else {
                il2 il2Var2 = il2VarArr2[i2];
                if (il2Var2 == null || il2Var2.a != o0aVar2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (m94Var = m94VarArr[i2]) == null) {
                            z = false;
                        } else {
                            sr4 n = m94Var.n();
                            z = !tl7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    il2[] il2VarArr3 = this.c;
                    o0a o0aVar3 = o0aVarArr2[i2];
                    o0aVar3.getClass();
                    il2VarArr3[i2] = new il2(this, o0aVar3, z3);
                    z2 |= z3;
                }
            }
            o0aVarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // ez6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // aga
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

    @Override // zfa
    public final void f(aga agaVar) {
        dz6 dz6Var = this.b;
        dz6Var.getClass();
        dz6Var.f(this);
    }

    @Override // aga
    public final boolean g() {
        return this.a.g();
    }

    @Override // ez6
    public final long i(long j, r6a r6aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = nkc.j(r6aVar.a, 0L, j - j2);
        long j4 = r6aVar.b;
        long j5 = this.r;
        long j6 = nkc.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != r6aVar.a || j6 != r6aVar.b) {
            r6aVar = new r6a(j3, j6);
        }
        return this.a.i(j, r6aVar);
    }

    @Override // ez6
    public final void k() {
        ll2 ll2Var = this.s;
        if (ll2Var != null) {
            throw ll2Var;
        }
        this.a.k();
    }

    @Override // ez6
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

    @Override // ez6
    public final void m(long j) {
        this.a.m(j);
    }

    @Override // ez6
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

    @Override // ez6
    public final void p(dz6 dz6Var, long j) {
        this.b = dz6Var;
        this.a.p(this, j);
    }

    @Override // ez6
    public final aac q() {
        return this.a.q();
    }

    @Override // aga
    public final boolean s(rg6 rg6Var) {
        return this.a.s(rg6Var);
    }

    @Override // aga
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

    @Override // aga
    public final void u(long j) {
        this.a.u(j);
    }
}
