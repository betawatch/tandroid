// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q67 {
    public final jc7 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public q67(jc7 jc7Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        v2h.f(!z4 || z2);
        v2h.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        v2h.f(z5);
        this.a = jc7Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final q67 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new q67(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final q67 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new q67(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q67.class != obj.getClass()) {
            return false;
        }
        q67 q67Var = (q67) obj;
        return this.b == q67Var.b && this.d == q67Var.d && this.e == q67Var.e && this.f == q67Var.f && this.g == q67Var.g && this.h == q67Var.h && this.i == q67Var.i && this.a.equals(q67Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
