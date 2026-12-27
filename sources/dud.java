// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dud implements o67, n67 {
    public final o67 a;
    public final long b;
    public n67 c;

    public dud(o67 o67Var, long j) {
        this.a = o67Var;
        this.b = j;
    }

    @Override // o67
    public final long c(long j) {
        long j2 = this.b;
        long c = this.a.c(j == Long.MIN_VALUE ? Long.MIN_VALUE : j - j2);
        if (c == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return c + j2;
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        n67 n67Var = this.c;
        n67Var.getClass();
        n67Var.c0(this);
    }

    @Override // o67
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        v9a[] v9aVarArr2 = new v9a[v9aVarArr.length];
        int i = 0;
        while (true) {
            v9a v9aVar = null;
            if (i >= v9aVarArr.length) {
                break;
            }
            cud cudVar = (cud) v9aVarArr[i];
            if (cudVar != null) {
                v9aVar = cudVar.a;
            }
            v9aVarArr2[i] = v9aVar;
            i++;
        }
        o67 o67Var = this.a;
        long j2 = this.b;
        long e = o67Var.e(fe4VarArr, zArr, v9aVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < v9aVarArr.length; i2++) {
            v9a v9aVar2 = v9aVarArr2[i2];
            if (v9aVar2 == null) {
                v9aVarArr[i2] = null;
            } else {
                v9a v9aVar3 = v9aVarArr[i2];
                if (v9aVar3 == null || ((cud) v9aVar3).a != v9aVar2) {
                    v9aVarArr[i2] = new cud(v9aVar2, j2);
                }
            }
        }
        return e + j2;
    }

    @Override // spa
    public final boolean f() {
        return this.a.f();
    }

    @Override // o67
    public final void g() {
        String str = ufe.a;
        this.a.g();
    }

    @Override // spa
    public final long h() {
        long h = this.a.h();
        if (h == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return h + this.b;
    }

    @Override // o67
    public final long i(long j, cga cgaVar) {
        long j2 = this.b;
        return this.a.i(j - j2, cgaVar) + j2;
    }

    @Override // o67
    public final void k() {
        this.a.k();
    }

    @Override // o67
    public final long l(long j) {
        long j2 = this.b;
        return this.a.l(j - j2) + j2;
    }

    @Override // o67
    public final void m(long j) {
        this.a.m(j - this.b);
    }

    @Override // o67
    public final long o() {
        long o = this.a.o();
        if (o == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return o + this.b;
    }

    @Override // o67
    public final void q(n67 n67Var, long j) {
        this.c = n67Var;
        this.a.q(this, j - this.b);
    }

    @Override // o67
    public final j4e r() {
        return this.a.r();
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        vn6 vn6Var = new vn6();
        long j = wn6Var.a;
        vn6Var.b = wn6Var.b;
        vn6Var.c = wn6Var.c;
        vn6Var.a = j - this.b;
        return this.a.s(new wn6(vn6Var));
    }

    @Override // spa
    public final long t() {
        long t = this.a.t();
        if (t == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return t + this.b;
    }

    @Override // spa
    public final void v(long j) {
        this.a.v(j - this.b);
    }

    @Override // n67
    public final void w(o67 o67Var) {
        n67 n67Var = this.c;
        n67Var.getClass();
        n67Var.w(this);
    }
}
