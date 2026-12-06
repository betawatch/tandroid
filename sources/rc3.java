// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rc3 {
    public final s41 a;
    public final wi9 b;
    public final ai0 c;
    public final n83 d;
    public final long e;
    public final long f;

    public rc3(long j, wi9 wi9Var, ai0 ai0Var, s41 s41Var, long j2, n83 n83Var) {
        this.e = j;
        this.b = wi9Var;
        this.c = ai0Var;
        this.f = j2;
        this.a = s41Var;
        this.d = n83Var;
    }

    public final rc3 a(long j, wi9 wi9Var) {
        long D;
        n83 b = this.b.b();
        n83 b2 = wi9Var.b();
        if (b == null || b2 == null || !b.N() || b.V(j) == 0 || b2.V(j) == 0) {
            return new rc3(j, wi9Var, this.c, this.a, this.f, b2);
        }
        long V = b.V(j);
        long S = b.S();
        long e = b.e(S);
        long j2 = V + S;
        long j3 = j2 - 1;
        long k = b.k(j3, j) + b.e(j3);
        long S2 = b2.S();
        long e2 = b2.e(S2);
        long j4 = this.f;
        if (k == e2) {
            D = (j2 - S2) + j4;
        } else {
            if (k < e2) {
                throw new ni0();
            }
            D = e2 < e ? j4 - (b2.D(e, j) - S) : (b.D(e2, j) - S2) + j4;
        }
        return new rc3(j, wi9Var, this.c, this.a, D, b2);
    }

    public final long b(long j) {
        n83 n83Var = this.d;
        n83Var.getClass();
        long j2 = this.e;
        long p = n83Var.p(j2, j) + this.f;
        n83Var.getClass();
        return (n83Var.W(j2, j) + p) - 1;
    }

    public final long c() {
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.V(this.e);
    }

    public final long d(long j) {
        long e = e(j);
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.k(j - this.f, this.e) + e;
    }

    public final long e(long j) {
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.e(j - this.f);
    }

    public final boolean f(long j, long j2) {
        n83 n83Var = this.d;
        n83Var.getClass();
        return n83Var.N() || j2 == -9223372036854775807L || d(j) <= j2;
    }
}
