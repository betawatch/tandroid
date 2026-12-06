// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mwa extends Drawable implements Drawable.Callback {
    public final zn a;
    public final Paint b;

    public mwa() {
        zn znVar = new zn(false, true, true);
        this.a = znVar;
        znVar.setCallback(this);
        znVar.n(0.3f, 165L, n63.h);
        znVar.b = 1;
        znVar.x(ul.o());
        znVar.w(ul.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = znVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(ul.O(0.6f));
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
        zn znVar = this.a;
        if (z && TextUtils.equals(znVar.i, concat)) {
            return;
        }
        znVar.a();
        znVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        zn znVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(ul.O(1.6f));
            RectF rectF = ul.P;
            rectF.set(((ul.M(24.0f) - znVar.c()) / 2.0f) - ul.O(3.0f), ul.O(0.2f) + ((ul.M(24.0f) - znVar.e) / 2.0f), ul.O(3.0f) + ((znVar.c() + ul.M(24.0f)) / 2.0f), (ul.M(24.0f) + znVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, ul.O(3.0f), ul.O(3.0f), paint);
        }
        znVar.a.setStrokeWidth(ul.O(0.3f));
        znVar.setBounds(0, (int) ((ul.M(24.0f) - znVar.e) / 2.0f), ul.M(24.0f), (int) ((ul.M(24.0f) + znVar.e) / 2.0f));
        znVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ul.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ul.M(24.0f);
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
