// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract class hc implements s6d {
    public final Paint a;
    public final RuntimeShader b;
    public final yla c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hc(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new yla(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, g6d g6dVar) {
        int i = g6dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nc.a);
            paint.setAlpha(sv7.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(g6dVar.a);
        }
        canvas.drawRect(g6dVar.b, paint);
    }

    public final boolean b(g6d g6dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(g6dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(g6dVar.c);
        return true;
    }

    public final void c(String str, yla ylaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (ylaVar.c(bitmap) || z) {
            ylaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, ylaVar.d);
        }
    }

    public final void d(g6d g6dVar) {
        Bitmap bitmap = g6dVar.k;
        Matrix matrix = g6dVar.d;
        yla ylaVar = this.c;
        boolean c = ylaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            ylaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            yla.d(matrix, fArr);
            boolean z = false;
            if (yla.a(fArr[0]) && yla.a(fArr[1])) {
                z = true;
            }
            if (ylaVar.c != z) {
                ylaVar.c = z;
                BitmapShader bitmapShader = ylaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", ylaVar.d);
        }
    }
}
