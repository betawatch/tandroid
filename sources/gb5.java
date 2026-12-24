// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gb5 implements kb5 {
    public static final jr4 s = new jr4((byte) 26);
    public final Paint a;
    public final eb5 b;
    public final pl2 c;
    public fb5 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public gb5() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new eb5();
        this.c = new pl2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        eb5 eb5Var = this.b;
        Matrix matrix = eb5Var.a;
        if (bitmap != null) {
            return eb5Var.a(this.d, bitmap, this.h, this.n);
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
        pl2 pl2Var = this.c;
        ((Matrix) pl2Var.c).set(matrix);
        pl2Var.b++;
        this.d = pl2Var;
    }

    @Override // kb5
    public final void f(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        db5 db5Var = ((paint.getShader() instanceof db5) && ((db5) paint.getShader()).a == this.f) ? (db5) paint.getShader() : new db5(this.f);
        Matrix matrix = db5Var.c;
        matrix.set(db5Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        db5Var.setLocalMatrix(matrix);
        paint.setShader(db5Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(rl4.f(f5, j38.d4));
    }

    @Override // cb5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        BitmapShader bitmapShader;
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled() || (bitmapShader = this.e) == null) {
            return;
        }
        bitmapShader.setLocalMatrix(a());
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
