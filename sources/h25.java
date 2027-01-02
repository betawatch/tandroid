// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class h25 {
    public i25 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(i25 i25Var, Bitmap bitmap, float f, float f2) {
        long o = i25Var.o();
        i25 i25Var2 = this.b;
        Matrix matrix = this.a;
        if (i25Var2 == i25Var && this.c == o && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = i25Var;
        this.c = o;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        i25Var.E(this.d, height, f, f2, matrix);
        return matrix;
    }
}
