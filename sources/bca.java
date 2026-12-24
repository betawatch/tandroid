// default package

import android.content.Context;
import android.graphics.Matrix;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bca implements rz6 {
    public final float a;
    public final Matrix b;
    public Matrix c;

    public bca(float f) {
        this.a = f;
        Matrix matrix = new Matrix();
        this.b = matrix;
        matrix.postScale(1.0f, 1.0f);
        matrix.postRotate(f);
    }

    @Override // rz6
    public final Matrix a() {
        Matrix matrix = this.c;
        alf.l(matrix, "configure must be called first");
        return matrix;
    }

    @Override // rz6
    public final /* synthetic */ float[] b(long j) {
        return rl4.a(this, j);
    }

    @Override // rz6
    public final int c() {
        return 9729;
    }

    @Override // m95
    public final boolean d(int i, int i2) {
        d6b e = e(i, i2);
        Matrix matrix = this.c;
        matrix.getClass();
        return matrix.isIdentity() && i == e.a && i2 == e.b;
    }

    @Override // rz6
    public final d6b e(int i, int i2) {
        alf.e("inputWidth must be positive", i > 0);
        alf.e("inputHeight must be positive", i2 > 0);
        Matrix matrix = this.b;
        this.c = new Matrix(matrix);
        if (matrix.isIdentity()) {
            return new d6b(i, i2);
        }
        float f = i;
        float f2 = i2;
        float f3 = f / f2;
        this.c.preScale(f3, 1.0f);
        this.c.postScale(1.0f / f3, 1.0f);
        float[][] fArr = {new float[]{-1.0f, -1.0f, 0.0f, 1.0f}, new float[]{-1.0f, 1.0f, 0.0f, 1.0f}, new float[]{1.0f, -1.0f, 0.0f, 1.0f}, new float[]{1.0f, 1.0f, 0.0f, 1.0f}};
        float f4 = Float.MIN_VALUE;
        int i3 = 0;
        float f5 = Float.MAX_VALUE;
        float f6 = Float.MAX_VALUE;
        float f7 = Float.MIN_VALUE;
        while (true) {
            Matrix matrix2 = this.c;
            if (i3 >= 4) {
                float f8 = (f4 - f5) / 2.0f;
                float f9 = (f7 - f6) / 2.0f;
                matrix2.postScale(1.0f / f8, 1.0f / f9);
                return new d6b(Math.round(f * f8), Math.round(f2 * f9));
            }
            float[] fArr2 = fArr[i3];
            matrix2.mapPoints(fArr2);
            f5 = Math.min(f5, fArr2[0]);
            f4 = Math.max(f4, fArr2[0]);
            f6 = Math.min(f6, fArr2[1]);
            f7 = Math.max(f7, fArr2[1]);
            i3++;
        }
    }

    @Override // m95
    public final /* synthetic */ t95 f(Context context, boolean z) {
        return rl4.c(this, context, z);
    }

    @Override // w14
    public final long g(long j) {
        return j;
    }
}
