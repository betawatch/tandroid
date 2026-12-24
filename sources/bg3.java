// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bg3 {
    public final o61 a;
    public final nt9 b;
    public final sj0 c;
    public final ob3 d;
    public final long e;
    public final long f;

    public bg3(long j, nt9 nt9Var, sj0 sj0Var, o61 o61Var, long j2, ob3 ob3Var) {
        this.e = j;
        this.b = nt9Var;
        this.c = sj0Var;
        this.f = j2;
        this.a = o61Var;
        this.d = ob3Var;
    }

    public final bg3 a(long j, nt9 nt9Var) {
        long B0;
        ob3 b = this.b.b();
        ob3 b2 = nt9Var.b();
        if (b == null || b2 == null || !b.w1() || b.W1(j) == 0 || b2.W1(j) == 0) {
            return new bg3(j, nt9Var, this.c, this.a, this.f, b2);
        }
        long W1 = b.W1(j);
        long O1 = b.O1();
        long d = b.d(O1);
        long j2 = W1 + O1;
        long j3 = j2 - 1;
        long l = b.l(j3, j) + b.d(j3);
        long O12 = b2.O1();
        long d2 = b2.d(O12);
        long j4 = this.f;
        if (l == d2) {
            B0 = (j2 - O12) + j4;
        } else {
            if (l < d2) {
                throw new fk0();
            }
            B0 = d2 < d ? j4 - (b2.B0(d, j) - O1) : (b.B0(d2, j) - O12) + j4;
        }
        return new bg3(j, nt9Var, this.c, this.a, B0, b2);
    }

    public final long b(long j) {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        long j2 = this.e;
        long u = ob3Var.u(j2, j) + this.f;
        ob3Var.getClass();
        return (ob3Var.Y1(j2, j) + u) - 1;
    }

    public final long c() {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.W1(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.l(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.d(j - this.f);
    }

    public final boolean f(long j, long j2) {
        ob3 ob3Var = this.d;
        ob3Var.getClass();
        return ob3Var.w1() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
