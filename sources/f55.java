// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class f55 {
    public g55 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(g55 g55Var, Bitmap bitmap, float f, float f2) {
        long e = g55Var.e();
        g55 g55Var2 = this.b;
        Matrix matrix = this.a;
        if (g55Var2 == g55Var && this.c == e && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = g55Var;
        this.c = e;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        g55Var.m(this.d, height, f, f2, matrix);
        return matrix;
    }
}
