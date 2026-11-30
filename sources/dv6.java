// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dv6 {
    public final z07 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public dv6(z07 z07Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        yye.f(!z4 || z2);
        yye.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        yye.f(z5);
        this.a = z07Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final dv6 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new dv6(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final dv6 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new dv6(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dv6.class != obj.getClass()) {
            return false;
        }
        dv6 dv6Var = (dv6) obj;
        return this.b == dv6Var.b && this.d == dv6Var.d && this.e == dv6Var.e && this.f == dv6Var.f && this.g == dv6Var.g && this.h == dv6Var.h && this.i == dv6Var.i && this.a.equals(dv6Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
