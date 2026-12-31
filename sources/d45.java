// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class d45 {
    public e45 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(e45 e45Var, Bitmap bitmap, float f, float f2) {
        long z = e45Var.z();
        e45 e45Var2 = this.b;
        Matrix matrix = this.a;
        if (e45Var2 == e45Var && this.c == z && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = e45Var;
        this.c = z;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        e45Var.L(this.d, height, f, f2, matrix);
        return matrix;
    }
}
