// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ewa extends Drawable implements Drawable.Callback {
    public final un a;
    public final Paint b;

    public ewa() {
        un unVar = new un(false, true, true);
        this.a = unVar;
        unVar.setCallback(this);
        unVar.n(0.3f, 165L, j63.h);
        unVar.b = 1;
        unVar.x(pl.o());
        unVar.w(pl.M(10.0f));
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = unVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(pl.O(0.6f));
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
        un unVar = this.a;
        if (z && TextUtils.equals(unVar.i, concat)) {
            return;
        }
        unVar.a();
        unVar.t(concat, z, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        un unVar = this.a;
        Paint paint = this.b;
        if (paint != null) {
            paint.setStrokeWidth(pl.O(1.6f));
            RectF rectF = pl.P;
            rectF.set(((pl.M(24.0f) - unVar.c()) / 2.0f) - pl.O(3.0f), pl.O(0.2f) + ((pl.M(24.0f) - unVar.e) / 2.0f), pl.O(3.0f) + ((unVar.c() + pl.M(24.0f)) / 2.0f), (pl.M(24.0f) + unVar.e) / 2.0f);
            canvas.drawRoundRect(rectF, pl.O(3.0f), pl.O(3.0f), paint);
        }
        unVar.a.setStrokeWidth(pl.O(0.3f));
        unVar.setBounds(0, (int) ((pl.M(24.0f) - unVar.e) / 2.0f), pl.M(24.0f), (int) ((pl.M(24.0f) + unVar.e) / 2.0f));
        unVar.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return pl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return pl.M(24.0f);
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
