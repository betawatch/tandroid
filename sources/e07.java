// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class e07 {
    public final z57 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public e07(z57 z57Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        k7f.f(!z4 || z2);
        k7f.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        k7f.f(z5);
        this.a = z57Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final e07 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new e07(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final e07 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new e07(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e07.class != obj.getClass()) {
            return false;
        }
        e07 e07Var = (e07) obj;
        return this.b == e07Var.b && this.d == e07Var.d && this.e == e07Var.e && this.f == e07Var.f && this.g == e07Var.g && this.h == e07Var.h && this.i == e07Var.i && this.a.equals(e07Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
