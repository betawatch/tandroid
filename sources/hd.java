// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class hd implements v4g {
    public final Paint a;
    public final RuntimeShader b;
    public final sba c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public hd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new sba(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = gd.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, i4g i4gVar) {
        int i = i4gVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(nd.a);
            paint.setAlpha(jq7.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(i4gVar.a);
        }
        canvas.drawRect(i4gVar.b, paint);
    }

    public final boolean b(i4g i4gVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(i4gVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(i4gVar.c);
        return true;
    }

    public final void c(String str, sba sbaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (sbaVar.c(bitmap) || z) {
            sbaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, sbaVar.d);
        }
    }

    public final void d(i4g i4gVar) {
        Bitmap bitmap = i4gVar.k;
        Matrix matrix = i4gVar.d;
        sba sbaVar = this.c;
        boolean c = sbaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            sbaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            sba.d(matrix, fArr);
            boolean z = false;
            if (sba.a(fArr[0]) && sba.a(fArr[1])) {
                z = true;
            }
            if (sbaVar.c != z) {
                sbaVar.c = z;
                BitmapShader bitmapShader = sbaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", sbaVar.d);
        }
    }
}
