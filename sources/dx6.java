// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class dx6 {
    public final y27 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public dx6(y27 y27Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        y1f.f(!z4 || z2);
        y1f.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        y1f.f(z5);
        this.a = y27Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final dx6 a(long j) {
        if (j == this.d) {
            return this;
        }
        return new dx6(this.a, this.b, this.c, j, this.e, this.f, this.g, this.h, this.i);
    }

    public final dx6 b(long j, long j2) {
        if (j == this.b && j2 == this.c) {
            return this;
        }
        return new dx6(this.a, j, j2, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dx6.class != obj.getClass()) {
            return false;
        }
        dx6 dx6Var = (dx6) obj;
        return this.b == dx6Var.b && this.d == dx6Var.d && this.e == dx6Var.e && this.f == dx6Var.f && this.g == dx6Var.g && this.h == dx6Var.h && this.i == dx6Var.i && this.a.equals(dx6Var.a);
    }

    public final int hashCode() {
        return ((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
