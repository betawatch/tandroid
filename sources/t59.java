// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class t59 {
    public final double a;
    public int b;
    public int i;
    public boolean j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public boolean q;
    public double r;
    public double s;
    public int t;
    public int u;
    public double v;
    public int w;
    public float[] x;
    public double y;
    public double[] c = new double[1024];
    public float[] d = new float[1024];
    public float[] e = new float[1024];
    public float[] f = new float[1024];
    public float[] g = new float[1024];
    public float[] h = new float[1024];
    public double z = Double.NEGATIVE_INFINITY;
    public final double[] A = new double[3];
    public final float[] B = new float[3];

    public t59(double d) {
        this.a = d;
    }

    public static float a(float[] fArr, double d) {
        int i;
        int floor = (int) Math.floor(d);
        if (floor < 0 || (i = floor + 1) >= fArr.length) {
            return 0.0f;
        }
        float f = (float) (d - floor);
        return (fArr[i] * f) + ((1.0f - f) * fArr[floor]);
    }

    public static double e(double d) {
        double min = Math.min(d / 0.08d, 1.0d);
        double d2 = min * min;
        return Math.exp((-Math.max(d - 0.08d, 0.0d)) / 0.28d) * (3.0d - (min * 2.0d)) * d2;
    }

    public static float g(float f, float f2, double d, double d2, double d3) {
        float exp = (float) (1.0d - Math.exp((-1.0d) / (d * d3)));
        float exp2 = (float) (1.0d - Math.exp((-1.0d) / (d2 * d3)));
        float f3 = f2 - f;
        if (f2 <= f) {
            exp = exp2;
        }
        return (f3 * exp) + f;
    }

    public final int b(double d) {
        int i = this.b;
        if (i == 0) {
            return -1;
        }
        int i2 = 0;
        if (d < this.c[0]) {
            return -1;
        }
        int i3 = i - 1;
        while (i2 < i3) {
            int i4 = ((i2 + i3) + 1) / 2;
            if (this.c[i4] <= d) {
                i2 = i4;
            } else {
                i3 = i4 - 1;
            }
        }
        return i2;
    }

    public final int c(double d) {
        return this.t + ((int) Math.floor(((d - this.s) / this.r) + 1.0E-9d));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(double d, s59 s59Var) {
        int b;
        int i;
        double[] dArr;
        float[] fArr;
        int i2;
        float f;
        float min;
        double d2 = 0.0d;
        s59Var.c = 0.0d;
        s59Var.b = 0.0d;
        s59Var.a = 0.0d;
        s59Var.f = 0;
        if (!this.q || (b = b(d)) < 0 || (i = b + 1) >= this.i) {
            return false;
        }
        double[] dArr2 = this.c;
        double d3 = dArr2[b];
        double d4 = 1.0d;
        float min2 = (float) Math.min(Math.max((d - d3) / Math.max(dArr2[i] - d3, 1.0E-6d), 0.0d), 1.0d);
        float[] fArr2 = this.g;
        float f2 = 1.0f;
        float f3 = 1.0f - min2;
        s59Var.b = (fArr2[i] * min2) + (fArr2[b] * f3);
        float[] fArr3 = this.h;
        s59Var.c = (fArr3[i] * min2) + (fArr3[b] * f3);
        int c = c(d);
        double d5 = this.c[0];
        int i3 = c - 2;
        int i4 = 0;
        while (true) {
            dArr = this.A;
            fArr = this.B;
            if (i3 > c) {
                break;
            }
            double d6 = d2;
            double d7 = d4;
            int i5 = c;
            double d8 = ((i3 - this.t) * this.r) + this.s;
            if (d8 < d5) {
                f = f2;
            } else {
                dArr[i4] = d8;
                boolean z = ((i3 % 4) + 4) % 4 == this.u;
                float[] fArr4 = this.x;
                if (fArr4 != null) {
                    double d9 = (d8 - this.y) * this.a;
                    if (d9 >= d6 && d9 < fArr4.length - 1) {
                        f = 1.0f;
                        min = Math.min(Math.max(a(fArr4, d9), Math.max(a(this.x, d9 - d7), a(this.x, d9 + d7))), 1.0f);
                        fArr[i4] = m0c.z(min, 0.45f, 0.55f, !z ? f : 0.7f);
                        i4++;
                    }
                }
                f = f2;
                min = 0.5f;
                fArr[i4] = m0c.z(min, 0.45f, 0.55f, !z ? f : 0.7f);
                i4++;
            }
            i3++;
            f2 = f;
            d2 = d6;
            d4 = d7;
            c = i5;
        }
        double d10 = d4;
        if (i4 == 0) {
            return true;
        }
        int i6 = i4 - 1;
        double d11 = (s59Var.c * 0.65d) + 0.35d;
        double d12 = d - dArr[i6];
        double d13 = fArr[i6] * d11;
        s59Var.f = 0;
        int i7 = 0;
        while (i7 < 3 && (i2 = i6 - i7) >= 0) {
            s59Var.d[i7] = d - dArr[i2];
            s59Var.e[i7] = fArr[i2] * d11;
            s59Var.f++;
            i7++;
            i6 = i6;
            d12 = d12;
        }
        int i8 = i6;
        double d14 = d12;
        double e = e(d14) * d13;
        if (i8 > 0) {
            e += e(d14 + this.r) * fArr[i4 - 2] * d11;
        }
        s59Var.a = Math.min(e, d10);
        return true;
    }

    public final void f() {
        if (!this.j) {
            return;
        }
        while (true) {
            int i = this.i;
            if (i >= this.b) {
                return;
            }
            float f = this.o;
            float f2 = this.d[i];
            float f3 = this.k;
            this.o = g(f, Math.min(Math.max((f2 - f3) / Math.max(this.l - f3, 0.001f), 0.0f), 1.0f), 0.02d, 0.18d, this.a);
            float f4 = this.p;
            float f5 = this.e[i];
            float f6 = this.m;
            float g = g(f4, Math.min(Math.max((f5 - f6) / Math.max(this.n - f6, 0.001f), 0.0f), 1.0f), 0.05d, 0.4d, this.a);
            this.p = g;
            this.g[i] = this.o;
            this.h[i] = g;
            this.i++;
        }
    }
}
