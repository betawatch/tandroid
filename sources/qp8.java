// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qp8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public qp8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(qp8 qp8Var) {
        return (float) Math.sqrt(Math.pow(this.c - qp8Var.c, 2.0d) + Math.pow(this.b - qp8Var.b, 2.0d) + Math.pow(this.a - qp8Var.a, 2.0d));
    }

    public final qp8 b(qp8 qp8Var) {
        return new qp8((this.a + qp8Var.a) * 0.5d, (this.b + qp8Var.b) * 0.5d, (this.c + qp8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qp8)) {
            return false;
        }
        qp8 qp8Var = (qp8) obj;
        return this.a == qp8Var.a && this.b == qp8Var.b && this.c == qp8Var.c;
    }

    public qp8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
