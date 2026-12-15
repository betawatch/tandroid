// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pya extends Drawable implements Drawable.Callback {
    public final io a;
    public final Paint b;

    public pya() {
        io ioVar = new io(false, true, true);
        this.a = ioVar;
        ioVar.setCallback(this);
        ioVar.n(0.3f, 165L, f73.h);
        ioVar.b = 1;
        ioVar.x(bm.o());
        ioVar.w(bm.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = ioVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(bm.O(0.6f));
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    public static String a(float f) {
        float round = Math.round(f * 10.0f) / 10.0f;
        long j = (long) round;
        return round == ((float) j) ? String.valueOf(j) : String.valueOf(round);
    }

    public final void b(boolean z, float f) {
        String concat = a(f).concat("X");
        io ioVar = this.a;
        if (z && TextUtils.equals(ioVar.i, concat)) {
            return;
        }
        ioVar.a();
        ioVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        io ioVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(bm.O(1.6f));
            RectF rectF = bm.P;
            rectF.set(((bm.M(24.0f) - ioVar.c()) / 2.0f) - bm.O(3.0f), bm.O(0.2f) + ((bm.M(24.0f) - ioVar.e) / 2.0f), bm.O(3.0f) + ((ioVar.c() + bm.M(24.0f)) / 2.0f), (bm.M(24.0f) + ioVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, bm.O(3.0f), bm.O(3.0f), paint);
        }
        ioVar.a.setStrokeWidth(bm.O(0.3f));
        ioVar.setBounds(0, (int) ((bm.M(24.0f) - ioVar.e) / 2.0f), bm.M(24.0f), (int) ((bm.M(24.0f) + ioVar.e) / 2.0f));
        ioVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return bm.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return bm.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.C = i;
        Paint paint = this.b;
        if (paint != null) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
