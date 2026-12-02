// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class tb3 {
    public final a41 a;
    public final pg9 b;
    public final hh0 c;
    public final p73 d;
    public final long e;
    public final long f;

    public tb3(long j, pg9 pg9Var, hh0 hh0Var, a41 a41Var, long j2, p73 p73Var) {
        this.e = j;
        this.b = pg9Var;
        this.c = hh0Var;
        this.f = j2;
        this.a = a41Var;
        this.d = p73Var;
    }

    public final tb3 a(long j, pg9 pg9Var) {
        long K;
        p73 b = this.b.b();
        p73 b2 = pg9Var.b();
        if (b == null || b2 == null || !b.U() || b.b0(j) == 0 || b2.b0(j) == 0) {
            return new tb3(j, pg9Var, this.c, this.a, this.f, b2);
        }
        long b0 = b.b0(j);
        long Z = b.Z();
        long f = b.f(Z);
        long j2 = b0 + Z;
        long j3 = j2 - 1;
        long j4 = b.j(j3, j) + b.f(j3);
        long Z2 = b2.Z();
        long f2 = b2.f(Z2);
        long j5 = this.f;
        if (j4 == f2) {
            K = (j2 - Z2) + j5;
        } else {
            if (j4 < f2) {
                throw new uh0();
            }
            K = f2 < f ? j5 - (b2.K(f, j) - Z) : (b.K(f2, j) - Z2) + j5;
        }
        return new tb3(j, pg9Var, this.c, this.a, K, b2);
    }

    public final long b(long j) {
        p73 p73Var = this.d;
        p73Var.getClass();
        long j2 = this.e;
        long l = p73Var.l(j2, j) + this.f;
        p73Var.getClass();
        return (p73Var.g0(j2, j) + l) - 1;
    }

    public final long c() {
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.b0(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.j(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.f(j - this.f);
    }

    public final boolean f(long j, long j2) {
        p73 p73Var = this.d;
        p73Var.getClass();
        return p73Var.U() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
