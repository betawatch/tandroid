// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class cb5 {
    public db5 b;
    public long c;
    public final Matrix a = new Matrix();
    public int d = -1;
    public int e = -1;
    public float f = -1.0f;
    public float g = -1.0f;

    public final Matrix a(db5 db5Var, Bitmap bitmap, float f, float f2) {
        long o = db5Var.o();
        db5 db5Var2 = this.b;
        Matrix matrix = this.a;
        if (db5Var2 == db5Var && this.c == o && this.d == bitmap.getWidth() && this.e == bitmap.getHeight() && this.f == f && this.g == f2) {
            return matrix;
        }
        this.b = db5Var;
        this.c = o;
        this.d = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.e = height;
        this.f = f;
        this.g = f2;
        db5Var.z(this.d, height, f, f2, matrix);
        return matrix;
    }
}
