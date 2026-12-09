// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lm0 extends s2e {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final /* synthetic */ qm0 f;

    public lm0(qm0 qm0Var) {
        this.f = qm0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override // s2e
    public final void b(Canvas canvas, q45 q45Var) {
        r45 r45Var = (r45) qm0.w(q45Var);
        qm0 qm0Var = this.f;
        pm0 pm0Var = qm0Var.T;
        int i = qm0Var.c;
        Bitmap bitmap = r45Var.d;
        Object obj = this.d.get();
        Paint paint = this.a;
        if (bitmap != obj) {
            this.d = new WeakReference(bitmap);
            if (bitmap == null || bitmap.isRecycled()) {
                this.e = null;
                paint.setShader(null);
            } else {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            }
        }
        if (Color.alpha(qm0Var.x) > 0) {
            qm0Var.g0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix matrix = r45Var.b;
            Matrix matrix2 = this.c;
            matrix2.set(matrix);
            matrix2.postTranslate(-qm0Var.d, -qm0Var.e);
            this.e.setLocalMatrix(matrix2);
            paint.setAlpha(i);
            pm0Var.c(canvas, paint);
        }
        int r1 = nwb.r1(i / 255.0f, qm0Var.y);
        if (Color.alpha(r1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(r1);
            pm0Var.c(canvas, paint2);
        }
    }
}
