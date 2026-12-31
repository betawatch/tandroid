// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ot9 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public final float[] h = new float[4];
    public float i;

    public final void a(float f, float f2, float[] fArr) {
        float f3 = this.a;
        float f4 = f3 * f;
        float f5 = this.b;
        float f6 = f5 * f2;
        float f7 = this.c;
        float f8 = f * f7;
        float f9 = this.d;
        float f10 = f2 * f9;
        if (f3 > 0.0f) {
            f4 += 2.0f;
        }
        if (f5 > 0.0f) {
            f6 += 2.0f;
        }
        if (f7 < 1.0f) {
            f8 -= 2.0f;
        }
        if (f9 < 1.0f) {
            f10 -= 2.0f;
        }
        float z = loa.z(f10, f6, f8 - f4, 0.001f);
        fArr[0] = ((f4 + f8) - z) / 2.0f;
        fArr[1] = ((f6 + f10) - z) / 2.0f;
        fArr[2] = z;
    }

    public final boolean b(ot9 ot9Var) {
        if (this.a == ot9Var.a && this.b == ot9Var.b && this.c == ot9Var.c && this.d == ot9Var.d && this.e == ot9Var.e && this.f == ot9Var.f && this.g == ot9Var.g && this.i == ot9Var.i) {
            int i = 0;
            while (true) {
                float[] fArr = this.h;
                if (i >= fArr.length) {
                    return true;
                }
                if (fArr[i] != ot9Var.h[i]) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    public final void c(ot9 ot9Var) {
        this.a = ot9Var.a;
        this.b = ot9Var.b;
        this.c = ot9Var.c;
        this.d = ot9Var.d;
        this.e = ot9Var.e;
        this.f = ot9Var.f;
        this.g = ot9Var.g;
        float[] fArr = ot9Var.h;
        float[] fArr2 = this.h;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        this.i = ot9Var.i;
    }

    public final void d(float f, float[] fArr) {
        int i = 0;
        while (i < 4) {
            this.h[i] = (fArr[i] * f) + (i == 0 ? 1.0f - f : 0.0f);
            i++;
        }
    }
}
