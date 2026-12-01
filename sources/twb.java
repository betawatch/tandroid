// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class twb implements cx6, bx6 {
    public final cx6 a;
    public final long b;
    public bx6 c;

    public twb(cx6 cx6Var, long j) {
        this.a = cx6Var;
        this.b = j;
    }

    @Override // bx6
    public final void a(cx6 cx6Var) {
        bx6 bx6Var = this.c;
        bx6Var.getClass();
        bx6Var.a(this);
    }

    @Override // cx6
    public final long c(l84[] l84VarArr, boolean[] zArr, tx9[] tx9VarArr, boolean[] zArr2, long j) {
        tx9[] tx9VarArr2 = new tx9[tx9VarArr.length];
        int i = 0;
        while (true) {
            tx9 tx9Var = null;
            if (i >= tx9VarArr.length) {
                break;
            }
            swb swbVar = (swb) tx9VarArr[i];
            if (swbVar != null) {
                tx9Var = swbVar.a;
            }
            tx9VarArr2[i] = tx9Var;
            i++;
        }
        cx6 cx6Var = this.a;
        long j2 = this.b;
        long c = cx6Var.c(l84VarArr, zArr, tx9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < tx9VarArr.length; i2++) {
            tx9 tx9Var2 = tx9VarArr2[i2];
            if (tx9Var2 == null) {
                tx9VarArr[i2] = null;
            } else {
                tx9 tx9Var3 = tx9VarArr[i2];
                if (tx9Var3 == null || ((swb) tx9Var3).a != tx9Var2) {
                    tx9VarArr[i2] = new swb(tx9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override // cx6
    public final void d() {
        String str = jhc.a;
        this.a.d();
    }

    @Override // fda
    public final long e() {
        long e = this.a.e();
        if (e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e + this.b;
    }

    @Override // fda
    public final boolean f() {
        return this.a.f();
    }

    @Override // cx6
    public final long h(long j, u3a u3aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, u3aVar) + j2;
    }

    @Override // cx6
    public final void j() {
        this.a.j();
    }

    @Override // cx6
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // cx6
    public final void l(long j) {
        this.a.l(j - this.b);
    }

    @Override // cx6
    public final long n() {
        long n = this.a.n();
        if (n == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return n + this.b;
    }

    @Override // cx6
    public final void o(bx6 bx6Var, long j) {
        this.c = bx6Var;
        this.a.o(this, j - this.b);
    }

    @Override // cx6
    public final x6c q() {
        return this.a.q();
    }

    @Override // fda
    public final boolean r(de6 de6Var) {
        ce6 ce6Var = new ce6();
        long j = de6Var.a;
        ce6Var.b = de6Var.b;
        ce6Var.c = de6Var.c;
        ce6Var.a = j - this.b;
        return this.a.r(new de6(ce6Var));
    }

    @Override // fda
    public final long s() {
        long s = this.a.s();
        if (s == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s + this.b;
    }

    @Override // fda
    public final void t(long j) {
        this.a.t(j - this.b);
    }

    @Override // eda
    public final void z(fda fdaVar) {
        bx6 bx6Var = this.c;
        bx6Var.getClass();
        bx6Var.z(this);
    }
}
