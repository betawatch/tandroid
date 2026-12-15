// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class id3 {
    public final x41 a;
    public final yk9 b;
    public final gi0 c;
    public final e93 d;
    public final long e;
    public final long f;

    public id3(long j, yk9 yk9Var, gi0 gi0Var, x41 x41Var, long j2, e93 e93Var) {
        this.e = j;
        this.b = yk9Var;
        this.c = gi0Var;
        this.f = j2;
        this.a = x41Var;
        this.d = e93Var;
    }

    public final id3 a(long j, yk9 yk9Var) {
        long A0;
        e93 b = this.b.b();
        e93 b2 = yk9Var.b();
        if (b == null || b2 == null || !b.i1() || b.Z1(j) == 0 || b2.Z1(j) == 0) {
            return new id3(j, yk9Var, this.c, this.a, this.f, b2);
        }
        long Z1 = b.Z1(j);
        long P1 = b.P1();
        long c = b.c(P1);
        long j2 = Z1 + P1;
        long j3 = j2 - 1;
        long y = b.y(j3, j) + b.c(j3);
        long P12 = b2.P1();
        long c2 = b2.c(P12);
        long j4 = this.f;
        if (y == c2) {
            A0 = (j2 - P12) + j4;
        } else {
            if (y < c2) {
                throw new ti0();
            }
            A0 = c2 < c ? j4 - (b2.A0(c, j) - P1) : (b.A0(c2, j) - P12) + j4;
        }
        return new id3(j, yk9Var, this.c, this.a, A0, b2);
    }

    public final long b(long j) {
        e93 e93Var = this.d;
        e93Var.getClass();
        long j2 = this.e;
        long F = e93Var.F(j2, j) + this.f;
        e93Var.getClass();
        return (e93Var.g2(j2, j) + F) - 1;
    }

    public final long c() {
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.Z1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.y(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.c(j - this.f);
    }

    public final boolean f(long j, long j2) {
        e93 e93Var = this.d;
        e93Var.getClass();
        return e93Var.i1() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
