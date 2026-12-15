// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f15 extends Drawable {
    public final Paint a;
    private final Path b;
    public float c;
    public ValueAnimator d;
    public boolean e;

    public f15() {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(bm.M(1.33f));
    }

    public final void a(float f, float f2, float f3, float f4, Canvas canvas) {
        this.b.rewind();
        float f5 = f3 * 4.0f;
        float f6 = (f2 - f5) * f;
        this.b.moveTo((27.0f - f4) * f, f6);
        this.b.lineTo(27.0f * f, (f2 + f5) * f);
        this.b.lineTo((27.0f + f4) * f, f6);
        canvas.drawPath(this.b, this.a);
    }

    public final void b(boolean z) {
        if (this.e == z) {
            return;
        }
        this.e = z;
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c, z ? 1.0f : 0.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new md4((Object) this, (byte) 12));
        this.d.setDuration(200L);
        this.d.setInterpolator(f73.g);
        this.d.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        float width = bounds.width() / 54.0f;
        float f = this.c;
        float U1 = bm.U1(8.75f, 7.75f, f);
        a(width, bm.U1(15.5f, 18.5f, f), bm.U1(-1.0f, 1.0f, f), U1, canvas);
        a(width, bm.U1(38.5f, 35.5f, f), bm.U1(1.0f, -1.0f, f), U1, canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return bm.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return bm.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
