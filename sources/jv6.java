// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jv6 {
    public final c17 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public jv6(c17 c17Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        d7i.f(!z4 || z2);
        d7i.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        d7i.f(z5);
        this.a = c17Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final jv6 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new jv6(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final jv6 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new jv6(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jv6.class != obj.getClass()) {
            return false;
        }
        jv6 jv6Var = (jv6) obj;
        return this.b == jv6Var.b && this.d == jv6Var.d && this.e == jv6Var.e && this.f == jv6Var.f && this.g == jv6Var.g && this.h == jv6Var.h && this.i == jv6Var.i && this.a.equals(jv6Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
