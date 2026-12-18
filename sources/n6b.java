// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n6b extends Drawable implements Drawable.Callback {
    public final jo a;
    public final Paint b;

    public n6b() {
        jo joVar = new jo(false, true, true);
        this.a = joVar;
        joVar.setCallback(this);
        joVar.n(0.3f, 165L, i83.h);
        joVar.b = 1;
        joVar.x(cm.o());
        joVar.w(cm.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = joVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(cm.O(0.6f));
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
        jo joVar = this.a;
        if (z && TextUtils.equals(joVar.i, concat)) {
            return;
        }
        joVar.a();
        joVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        jo joVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(cm.O(1.6f));
            RectF rectF = cm.P;
            rectF.set(((cm.M(24.0f) - joVar.c()) / 2.0f) - cm.O(3.0f), cm.O(0.2f) + ((cm.M(24.0f) - joVar.e) / 2.0f), cm.O(3.0f) + ((joVar.c() + cm.M(24.0f)) / 2.0f), (cm.M(24.0f) + joVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, cm.O(3.0f), cm.O(3.0f), paint);
        }
        joVar.a.setStrokeWidth(cm.O(0.3f));
        joVar.setBounds(0, (int) ((cm.M(24.0f) - joVar.e) / 2.0f), cm.M(24.0f), (int) ((cm.M(24.0f) + joVar.e) / 2.0f));
        joVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cm.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cm.M(24.0f);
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
