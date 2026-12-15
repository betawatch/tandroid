// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class f07 {
    public final a67 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public f07(a67 a67Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        m7f.f(!z4 || z2);
        m7f.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        m7f.f(z5);
        this.a = a67Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final f07 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new f07(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final f07 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new f07(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f07.class != obj.getClass()) {
            return false;
        }
        f07 f07Var = (f07) obj;
        return this.b == f07Var.b && this.d == f07Var.d && this.e == f07Var.e && this.f == f07Var.f && this.g == f07Var.g && this.h == f07Var.h && this.i == f07Var.i && this.a.equals(f07Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
