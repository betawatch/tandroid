// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class hc implements bad {
    public final Paint a;
    public final RuntimeShader b;
    public final yna c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new yna(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, p9d p9dVar) {
        int i = p9dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(xw7.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(p9dVar.a);
        }
        canvas.drawRect(p9dVar.b, paint);
    }

    public final boolean b(p9d p9dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(p9dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(p9dVar.c);
        return true;
    }

    public final void c(String str, yna ynaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (ynaVar.c(bitmap) || z) {
            ynaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, ynaVar.d);
        }
    }

    public final void d(p9d p9dVar) {
        Bitmap bitmap = p9dVar.k;
        Matrix matrix = p9dVar.d;
        yna ynaVar = this.c;
        boolean c = ynaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            ynaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            yna.d(matrix, fArr);
            boolean z = false;
            if (yna.a(fArr[0]) && yna.a(fArr[1])) {
                z = true;
            }
            if (ynaVar.c != z) {
                ynaVar.c = z;
                BitmapShader bitmapShader = ynaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", ynaVar.d);
        }
    }
}
