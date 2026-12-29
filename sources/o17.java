// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class o17 {
    public final h77 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public o17(h77 h77Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        wyh.f(!z4 || z2);
        wyh.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        wyh.f(z5);
        this.a = h77Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final o17 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new o17(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final o17 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new o17(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o17.class != obj.getClass()) {
            return false;
        }
        o17 o17Var = (o17) obj;
        return this.b == o17Var.b && this.d == o17Var.d && this.e == o17Var.e && this.f == o17Var.f && this.g == o17Var.g && this.h == o17Var.h && this.i == o17Var.i && this.a.equals(o17Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
