// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public abstract class hc implements g6d {
    public final Paint a;
    public final RuntimeShader b;
    public final ula c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new ula(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, u5d u5dVar) {
        int i = u5dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(ov7.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(u5dVar.a);
        }
        canvas.drawRect(u5dVar.b, paint);
    }

    public final boolean b(u5d u5dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(u5dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(u5dVar.c);
        return true;
    }

    public final void c(String str, ula ulaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (ulaVar.c(bitmap) || z) {
            ulaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, ulaVar.d);
        }
    }

    public final void d(u5d u5dVar) {
        Bitmap bitmap = u5dVar.k;
        Matrix matrix = u5dVar.d;
        ula ulaVar = this.c;
        boolean c = ulaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            ulaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            ula.d(matrix, fArr);
            boolean z = false;
            if (ula.a(fArr[0]) && ula.a(fArr[1])) {
                z = true;
            }
            if (ulaVar.c != z) {
                ulaVar.c = z;
                BitmapShader bitmapShader = ulaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", ulaVar.d);
        }
    }
}
