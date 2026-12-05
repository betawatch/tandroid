// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class ec implements v3d {
    public final Paint a;
    public final RuntimeShader b;
    public final kja c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public ec(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new kja(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = dc.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, j3d j3dVar) {
        int i = j3dVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(kc.a);
            paint.setAlpha(rt7.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(j3dVar.a);
        }
        canvas.drawRect(j3dVar.b, paint);
    }

    public final boolean b(j3d j3dVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(j3dVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(j3dVar.c);
        return true;
    }

    public final void c(String str, kja kjaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (kjaVar.c(bitmap) || z) {
            kjaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, kjaVar.d);
        }
    }

    public final void d(j3d j3dVar) {
        Bitmap bitmap = j3dVar.k;
        Matrix matrix = j3dVar.d;
        kja kjaVar = this.c;
        boolean c = kjaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            kjaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            kja.d(matrix, fArr);
            boolean z = false;
            if (kja.a(fArr[0]) && kja.a(fArr[1])) {
                z = true;
            }
            if (kjaVar.c != z) {
                kjaVar.c = z;
                BitmapShader bitmapShader = kjaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", kjaVar.d);
        }
    }
}
