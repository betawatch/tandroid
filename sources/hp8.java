// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hp8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public hp8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(hp8 hp8Var) {
        return (float) Math.sqrt(Math.pow(this.c - hp8Var.c, 2.0d) + Math.pow(this.b - hp8Var.b, 2.0d) + Math.pow(this.a - hp8Var.a, 2.0d));
    }

    public final hp8 b(hp8 hp8Var) {
        return new hp8((this.a + hp8Var.a) * 0.5d, (this.b + hp8Var.b) * 0.5d, (this.c + hp8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hp8)) {
            return false;
        }
        hp8 hp8Var = (hp8) obj;
        return this.a == hp8Var.a && this.b == hp8Var.b && this.c == hp8Var.c;
    }

    public hp8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
