// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class c2c implements f07, e07 {
    public final f07 a;
    public final long b;
    public e07 c;

    public c2c(f07 f07Var, long j) {
        this.a = f07Var;
        this.b = j;
    }

    @Override // e07
    public final void a(f07 f07Var) {
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.a(this);
    }

    @Override // kha
    public final void c(lha lhaVar) {
        e07 e07Var = this.c;
        e07Var.getClass();
        e07Var.c(this);
    }

    @Override // lha
    public final boolean d() {
        return this.a.d();
    }

    @Override // f07
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        a2a[] a2aVarArr2 = new a2a[a2aVarArr.length];
        int i = 0;
        while (true) {
            a2a a2aVar = null;
            if (i >= a2aVarArr.length) {
                break;
            }
            b2c b2cVar = (b2c) a2aVarArr[i];
            if (b2cVar != null) {
                a2aVar = b2cVar.a;
            }
            a2aVarArr2[i] = a2aVar;
            i++;
        }
        f07 f07Var = this.a;
        long j2 = this.b;
        long e = f07Var.e(da4VarArr, zArr, a2aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < a2aVarArr.length; i2++) {
            a2a a2aVar2 = a2aVarArr2[i2];
            if (a2aVar2 == null) {
                a2aVarArr[i2] = null;
            } else {
                a2a a2aVar3 = a2aVarArr[i2];
                if (a2aVar3 == null || ((b2c) a2aVar3).a != a2aVar2) {
                    a2aVarArr[i2] = new b2c(a2aVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override // f07
    public final void f() {
        String str = smc.a;
        this.a.f();
    }

    @Override // lha
    public final long g() {
        long g = this.a.g();
        if (g == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return g + this.b;
    }

    @Override // f07
    public final long h(long j, b8a b8aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, b8aVar) + j2;
    }

    @Override // f07
    public final void k() {
        this.a.k();
    }

    @Override // f07
    public final long m(long j) {
        long j2 = this.b;
        return this.a.m(j - j2) + j2;
    }

    @Override // f07
    public final void n(long j) {
        this.a.n(j - this.b);
    }

    @Override // f07
    public final long p() {
        long p = this.a.p();
        if (p == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return p + this.b;
    }

    @Override // f07
    public final void q(e07 e07Var, long j) {
        this.c = e07Var;
        this.a.q(this, j - this.b);
    }

    @Override // f07
    public final ecc s() {
        return this.a.s();
    }

    @Override // lha
    public final boolean u(sh6 sh6Var) {
        rh6 rh6Var = new rh6();
        long j = sh6Var.a;
        rh6Var.b = sh6Var.b;
        rh6Var.c = sh6Var.c;
        rh6Var.a = j - this.b;
        return this.a.u(new sh6(rh6Var));
    }

    @Override // lha
    public final long v() {
        long v = this.a.v();
        if (v == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return v + this.b;
    }

    @Override // lha
    public final void w(long j) {
        this.a.w(j - this.b);
    }
}
