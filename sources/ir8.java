// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ir8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public ir8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(ir8 ir8Var) {
        return (float) Math.sqrt(Math.pow(this.c - ir8Var.c, 2.0d) + Math.pow(this.b - ir8Var.b, 2.0d) + Math.pow(this.a - ir8Var.a, 2.0d));
    }

    public final ir8 b(ir8 ir8Var) {
        return new ir8((this.a + ir8Var.a) * 0.5d, (this.b + ir8Var.b) * 0.5d, (this.c + ir8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ir8)) {
            return false;
        }
        ir8 ir8Var = (ir8) obj;
        return this.a == ir8Var.a && this.b == ir8Var.b && this.c == ir8Var.c;
    }

    public ir8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
