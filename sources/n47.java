// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class n47 extends Drawable {
    public final Paint a;
    public final Paint b;
    public boolean c;
    public long d;
    public float e;
    public float f;
    public int g;
    public boolean h;
    public final DecelerateInterpolator i;
    public int j;
    public int k;
    public boolean l;
    public float m;
    public boolean n;
    public int o;

    public n47() {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.h = true;
        this.i = new DecelerateInterpolator();
        this.o = lq7.d4;
        paint.setStrokeWidth(hl.M(2.0f));
        paint2.setStrokeWidth(hl.p * 1.66f);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStyle(Paint.Style.STROKE);
        this.m = 1.0f;
    }

    public final void a(boolean z, float f) {
        this.d = 0L;
        float f2 = this.f;
        if (f2 == 1.0f) {
            this.c = true;
        } else if (f2 == 0.0f) {
            this.c = false;
        }
        this.d = 0L;
        if (z) {
            if (f2 < f) {
                this.g = (int) (f2 * 200.0f);
            } else {
                this.g = (int) ((1.0f - f2) * 200.0f);
            }
            this.d = SystemClock.elapsedRealtime();
            this.e = f;
        } else {
            this.f = f;
            this.e = f;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float abs;
        float M;
        float abs2;
        float abs3;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.d;
        long j2 = elapsedRealtime - j;
        float f = this.f;
        float f2 = this.e;
        if (f != f2) {
            if (j != 0) {
                int i = (int) (this.g + j2);
                this.g = i;
                if (i >= 200) {
                    this.f = f2;
                } else {
                    DecelerateInterpolator decelerateInterpolator = this.i;
                    float f3 = i / 200.0f;
                    if (f < f2) {
                        this.f = decelerateInterpolator.getInterpolation(f3) * this.e;
                    } else {
                        this.f = 1.0f - decelerateInterpolator.getInterpolation(f3);
                    }
                }
            }
            invalidateSelf();
        }
        float f4 = this.m;
        if (f4 < 1.0f) {
            float f5 = (j2 / 200.0f) + f4;
            this.m = f5;
            if (f5 > 1.0f) {
                this.m = 1.0f;
            }
            invalidateSelf();
        }
        this.d = elapsedRealtime;
        canvas.save();
        canvas.translate(((hl.M(24.0f) / 2) - hl.M(9.0f)) - (hl.M(1.0f) * this.f), hl.M(24.0f) / 2);
        int i2 = this.j;
        if (i2 == 0) {
            i2 = xrb.w0(null, xrb.v8, false);
        }
        int i3 = this.k;
        if (i3 == 0) {
            i3 = xrb.w0(null, xrb.s8, false);
        }
        boolean z = this.h;
        float f6 = this.f;
        boolean z2 = this.c;
        Paint paint = this.a;
        if (z) {
            canvas.rotate(f6 * (z2 ? -180 : lq7.J2), hl.M(9.0f), 0.0f);
            paint.setColor(i2);
            paint.setAlpha(this.o);
            canvas.drawLine(this.l ? se4.A(1.0f, this.f, paint.getStrokeWidth() / 2.0f, hl.M(0.5f) * this.f) : 0.0f, 0.0f, ((hl.M(18.0f) - (hl.M(3.0f) * this.f)) - 0.0f) - (this.l ? (1.0f - this.f) * (paint.getStrokeWidth() / 2.0f) : 0.0f), 0.0f, paint);
            abs = ((1.0f - Math.abs(this.f)) * hl.M(5.0f)) - (Math.abs(this.f) * hl.M(0.5f));
            M = hl.M(18.0f) - (Math.abs(this.f) * hl.M(2.5f));
            abs2 = (Math.abs(this.f) * hl.M(2.0f)) + hl.M(5.0f);
            abs3 = Math.abs(this.f) * hl.M(7.5f);
            if (this.l) {
                abs3 = se4.A(1.0f, this.f, paint.getStrokeWidth() / 2.0f, abs3);
                float M2 = (hl.M(0.5f) * this.f) + abs;
                M -= ((1.0f - this.f) * (paint.getStrokeWidth() / 2.0f)) + (hl.M(0.5f) * this.f);
                abs2 -= hl.M(0.25f) * this.f;
                abs = (hl.M(0.25f) * this.f) + M2;
            }
        } else {
            canvas.rotate(f6 * (z2 ? -225 : 135), hl.M(9.0f), 0.0f);
            if (this.n) {
                paint.setColor(i2);
                paint.setAlpha(this.o);
                canvas.drawLine((hl.M(1.0f) * this.f) + ((1.0f - Math.abs(this.f)) * hl.O(2.0f)), 0.0f, ((hl.M(17.0f) * this.f) + ((1.0f - this.f) * hl.O(16.0f))) - 0.0f, 0.0f, paint);
                abs = ((1.0f - Math.abs(this.f)) * hl.O(5.0f)) - (Math.abs(this.f) * hl.O(0.5f));
                M = (Math.abs(this.f) * hl.O(9.0f)) + ((1.0f - Math.abs(this.f)) * hl.O(16.0f));
                abs2 = (Math.abs(this.f) * hl.O(3.0f)) + hl.O(5.0f);
                abs3 = (Math.abs(this.f) * hl.O(7.0f)) + hl.O(2.0f);
            } else {
                int w0 = xrb.w0(null, xrb.y8, false);
                hl.S0(this.f, 1.0f, i3, xrb.w0(null, xrb.w8, false));
                paint.setColor(hl.S0(this.f, 1.0f, i2, w0));
                paint.setAlpha(this.o);
                canvas.drawLine(this.f * hl.M(1.0f), 0.0f, (hl.M(18.0f) - (hl.M(1.0f) * this.f)) - 0.0f, 0.0f, paint);
                abs = ((1.0f - Math.abs(this.f)) * hl.M(5.0f)) - (Math.abs(this.f) * hl.M(0.5f));
                M = hl.M(18.0f) - (Math.abs(this.f) * hl.M(9.0f));
                abs2 = (Math.abs(this.f) * hl.M(3.0f)) + hl.M(5.0f);
                abs3 = Math.abs(this.f) * hl.M(9.0f);
            }
        }
        float f7 = abs3;
        float f8 = abs2;
        float f9 = abs;
        float f10 = M;
        if (this.n) {
            canvas.drawLine(f7, -f8, f10, -f9, paint);
            canvas.drawLine(f7, f8, f10, f9, paint);
        } else {
            canvas.drawLine(f7, -f8, f10 - 0.0f, -f9, paint);
            canvas.drawLine(f7, f8, f10, f9, paint);
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return hl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return hl.M(24.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.o != i) {
            this.o = i;
            this.a.setAlpha(i);
            this.b.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
