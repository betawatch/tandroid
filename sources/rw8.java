// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rw8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public rw8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(rw8 rw8Var) {
        return (float) Math.sqrt(Math.pow(this.c - rw8Var.c, 2.0d) + Math.pow(this.b - rw8Var.b, 2.0d) + Math.pow(this.a - rw8Var.a, 2.0d));
    }

    public final rw8 b(rw8 rw8Var) {
        return new rw8((this.a + rw8Var.a) * 0.5d, (this.b + rw8Var.b) * 0.5d, (this.c + rw8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rw8)) {
            return false;
        }
        rw8 rw8Var = (rw8) obj;
        return this.a == rw8Var.a && this.b == rw8Var.b && this.c == rw8Var.c;
    }

    public rw8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
