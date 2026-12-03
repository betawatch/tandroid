// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class rua extends Drawable implements Drawable.Callback {
    public final tn a;
    public final Paint b;

    public rua() {
        tn tnVar = new tn(false, true, true);
        this.a = tnVar;
        tnVar.setCallback(this);
        tnVar.n(0.3f, 165L, j63.h);
        tnVar.b = 1;
        tnVar.x(ol.o());
        tnVar.w(ol.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = tnVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(ol.O(0.6f));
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
        tn tnVar = this.a;
        if (z && TextUtils.equals(tnVar.i, concat)) {
            return;
        }
        tnVar.a();
        tnVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        tn tnVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(ol.O(1.6f));
            RectF rectF = ol.P;
            rectF.set(((ol.M(24.0f) - tnVar.c()) / 2.0f) - ol.O(3.0f), ol.O(0.2f) + ((ol.M(24.0f) - tnVar.e) / 2.0f), ol.O(3.0f) + ((tnVar.c() + ol.M(24.0f)) / 2.0f), (ol.M(24.0f) + tnVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, ol.O(3.0f), ol.O(3.0f), paint);
        }
        tnVar.a.setStrokeWidth(ol.O(0.3f));
        tnVar.setBounds(0, (int) ((ol.M(24.0f) - tnVar.e) / 2.0f), ol.M(24.0f), (int) ((ol.M(24.0f) + tnVar.e) / 2.0f));
        tnVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ol.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ol.M(24.0f);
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
