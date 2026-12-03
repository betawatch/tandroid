// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mc3 {
    public final m41 a;
    public final fh9 b;
    public final uh0 c;
    public final i83 d;
    public final long e;
    public final long f;

    public mc3(long j, fh9 fh9Var, uh0 uh0Var, m41 m41Var, long j2, i83 i83Var) {
        this.e = j;
        this.b = fh9Var;
        this.c = uh0Var;
        this.f = j2;
        this.a = m41Var;
        this.d = i83Var;
    }

    public final mc3 a(long j, fh9 fh9Var) {
        long w;
        i83 b = this.b.b();
        i83 b2 = fh9Var.b();
        if (b == null || b2 == null || !b.H() || b.W(j) == 0 || b2.W(j) == 0) {
            return new mc3(j, fh9Var, this.c, this.a, this.f, b2);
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
                throw new hi0();
            }
            w = f2 < f ? j4 - (b2.w(f, j) - Q) : (b.w(f2, j) - Q2) + j4;
        }
        return new mc3(j, fh9Var, this.c, this.a, w, b2);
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
        return i83Var.H() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
