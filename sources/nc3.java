// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nc3 {
    public final n41 a;
    public final fh9 b;
    public final vh0 c;
    public final j83 d;
    public final long e;
    public final long f;

    public nc3(long j, fh9 fh9Var, vh0 vh0Var, n41 n41Var, long j2, j83 j83Var) {
        this.e = j;
        this.b = fh9Var;
        this.c = vh0Var;
        this.f = j2;
        this.a = n41Var;
        this.d = j83Var;
    }

    public final nc3 a(long j, fh9 fh9Var) {
        long w;
        j83 b = this.b.b();
        j83 b2 = fh9Var.b();
        if (b == null || b2 == null || !b.H() || b.W(j) == 0 || b2.W(j) == 0) {
            return new nc3(j, fh9Var, this.c, this.a, this.f, b2);
        }
        long W = b.W(j);
        long Q = b.Q();
        long f = b.f(Q);
        long j2 = W + Q;
        long j3 = j2 - 1;
        long k = b.k(j3, j) + b.f(j3);
        long Q2 = b2.Q();
        long f2 = b2.f(Q2);
        long j4 = this.f;
        if (k == f2) {
            w = (j2 - Q2) + j4;
        } else {
            if (k < f2) {
                throw new ii0();
            }
            w = f2 < f ? j4 - (b2.w(f, j) - Q) : (b.w(f2, j) - Q2) + j4;
        }
        return new nc3(j, fh9Var, this.c, this.a, w, b2);
    }

    public final long b(long j) {
        j83 j83Var = this.d;
        j83Var.getClass();
        long j2 = this.e;
        long l = j83Var.l(j2, j) + this.f;
        j83Var.getClass();
        return (j83Var.Y(j2, j) + l) - 1;
    }

    public final long c() {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.W(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        j83 j83Var = this.d;
        j83Var.getClass();
        return j83Var.H() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
