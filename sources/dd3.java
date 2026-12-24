// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class dd3 {
    public final u41 a;
    public final tm9 b;
    public final gi0 c;
    public final z83 d;
    public final long e;
    public final long f;

    public dd3(long j, tm9 tm9Var, gi0 gi0Var, u41 u41Var, long j2, z83 z83Var) {
        this.e = j;
        this.b = tm9Var;
        this.c = gi0Var;
        this.f = j2;
        this.a = u41Var;
        this.d = z83Var;
    }

    public final dd3 a(long j, tm9 tm9Var) {
        long K0;
        z83 c = this.b.c();
        z83 c2 = tm9Var.c();
        if (c == null || c2 == null || !c.I1() || c.l2(j) == 0 || c2.l2(j) == 0) {
            return new dd3(j, tm9Var, this.c, this.a, this.f, c2);
        }
        long l2 = c.l2(j);
        long c22 = c.c2();
        long a = c.a(c22);
        long j2 = l2 + c22;
        long j3 = j2 - 1;
        long x = c.x(j3, j) + c.a(j3);
        long c23 = c2.c2();
        long a2 = c2.a(c23);
        long j4 = this.f;
        if (x == a2) {
            K0 = (j2 - c23) + j4;
        } else {
            if (x < a2) {
                throw new ti0();
            }
            K0 = a2 < a ? j4 - (c2.K0(a, j) - c22) : (c.K0(a2, j) - c23) + j4;
        }
        return new dd3(j, tm9Var, this.c, this.a, K0, c2);
    }

    public final long b(long j) {
        z83 z83Var = this.d;
        z83Var.getClass();
        long j2 = this.e;
        long I = z83Var.I(j2, j) + this.f;
        z83Var.getClass();
        return (z83Var.n2(j2, j) + I) - 1;
    }

    public final long c() {
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.l2(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.x(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.a(j - this.f);
    }

    public final boolean f(long j, long j2) {
        z83 z83Var = this.d;
        z83Var.getClass();
        return z83Var.I1() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
