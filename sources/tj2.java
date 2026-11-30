// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tj2 implements bv6, av6 {
    public final bv6 a;
    public av6 b;
    public sj2[] c = new sj2[0];
    public long d;
    public boolean e;
    public boolean f;
    public long h;
    public long n;
    public long r;
    public vj2 s;

    public tj2(bv6 bv6Var, boolean z, long j, long j2, int i) {
        this.a = bv6Var;
        this.d = z ? j : -9223372036854775807L;
        this.h = -9223372036854775807L;
        this.n = j;
        this.r = j2;
    }

    @Override // av6
    public final void a(bv6 bv6Var) {
        if (this.s != null) {
            return;
        }
        av6 av6Var = this.b;
        av6Var.getClass();
        av6Var.a(this);
    }

    public final boolean b() {
        return (this.d == -9223372036854775807L || this.e) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r4 == false) goto L34;
     */
    @Override // bv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        boolean z;
        n74 n74Var;
        this.c = new sj2[jv9VarArr.length];
        jv9[] jv9VarArr2 = new jv9[jv9VarArr.length];
        int i = 0;
        while (true) {
            jv9 jv9Var = null;
            if (i >= jv9VarArr.length) {
                break;
            }
            sj2[] sj2VarArr = this.c;
            sj2 sj2Var = (sj2) jv9VarArr[i];
            sj2VarArr[i] = sj2Var;
            if (sj2Var != null) {
                jv9Var = sj2Var.a;
            }
            jv9VarArr2[i] = jv9Var;
            i++;
        }
        long c = this.a.c(n74VarArr, zArr, jv9VarArr2, zArr2, j);
        long j2 = this.r;
        long max = Math.max(c, j);
        if (j2 != Long.MIN_VALUE) {
            max = Math.min(max, j2);
        }
        int i2 = 0;
        boolean z2 = false;
        while (true) {
            boolean z3 = true;
            if (i2 >= jv9VarArr.length) {
                break;
            }
            jv9 jv9Var2 = jv9VarArr2[i2];
            sj2[] sj2VarArr2 = this.c;
            if (jv9Var2 == null) {
                sj2VarArr2[i2] = null;
            } else {
                sj2 sj2Var2 = sj2VarArr2[i2];
                if (sj2Var2 == null || sj2Var2.a != jv9Var2) {
                    if (b()) {
                        if (c < j) {
                            z = true;
                        } else if (c == 0 || (n74Var = n74VarArr[i2]) == null) {
                            z = false;
                        } else {
                            ip4 n = n74Var.n();
                            z = !lh7.a(n.t, n.l);
                        }
                    }
                    z3 = false;
                    sj2[] sj2VarArr3 = this.c;
                    jv9 jv9Var3 = jv9VarArr2[i2];
                    jv9Var3.getClass();
                    sj2VarArr3[i2] = new sj2(this, jv9Var3, z3);
                    z2 |= z3;
                }
            }
            jv9VarArr[i2] = this.c[i2];
            i2++;
        }
        this.d = z2 ? max : -9223372036854775807L;
        if (this.f) {
            this.e = true;
        }
        return max;
    }

    @Override // bv6
    public final void d() {
        this.f = true;
        this.a.d();
    }

    @Override // vaa
    public final boolean e() {
        return this.a.e();
    }

    @Override // uaa
    public final void f(vaa vaaVar) {
        av6 av6Var = this.b;
        av6Var.getClass();
        av6Var.f(this);
    }

    @Override // vaa
    public final long h() {
        long h = this.a.h();
        if (h != Long.MIN_VALUE) {
            long j = this.r;
            if (j == Long.MIN_VALUE || h < j) {
                return h;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // bv6
    public final long j(long j, l1a l1aVar) {
        long j2 = this.n;
        if (j == j2) {
            return j2;
        }
        long j3 = xec.j(l1aVar.a, 0L, j - j2);
        long j4 = l1aVar.b;
        long j5 = this.r;
        long j6 = xec.j(j4, 0L, j5 == Long.MIN_VALUE ? Long.MAX_VALUE : j5 - j);
        if (j3 != l1aVar.a || j6 != l1aVar.b) {
            l1aVar = new l1a(j3, j6);
        }
        return this.a.j(j, l1aVar);
    }

    @Override // bv6
    public final void l() {
        vj2 vj2Var = this.s;
        if (vj2Var != null) {
            throw vj2Var;
        }
        this.a.l();
    }

    @Override // bv6
    public final long m(long j) {
        this.d = -9223372036854775807L;
        for (sj2 sj2Var : this.c) {
            if (sj2Var != null) {
                sj2Var.c = false;
            }
        }
        long m = this.a.m(j);
        long j2 = this.n;
        long j3 = this.r;
        long max = Math.max(m, j2);
        return j3 != Long.MIN_VALUE ? Math.min(max, j3) : max;
    }

    @Override // bv6
    public final void n(long j) {
        this.a.n(j);
    }

    @Override // bv6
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

    @Override // bv6
    public final void q(av6 av6Var, long j) {
        this.b = av6Var;
        this.a.q(this, j);
    }

    @Override // bv6
    public final l4c r() {
        return this.a.r();
    }

    @Override // vaa
    public final boolean s(bc6 bc6Var) {
        return this.a.s(bc6Var);
    }

    @Override // vaa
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

    @Override // vaa
    public final void u(long j) {
        this.a.u(j);
    }
}
