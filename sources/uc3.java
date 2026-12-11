// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class uc3 {
    public final x41 a;
    public final rj9 b;
    public final gi0 c;
    public final q83 d;
    public final long e;
    public final long f;

    public uc3(long j, rj9 rj9Var, gi0 gi0Var, x41 x41Var, long j2, q83 q83Var) {
        this.e = j;
        this.b = rj9Var;
        this.c = gi0Var;
        this.f = j2;
        this.a = x41Var;
        this.d = q83Var;
    }

    public final uc3 a(long j, rj9 rj9Var) {
        long D;
        q83 b = this.b.b();
        q83 b2 = rj9Var.b();
        if (b == null || b2 == null || !b.J() || b.S(j) == 0 || b2.S(j) == 0) {
            return new uc3(j, rj9Var, this.c, this.a, this.f, b2);
        }
        long S = b.S(j);
        long P = b.P();
        long e = b.e(P);
        long j2 = S + P;
        long j3 = j2 - 1;
        long j4 = b.j(j3, j) + b.e(j3);
        long P2 = b2.P();
        long e2 = b2.e(P2);
        long j5 = this.f;
        if (j4 == e2) {
            D = (j2 - P2) + j5;
        } else {
            if (j4 < e2) {
                throw new ti0();
            }
            D = e2 < e ? j5 - (b2.D(e, j) - P) : (b.D(e2, j) - P2) + j5;
        }
        return new uc3(j, rj9Var, this.c, this.a, D, b2);
    }

    public final long b(long j) {
        q83 q83Var = this.d;
        q83Var.getClass();
        long j2 = this.e;
        long l = q83Var.l(j2, j) + this.f;
        q83Var.getClass();
        return (q83Var.U(j2, j) + l) - 1;
    }

    public final long c() {
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.S(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.e(j - this.f);
    }

    public final boolean f(long j, long j2) {
        q83 q83Var = this.d;
        q83Var.getClass();
        return q83Var.J() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
