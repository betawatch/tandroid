// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ezb implements gy6, fy6 {
    public final gy6 a;
    public final long b;
    public fy6 c;

    public ezb(gy6 gy6Var, long j) {
        this.a = gy6Var;
        this.b = j;
    }

    @Override // fy6
    public final void a(gy6 gy6Var) {
        fy6 fy6Var = this.c;
        fy6Var.getClass();
        fy6Var.a(this);
    }

    @Override // gy6
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        rz9[] rz9VarArr2 = new rz9[rz9VarArr.length];
        int i = 0;
        while (true) {
            rz9 rz9Var = null;
            if (i >= rz9VarArr.length) {
                break;
            }
            dzb dzbVar = (dzb) rz9VarArr[i];
            if (dzbVar != null) {
                rz9Var = dzbVar.a;
            }
            rz9VarArr2[i] = rz9Var;
            i++;
        }
        gy6 gy6Var = this.a;
        long j2 = this.b;
        long c = gy6Var.c(f94VarArr, zArr, rz9VarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < rz9VarArr.length; i2++) {
            rz9 rz9Var2 = rz9VarArr2[i2];
            if (rz9Var2 == null) {
                rz9VarArr[i2] = null;
            } else {
                rz9 rz9Var3 = rz9VarArr[i2];
                if (rz9Var3 == null || ((dzb) rz9Var3).a != rz9Var2) {
                    rz9VarArr[i2] = new dzb(rz9Var2, j2);
                }
            }
        }
        return c + j2;
    }

    @Override // gy6
    public final void d() {
        String str = wjc.a;
        this.a.d();
    }

    @Override // cfa
    public final long e() {
        long e = this.a.e();
        if (e == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return e + this.b;
    }

    @Override // cfa
    public final boolean f() {
        return this.a.f();
    }

    @Override // bfa
    public final void g(cfa cfaVar) {
        fy6 fy6Var = this.c;
        fy6Var.getClass();
        fy6Var.g(this);
    }

    @Override // gy6
    public final long h(long j, t5a t5aVar) {
        long j2 = this.b;
        return this.a.h(j - j2, t5aVar) + j2;
    }

    @Override // gy6
    public final void j() {
        this.a.j();
    }

    @Override // gy6
    public final long k(long j) {
        long j2 = this.b;
        return this.a.k(j - j2) + j2;
    }

    @Override // gy6
    public final void l(long j) {
        this.a.l(j - this.b);
    }

    @Override // gy6
    public final long n() {
        long n = this.a.n();
        if (n == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return n + this.b;
    }

    @Override // gy6
    public final void o(fy6 fy6Var, long j) {
        this.c = fy6Var;
        this.a.o(this, j - this.b);
    }

    @Override // gy6
    public final g9c q() {
        return this.a.q();
    }

    @Override // cfa
    public final boolean r(if6 if6Var) {
        hf6 hf6Var = new hf6();
        long j = if6Var.a;
        hf6Var.b = if6Var.b;
        hf6Var.c = if6Var.c;
        hf6Var.a = j - this.b;
        return this.a.r(new if6(hf6Var));
    }

    @Override // cfa
    public final long s() {
        long s = this.a.s();
        if (s == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return s + this.b;
    }

    @Override // cfa
    public final void t(long j) {
        this.a.t(j - this.b);
    }
}
