// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class h07 {
    public final a67 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public h07(a67 a67Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        evh.f(!z4 || z2);
        evh.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        evh.f(z5);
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

    public final h07 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new h07(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final h07 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new h07(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h07.class != obj.getClass()) {
            return false;
        }
        h07 h07Var = (h07) obj;
        return this.b == h07Var.b && this.d == h07Var.d && this.e == h07Var.e && this.f == h07Var.f && this.g == h07Var.g && this.h == h07Var.h && this.i == h07Var.i && this.a.equals(h07Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
