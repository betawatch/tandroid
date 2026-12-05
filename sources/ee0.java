// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ee0 extends Drawable {
    public final Paint a;
    public boolean b;
    public long c;
    public float d;
    public float e;
    public int f;
    public final boolean g;
    public final DecelerateInterpolator h;
    public int i;
    public int j;
    public float k;
    public short l;

    public ee0(boolean z) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.h = new DecelerateInterpolator();
        this.i = -1;
        this.j = -9079435;
        this.k = 300.0f;
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(pl.M(2.0f));
        paint2.setColor(-65536);
        this.g = z;
    }

    public final void a(int i) {
        this.i = i;
        invalidateSelf();
    }

    public final void b(int i) {
        this.j = i;
        invalidateSelf();
    }

    public final void c(boolean z, float f) {
        this.c = 0L;
        float f2 = this.e;
        if (f2 == 1.0f) {
            this.b = true;
        } else if (f2 == 0.0f) {
            this.b = false;
        }
        this.c = 0L;
        if (z) {
            float f3 = this.k;
            if (f2 < f) {
                this.f = (int) (f2 * f3);
            } else {
                this.f = (int) ((1.0f - f2) * f3);
            }
            this.c = System.currentTimeMillis();
            this.d = f;
        } else {
            this.e = f;
            this.d = f;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.e != this.d) {
            if (this.c != 0) {
                int currentTimeMillis = this.f + ((int) (System.currentTimeMillis() - this.c));
                this.f = currentTimeMillis;
                float f = currentTimeMillis;
                float f2 = this.k;
                if (f >= f2) {
                    this.e = this.d;
                } else {
                    float f3 = this.e;
                    float f4 = this.d;
                    DecelerateInterpolator decelerateInterpolator = this.h;
                    float f5 = f / f2;
                    if (f3 < f4) {
                        this.e = decelerateInterpolator.getInterpolation(f5) * this.d;
                    } else {
                        this.e = 1.0f - decelerateInterpolator.getInterpolation(f5);
                    }
                }
            }
            this.c = System.currentTimeMillis();
            invalidateSelf();
        }
        int f6 = mo2.f(this.e, this.i, this.j);
        Paint paint = this.a;
        paint.setColor(f6);
        canvas.save();
        canvas.translate(pl.M(24.0f) / 2.0f, pl.M(24.0f) / 2.0f);
        short s = this.l;
        if (s != 0) {
            canvas.rotate(s);
        }
        float f7 = this.e;
        canvas.translate(-pl.M(0.66f), 0.0f);
        float f8 = this.e;
        boolean z = this.b;
        if (this.g) {
            canvas.rotate((f8 * (z ? -180 : rt7.J2)) + 135.0f);
            f7 = 1.0f;
        } else {
            canvas.rotate(f8 * (z ? -225 : rt7.S1));
        }
        float f9 = 1.0f - f7;
        canvas.drawLine(pl.M(pl.T1(-6.75f, -8.0f, f7)), 0.0f, pl.M(8.0f) - ((paint.getStrokeWidth() / 2.0f) * f9), 0.0f, paint);
        float M = pl.M(-0.25f);
        float M2 = pl.M(pl.T1(7.0f, 8.0f, f7)) - ((paint.getStrokeWidth() / 4.0f) * f9);
        float M3 = pl.M(pl.T1(-7.25f, 0.0f, f7));
        canvas.drawLine(M3, -M, 0.0f, -M2, paint);
        canvas.drawLine(M3, M, 0.0f, M2, paint);
        canvas.restore();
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

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
