// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sf3 {
    public final h61 a;
    public final hs9 b;
    public final pj0 c;
    public final fb3 d;
    public final long e;
    public final long f;

    public sf3(long j, hs9 hs9Var, pj0 pj0Var, h61 h61Var, long j2, fb3 fb3Var) {
        this.e = j;
        this.b = hs9Var;
        this.c = pj0Var;
        this.f = j2;
        this.a = h61Var;
        this.d = fb3Var;
    }

    public final sf3 a(long j, hs9 hs9Var) {
        long B0;
        fb3 b = this.b.b();
        fb3 b2 = hs9Var.b();
        if (b == null || b2 == null || !b.s1() || b.Z1(j) == 0 || b2.Z1(j) == 0) {
            return new sf3(j, hs9Var, this.c, this.a, this.f, b2);
        }
        long Z1 = b.Z1(j);
        long R1 = b.R1();
        long f = b.f(R1);
        long j2 = Z1 + R1;
        long j3 = j2 - 1;
        long t = b.t(j3, j) + b.f(j3);
        long R12 = b2.R1();
        long f2 = b2.f(R12);
        long j4 = this.f;
        if (t == f2) {
            B0 = (j2 - R12) + j4;
        } else {
            if (t < f2) {
                throw new ck0();
            }
            B0 = f2 < f ? j4 - (b2.B0(f, j) - R1) : (b.B0(f2, j) - R12) + j4;
        }
        return new sf3(j, hs9Var, this.c, this.a, B0, b2);
    }

    public final long b(long j) {
        fb3 fb3Var = this.d;
        fb3Var.getClass();
        long j2 = this.e;
        long y = fb3Var.y(j2, j) + this.f;
        fb3Var.getClass();
        return (fb3Var.b2(j2, j) + y) - 1;
    }

    public final long c() {
        fb3 fb3Var = this.d;
        fb3Var.getClass();
        return fb3Var.Z1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        fb3 fb3Var = this.d;
        fb3Var.getClass();
        return fb3Var.t(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        fb3 fb3Var = this.d;
        fb3Var.getClass();
        return fb3Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        fb3 fb3Var = this.d;
        fb3Var.getClass();
        return fb3Var.s1() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
