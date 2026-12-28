// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dn0 extends fsg {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final /* synthetic */ in0 f;

    public dn0(in0 in0Var) {
        this.f = in0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override // fsg
    public final void b(Canvas canvas, u65 u65Var) {
        y65 y65Var = (y65) in0.w(u65Var);
        in0 in0Var = this.f;
        hn0 hn0Var = in0Var.V;
        int i = in0Var.c;
        Bitmap bitmap = y65Var.f;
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
        if (Color.alpha(in0Var.x) > 0) {
            in0Var.h0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = y65Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-in0Var.d, -in0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            hn0Var.c(canvas, paint);
        }
        int q1 = aje.q1(i / 255.0f, in0Var.y);
        if (Color.alpha(q1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(q1);
            hn0Var.c(canvas, paint2);
        }
    }
}
