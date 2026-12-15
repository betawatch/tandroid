// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class i55 {
    public j55 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(j55 j55Var, Bitmap bitmap, float f, float f2) {
        long e = j55Var.e();
        j55 j55Var2 = this.b;
        Matrix matrix = this.a;
        if (j55Var2 == j55Var && this.c == e && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = j55Var;
        this.c = e;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        j55Var.m(this.d, height, f, f2, matrix);
        return matrix;
    }
}
