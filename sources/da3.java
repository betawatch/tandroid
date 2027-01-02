// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class da3 {
    public final o41 a;
    public final pc9 b;
    public final pi0 c;
    public final r53 d;
    public final long e;
    public final long f;

    public da3(long j, pc9 pc9Var, pi0 pi0Var, o41 o41Var, long j2, r53 r53Var) {
        this.e = j;
        this.b = pc9Var;
        this.c = pi0Var;
        this.f = j2;
        this.a = o41Var;
        this.d = r53Var;
    }

    public final da3 a(long j, pc9 pc9Var) {
        long T;
        r53 b = this.b.b();
        r53 b2 = pc9Var.b();
        if (b == null || b2 == null || !b.e0() || b.h0(j) == 0 || b2.h0(j) == 0) {
            return new da3(j, pc9Var, this.c, this.a, this.f, b2);
        }
        long h0 = b.h0(j);
        long g0 = b.g0();
        long c = b.c(g0);
        long j2 = h0 + g0;
        long j3 = j2 - 1;
        long l = b.l(j3, j) + b.c(j3);
        long g02 = b2.g0();
        long c2 = b2.c(g02);
        long j4 = this.f;
        if (l == c2) {
            T = (j2 - g02) + j4;
        } else {
            if (l < c2) {
                throw new cj0();
            }
            T = c2 < c ? j4 - (b2.T(c, j) - g0) : (b.T(c2, j) - g02) + j4;
        }
        return new da3(j, pc9Var, this.c, this.a, T, b2);
    }

    public final long b(long j) {
        r53 r53Var = this.d;
        r53Var.getClass();
        long j2 = this.e;
        long n = r53Var.n(j2, j) + this.f;
        r53Var.getClass();
        return (r53Var.j0(j2, j) + n) - 1;
    }

    public final long c() {
        r53 r53Var = this.d;
        r53Var.getClass();
        return r53Var.h0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        r53 r53Var = this.d;
        r53Var.getClass();
        return r53Var.l(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        r53 r53Var = this.d;
        r53Var.getClass();
        return r53Var.c(j - this.f);
    }

    public final boolean f(long j, long j2) {
        r53 r53Var = this.d;
        r53Var.getClass();
        return r53Var.e0() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
