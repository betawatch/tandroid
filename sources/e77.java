// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class e77 {
    public final xc7 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public e77(xc7 xc7Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        i4h.f(!z4 || z2);
        i4h.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        i4h.f(z5);
        this.a = xc7Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final e77 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new e77(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final e77 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new e77(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e77.class != obj.getClass()) {
            return false;
        }
        e77 e77Var = (e77) obj;
        return this.b == e77Var.b && this.d == e77Var.d && this.e == e77Var.e && this.f == e77Var.f && this.g == e77Var.g && this.h == e77Var.h && this.i == e77Var.i && this.a.equals(e77Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
