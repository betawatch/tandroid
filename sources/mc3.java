// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mc3 {
    public final n41 a;
    public final li9 b;
    public final vh0 c;
    public final i83 d;
    public final long e;
    public final long f;

    public mc3(long j, li9 li9Var, vh0 vh0Var, n41 n41Var, long j2, i83 i83Var) {
        this.e = j;
        this.b = li9Var;
        this.c = vh0Var;
        this.f = j2;
        this.a = n41Var;
        this.d = i83Var;
    }

    public final mc3 a(long j, li9 li9Var) {
        long C;
        i83 b = this.b.b();
        i83 b2 = li9Var.b();
        if (b == null || b2 == null || !b.N() || b.W(j) == 0 || b2.W(j) == 0) {
            return new mc3(j, li9Var, this.c, this.a, this.f, b2);
        }
        long W = b.W(j);
        long S = b.S();
        long f = b.f(S);
        long j2 = W + S;
        long j3 = j2 - 1;
        long k = b.k(j3, j) + b.f(j3);
        long S2 = b2.S();
        long f2 = b2.f(S2);
        long j4 = this.f;
        if (k == f2) {
            C = (j2 - S2) + j4;
        } else {
            if (k < f2) {
                throw new ii0();
            }
            C = f2 < f ? j4 - (b2.C(f, j) - S) : (b.C(f2, j) - S2) + j4;
        }
        return new mc3(j, li9Var, this.c, this.a, C, b2);
    }

    public final long b(long j) {
        i83 i83Var = this.d;
        i83Var.getClass();
        long j2 = this.e;
        long l = i83Var.l(j2, j) + this.f;
        i83Var.getClass();
        return (i83Var.Y(j2, j) + l) - 1;
    }

    public final long c() {
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        i83 i83Var = this.d;
        i83Var.getClass();
        return i83Var.N() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
