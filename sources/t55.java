// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class t55 implements x55 {
    public static final nm4 s = new nm4((byte) 22);
    public final Paint a;
    public final r55 b;
    public final jj2 c;
    public s55 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public t55() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new r55();
        this.c = new jj2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        r55 r55Var = this.b;
        Matrix matrix = r55Var.a;
        if (bitmap != null) {
            return r55Var.a(this.d, bitmap, this.h, this.n);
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
        jj2 jj2Var = this.c;
        ((Matrix) jj2Var.c).set(matrix);
        jj2Var.b++;
        this.d = jj2Var;
    }

    @Override // x55
    public final void d(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        q55 q55Var = ((paint.getShader() instanceof q55) && ((q55) paint.getShader()).a == this.f) ? (q55) paint.getShader() : new q55(this.f);
        Matrix matrix = q55Var.c;
        matrix.set(q55Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        q55Var.setLocalMatrix(matrix);
        paint.setShader(q55Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(ho4.d(f5, xw7.d4));
    }

    @Override // p55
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
