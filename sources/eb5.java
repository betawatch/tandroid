// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class eb5 implements ib5 {
    public static final hr4 s = new hr4((byte) 27);
    public final Paint a;
    public final cb5 b;
    public final nl2 c;
    public db5 d;
    public BitmapShader e;
    public Bitmap f;
    public int h;
    public int n;
    public Bitmap r;

    public eb5() {
        Paint paint = new Paint(3);
        this.a = paint;
        this.b = new cb5();
        this.c = new nl2((byte) 3);
        this.d = s;
        paint.setFilterBitmap(true);
    }

    public final Matrix a() {
        Bitmap bitmap = this.f;
        cb5 cb5Var = this.b;
        Matrix matrix = cb5Var.a;
        if (bitmap != null) {
            return cb5Var.a(this.d, bitmap, this.h, this.n);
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
        nl2 nl2Var = this.c;
        ((Matrix) nl2Var.c).set(matrix);
        nl2Var.b++;
        this.d = nl2Var;
    }

    @Override // ib5
    public final void f(Paint paint, float f, float f2, float f3, float f4, float f5) {
        Bitmap bitmap = this.f;
        if (bitmap == null || bitmap.isRecycled()) {
            paint.setShader(null);
            paint.setColor(0);
            return;
        }
        bb5 bb5Var = ((paint.getShader() instanceof bb5) && ((bb5) paint.getShader()).a == this.f) ? (bb5) paint.getShader() : new bb5(this.f);
        Matrix matrix = bb5Var.c;
        matrix.set(bb5Var.b.a(this.d, this.f, f, f2));
        matrix.postTranslate(-f3, -f4);
        bb5Var.setLocalMatrix(matrix);
        paint.setShader(bb5Var);
        paint.setFilterBitmap(true);
        paint.setColor(-16777216);
        paint.setAlpha(pl4.f(f5, v28.d4));
    }

    @Override // ab5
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
