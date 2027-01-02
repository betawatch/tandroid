// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fp9 {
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
        float y = dja.y(f10, f6, f8 - f4, 0.001f);
        fArr[0] = ((f4 + f8) - y) / 2.0f;
        fArr[1] = ((f6 + f10) - y) / 2.0f;
        fArr[2] = y;
    }

    public final boolean b(fp9 fp9Var) {
        if (this.a == fp9Var.a && this.b == fp9Var.b && this.c == fp9Var.c && this.d == fp9Var.d && this.e == fp9Var.e && this.f == fp9Var.f && this.g == fp9Var.g && this.i == fp9Var.i) {
            int i = 0;
            while (true) {
                float[] fArr = this.h;
                if (i >= fArr.length) {
                    return true;
                }
                if (fArr[i] != fp9Var.h[i]) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    public final void c(fp9 fp9Var) {
        this.a = fp9Var.a;
        this.b = fp9Var.b;
        this.c = fp9Var.c;
        this.d = fp9Var.d;
        this.e = fp9Var.e;
        this.f = fp9Var.f;
        this.g = fp9Var.g;
        float[] fArr = fp9Var.h;
        float[] fArr2 = this.h;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        this.i = fp9Var.i;
    }

    public final void d(float f, float[] fArr) {
        int i = 0;
        while (i < 4) {
            this.h[i] = (fArr[i] * f) + (i == 0 ? 1.0f - f : 0.0f);
            i++;
        }
    }
}
