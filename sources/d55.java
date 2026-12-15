// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class d55 {
    public e55 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(e55 e55Var, Bitmap bitmap, float f, float f2) {
        long e = e55Var.e();
        e55 e55Var2 = this.b;
        Matrix matrix = this.a;
        if (e55Var2 == e55Var && this.c == e && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = e55Var;
        this.c = e;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        e55Var.m(this.d, height, f, f2, matrix);
        return matrix;
    }
}
