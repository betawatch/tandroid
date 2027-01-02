// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class um0 extends m3h {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public WeakReference d;
    public BitmapShader e;
    public final /* synthetic */ zm0 f;

    public um0(zm0 zm0Var) {
        this.f = zm0Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new WeakReference(null);
        paint.setFilterBitmap(true);
    }

    @Override // m3h
    public final void b(Canvas canvas, f25 f25Var) {
        j25 j25Var = (j25) zm0.w(f25Var);
        zm0 zm0Var = this.f;
        ym0 ym0Var = zm0Var.V;
        int i = zm0Var.c;
        Bitmap bitmap = j25Var.f;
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
        if (Color.alpha(zm0Var.x) > 0) {
            zm0Var.h0.c(canvas, 0);
        }
        if (this.e != null && bitmap != null && !bitmap.isRecycled() && i > 0) {
            Matrix a = j25Var.a();
            Matrix matrix = this.c;
            matrix.set(a);
            matrix.postTranslate(-zm0Var.d, -zm0Var.e);
            this.e.setLocalMatrix(matrix);
            paint.setAlpha(i);
            ym0Var.c(canvas, paint);
        }
        int q1 = eve.q1(i / 255.0f, zm0Var.y);
        if (Color.alpha(q1) > 0) {
            Paint paint2 = this.b;
            paint2.setColor(q1);
            ym0Var.c(canvas, paint2);
        }
    }
}
