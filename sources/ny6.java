// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ny6 {
    public final j47 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public ny6(j47 j47Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        u4f.f(!z4 || z2);
        u4f.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        u4f.f(z5);
        this.a = j47Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final ny6 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new ny6(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final ny6 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new ny6(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ny6.class != obj.getClass()) {
            return false;
        }
        ny6 ny6Var = (ny6) obj;
        return this.b == ny6Var.b && this.d == ny6Var.d && this.e == ny6Var.e && this.f == ny6Var.f && this.g == ny6Var.g && this.h == ny6Var.h && this.i == ny6Var.i && this.a.equals(ny6Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
