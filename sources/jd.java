// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract class jd implements j1f {
    public final Paint a;
    public final RuntimeShader b;
    public final gua c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public jd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new gua(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = id.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, x0f x0fVar) {
        int i = x0fVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(pd.a);
            paint.setAlpha(q28.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(x0fVar.a);
        }
        canvas.drawRect(x0fVar.b, paint);
    }

    public final boolean b(x0f x0fVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(x0fVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(x0fVar.c);
        return true;
    }

    public final void c(String str, gua guaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (guaVar.c(bitmap) || z) {
            guaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, guaVar.d);
        }
    }

    public final void d(x0f x0fVar) {
        Bitmap bitmap = x0fVar.k;
        Matrix matrix = x0fVar.d;
        gua guaVar = this.c;
        boolean c = guaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            guaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            gua.d(matrix, fArr);
            boolean z = false;
            if (gua.a(fArr[0]) && gua.a(fArr[1])) {
                z = true;
            }
            if (guaVar.c != z) {
                guaVar.c = z;
                BitmapShader bitmapShader = guaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", guaVar.d);
        }
    }
}
