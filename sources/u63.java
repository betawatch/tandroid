// default package

import android.graphics.Matrix;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u63 {
    public float a;
    public float b;
    public float f;
    public float h;
    public boolean j;
    public final /* synthetic */ w63 l;
    public float c = 0.0f;
    public float d = 0.0f;
    public float e = 1.0f;
    public final float g = 0.0f;
    public float i = 0.0f;
    public final Matrix k = new Matrix();

    public u63(w63 w63Var, int i, int i2) {
        this.l = w63Var;
        this.a = i;
        this.b = i2;
    }

    public final float a() {
        return (this.h + this.g) % 180.0f != 0.0f ? this.a : this.b;
    }

    public final float b() {
        return (this.h + this.g) % 180.0f != 0.0f ? this.b : this.a;
    }

    public final boolean c() {
        return Math.abs(this.c) > 1.0E-5f || Math.abs(this.d) > 1.0E-5f || Math.abs(this.e - this.f) > 1.0E-5f || Math.abs(this.i) > 1.0E-5f || Math.abs(this.h) > 1.0E-5f;
    }

    public final void d(float f) {
        Matrix matrix = this.k;
        matrix.reset();
        this.c = 0.0f;
        this.d = 0.0f;
        this.i = 0.0f;
        this.h = f;
        h();
        float f2 = this.f;
        this.e = f2;
        matrix.postScale(f2, f2);
    }

    public final void e(float f) {
        this.i += f;
        this.k.postRotate(f, 0.0f, 0.0f);
    }

    public final void f(float f, float f2, float f3) {
        this.e *= f;
        this.k.postScale(f, f, f2, f3);
    }

    public final void g(float f, float f2) {
        this.c += f;
        this.d += f2;
        this.k.postTranslate(f, f2);
    }

    public final void h() {
        float f = this.h;
        float f2 = this.g;
        float f3 = (f + f2) % 180.0f != 0.0f ? this.b : this.a;
        float f4 = (f + f2) % 180.0f != 0.0f ? this.a : this.b;
        w63 w63Var = this.l;
        if (w63Var.y) {
            this.f = w63Var.a.getCropWidth() / f3;
        } else {
            this.f = Math.max(w63Var.a.getCropWidth() / f3, w63Var.a.getCropHeight() / f4);
        }
    }
}
