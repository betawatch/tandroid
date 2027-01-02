// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j25 implements n25 {
    public static final zi4 s = new zi4((byte) 26);
    public final Paint a;
    public final h25 b;
    public final mg2 c;
    public i25 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public j25() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new h25();
        this.c = new mg2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        h25 h25Var = this.b;
        Matrix matrix = h25Var.a;
        if (bitmap != null) {
            return h25Var.a(this.d, bitmap, this.h, this.n);
        }
        matrix.reset();
        return matrix;
    }

    public final void b(Bitmap bitmap) {
        if (this.f != bitmap) {
            this.f = bitmap;
            Paint paint = this.a;
            paint.setShader(null);
            this.e = null;
            if (bitmap != null) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
                this.e = bitmapShader;
                paint.setShader(bitmapShader);
            }
        }
    }

    public final void c(Matrix matrix) {
        mg2 mg2Var = this.c;
        ((Matrix) mg2Var.c).set(matrix);
        mg2Var.b++;
        this.d = mg2Var;
    }

    @Override // n25
    public final void d(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        g25 g25Var = ((paint.getShader() instanceof g25) && ((g25) paint.getShader()).a == this.f) ? (g25) paint.getShader() : new g25(this.f);
        Matrix matrix = g25Var.c;
        matrix.set(g25Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        g25Var.setLocalMatrix(matrix);
        paint.setShader(g25Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(vd4.e(f5, jq7.d4));
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled() || (bitmapShader = this.e) == null) {
            return;
        }
        bitmapShader.setLocalMatrix(a());
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
