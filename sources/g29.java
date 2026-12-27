// default package

import android.content.Context;
import android.graphics.Matrix;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g29 implements vy6 {
    public final int a;
    public final int b;
    public float c = -1.0f;
    public float d = -1.0f;
    public float e = -1.0f;
    public Matrix f = new Matrix();

    public g29(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static g29 h(int i, int i2) {
        v2h.c(i, "width %s must be positive", i > 0);
        v2h.c(i2, "height %s must be positive", i2 > 0);
        return new g29(i, i2);
    }

    @Override // vy6
    public final Matrix a() {
        return this.f;
    }

    @Override // vy6
    public final /* synthetic */ float[] b(long j) {
        return jl4.a(this, j);
    }

    @Override // vy6
    public final int c() {
        return 9729;
    }

    @Override // f95
    public final boolean d(int i, int i2) {
        e(i, i2);
        return this.f.isIdentity() && i == Math.round(this.d) && i2 == Math.round(this.e);
    }

    @Override // vy6
    public final x4b e(int i, int i2) {
        v2h.e("inputWidth must be positive", i > 0);
        v2h.e("inputHeight must be positive", i2 > 0);
        Matrix matrix = new Matrix();
        this.f = matrix;
        float f = i;
        this.d = f;
        float f2 = i2;
        this.e = f2;
        int i3 = this.a;
        int i4 = this.b;
        if (i3 != -1 && i4 != -1) {
            this.c = i3 / i4;
        }
        float f3 = this.c;
        if (f3 != -1.0f) {
            float f4 = f / f2;
            if (f3 > f4) {
                matrix.setScale(f4 / f3, 1.0f);
                float f5 = this.e;
                float f6 = this.c * f5;
                this.d = f6;
                f2 = f5;
                f = f6;
            } else {
                matrix.setScale(1.0f, f3 / f4);
                f = this.d;
                f2 = f / this.c;
                this.e = f2;
            }
        }
        if (i4 != -1) {
            if (i3 != -1) {
                this.d = i3;
                this.e = i4;
            } else {
                float f7 = i4;
                this.d = (f * f7) / f2;
                this.d = Math.round(r8 / 1.0d);
                this.e = f7;
            }
        }
        return new x4b(Math.round(this.d), Math.round(this.e));
    }

    @Override // f95
    public final /* synthetic */ m95 f(Context context, boolean z) {
        return jl4.c(this, context, z);
    }

    @Override // q14
    public final long g(long j) {
        return j;
    }
}
