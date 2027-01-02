// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class lj8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public lj8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(lj8 lj8Var) {
        return (float) Math.sqrt(Math.pow(this.c - lj8Var.c, 2.0d) + Math.pow(this.b - lj8Var.b, 2.0d) + Math.pow(this.a - lj8Var.a, 2.0d));
    }

    public final lj8 b(lj8 lj8Var) {
        return new lj8((this.a + lj8Var.a) * 0.5d, (this.b + lj8Var.b) * 0.5d, (this.c + lj8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lj8)) {
            return false;
        }
        lj8 lj8Var = (lj8) obj;
        return this.a == lj8Var.a && this.b == lj8Var.b && this.c == lj8Var.c;
    }

    public lj8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
