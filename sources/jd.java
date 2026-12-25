// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class jd implements iid {
    public final Paint a;
    public final RuntimeShader b;
    public final oua c;
    public final float[] d;
    public final Matrix e;
    public final Matrix f;
    public boolean h;

    public jd(String str) {
        Paint paint = new Paint();
        this.a = paint;
        this.c = new oua(Shader.TileMode.REPEAT);
        this.d = new float[4];
        this.e = new Matrix();
        this.f = new Matrix();
        RuntimeShader b = id.b(str);
        this.b = b;
        paint.setShader(b);
    }

    public final void a(Canvas canvas, vhd vhdVar) {
        int i = vhdVar.a;
        Paint paint = this.a;
        if (i >= 255) {
            paint.setXfermode(pd.a);
            paint.setAlpha(v28.d4);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(vhdVar.a);
        }
        canvas.drawRect(vhdVar.b, paint);
    }

    public final boolean b(vhd vhdVar) {
        boolean z = this.h;
        Matrix matrix = this.f;
        if (z && matrix.equals(vhdVar.c)) {
            return false;
        }
        this.h = true;
        matrix.set(vhdVar.c);
        return true;
    }

    public final void c(String str, oua ouaVar, Bitmap bitmap, Matrix matrix, boolean z) {
        if (ouaVar.c(bitmap) || z) {
            ouaVar.d.setLocalMatrix(matrix);
            this.b.setInputBuffer(str, ouaVar.d);
        }
    }

    public final void d(vhd vhdVar) {
        Bitmap bitmap = vhdVar.k;
        Matrix matrix = vhdVar.d;
        oua ouaVar = this.c;
        boolean c = ouaVar.c(bitmap);
        Matrix matrix2 = this.e;
        if (c || !matrix2.equals(matrix)) {
            matrix2.set(matrix);
            ouaVar.d.setLocalMatrix(matrix);
            float[] fArr = this.d;
            oua.d(matrix, fArr);
            boolean z = false;
            if (oua.a(fArr[0]) && oua.a(fArr[1])) {
                z = true;
            }
            if (ouaVar.c != z) {
                ouaVar.c = z;
                BitmapShader bitmapShader = ouaVar.d;
                if (bitmapShader != null && Build.VERSION.SDK_INT >= 33) {
                    bitmapShader.setFilterMode(z ? 1 : 2);
                }
            }
            this.b.setInputBuffer("shaderPattern", ouaVar.d);
        }
    }
}
