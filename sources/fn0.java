// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fn0 extends Drawable {
    public float a = 1.0f;
    public final Paint b = new Paint(1);
    public final Rect c = new Rect();
    private final Path d = new Path();
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ Drawable g;
    public final /* synthetic */ float h;
    public final /* synthetic */ gn0 i;

    public fn0(gn0 gn0Var, float f, float f2, Drawable drawable, float f3) {
        this.i = gn0Var;
        this.e = f;
        this.f = f2;
        this.g = drawable;
        this.h = f3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Bitmap b;
        gn0 gn0Var = this.i;
        cn0 cn0Var = gn0Var.a;
        Matrix matrix = gn0Var.p;
        Paint paint = null;
        if (cn0Var != null && (b = cn0Var.b()) != null) {
            if (gn0Var.o == null || gn0Var.n != b) {
                gn0Var.n = b;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(b, tileMode, tileMode);
                gn0Var.o = bitmapShader;
                gn0Var.h.setShader(bitmapShader);
            }
            matrix.reset();
            matrix.postTranslate((-0.0f) - this.e, (-0.0f) - this.f);
            if (cn0Var.b != null) {
                matrix.preScale(r3.getWidth() / b.getWidth(), cn0Var.b.getHeight() / b.getHeight());
            }
            gn0Var.o.setLocalMatrix(matrix);
            gn0Var.h.setAlpha((int) (this.a * 255.0f));
            paint = gn0Var.h;
        }
        Paint paint2 = paint;
        Rect bounds = getBounds();
        Drawable drawable = this.g;
        Paint paint3 = this.b;
        float f = this.h;
        if (paint2 == null && (cn0Var == null || !cn0Var.c())) {
            if (drawable != null) {
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                return;
            }
            paint3.setColor(-14145495);
            if (f <= 0.0f) {
                canvas.drawRect(bounds, paint3);
                return;
            }
            RectF rectF = bm.P;
            rectF.set(bounds);
            canvas.drawRoundRect(rectF, f, f, paint3);
            return;
        }
        if (drawable != null) {
            canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, rv7.d4, 31);
            drawable.setBounds(bounds);
            drawable.draw(canvas);
            Rect rect = this.c;
            if (cn0Var == null || !cn0Var.c()) {
                canvas.drawRect(bounds, paint2);
            } else {
                canvas.save();
                getPadding(rect);
                RectF rectF2 = bm.P;
                rectF2.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
                this.d.rewind();
                this.d.addRoundRect(rectF2, f, f, Path.Direction.CW);
                canvas.clipPath(this.d);
                gn0Var.b(canvas, false);
                canvas.restore();
            }
            canvas.restore();
            getPadding(rect);
            RectF rectF3 = bm.P;
            rectF3.set(bounds.left + rect.left, bounds.top + rect.top, bounds.right - rect.right, bounds.bottom - rect.bottom);
            paint3.setColor(1711276032);
            canvas.drawRoundRect(rectF3, f, f, paint3);
            return;
        }
        if (f > 0.0f) {
            RectF rectF4 = bm.P;
            rectF4.set(bounds);
            if (cn0Var == null || !cn0Var.c()) {
                canvas.drawRoundRect(rectF4, f, f, paint2);
            } else {
                canvas.save();
                this.d.rewind();
                this.d.addRoundRect(rectF4, f, f, Path.Direction.CW);
                canvas.clipPath(this.d);
                gn0Var.b(canvas, false);
                canvas.restore();
            }
        } else if (cn0Var == null || !cn0Var.c()) {
            canvas.drawRect(bounds, paint2);
        } else {
            canvas.save();
            canvas.clipRect(bounds);
            gn0Var.b(canvas, false);
            canvas.restore();
        }
        paint3.setColor(1711276032);
        if (f <= 0.0f) {
            canvas.drawRect(bounds, paint3);
            return;
        }
        RectF rectF5 = bm.P;
        rectF5.set(bounds);
        canvas.drawRoundRect(rectF5, f, f, paint3);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Drawable drawable = this.g;
        if (drawable != null) {
            return drawable.getPadding(rect);
        }
        rect.set(0, 0, 0, 0);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a = i / 255.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
