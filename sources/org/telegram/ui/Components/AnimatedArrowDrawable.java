package org.telegram.ui.Components;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class AnimatedArrowDrawable extends Drawable {
    public final Paint a;
    private Path b = new Path();
    public float c;
    public float d;
    public long e;
    public final boolean f;
    public final float g;
    public final float h;
    public final float i;

    public AnimatedArrowDrawable(int i) {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.O(1.66f));
        paint.setColor(i);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.f = true;
        this.g = 12.66f;
        this.h = 6.16f;
        this.i = 1.66f;
        b();
    }

    public final void a(float f) {
        if (this.d == f) {
            return;
        }
        this.d = f;
        this.e = SystemClock.elapsedRealtime();
        invalidateSelf();
    }

    public final void b() {
        this.b.reset();
        float f = (this.c * 2.0f) - 1.0f;
        float f2 = this.g;
        if (f2 > 0.0f) {
            float f3 = this.h;
            if (f3 > 0.0f) {
                float O = an.O(this.i) / 2.0f;
                float O2 = an.O(f2) - O;
                float O3 = an.O(f3) - O;
                float f4 = O3 - O;
                this.b.moveTo(O, O3 - (this.c * f4));
                this.b.lineTo((O + O2) / 2.0f, (this.c * f4) + O);
                this.b.lineTo(O2, O3 - (f4 * this.c));
                return;
            }
        }
        Path path = this.b;
        if (this.f) {
            path.moveTo(an.M(3.0f), an.M(6.0f) - (an.M(2.0f) * f));
            this.b.lineTo(an.M(8.0f), (an.M(2.0f) * f) + an.M(6.0f));
            this.b.lineTo(an.M(13.0f), an.M(6.0f) - (an.M(2.0f) * f));
            return;
        }
        path.moveTo(an.M(4.5f), (an.M(2.0f) * this.c) + (an.M(12.0f) - (an.M(4.0f) * f)));
        this.b.lineTo(an.M(13.0f), (an.M(2.0f) * this.c) + (an.M(4.0f) * f) + an.M(12.0f));
        this.b.lineTo(an.M(21.5f), (an.M(2.0f) * this.c) + (an.M(12.0f) - (an.M(4.0f) * f)));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.b, this.a);
        if (this.d != this.c) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.e;
            this.e = elapsedRealtime;
            float f = this.c;
            float f2 = this.d;
            if (f < f2) {
                float f3 = (j / 180.0f) + f;
                this.c = f3;
                if (f3 > f2) {
                    this.c = f2;
                }
            } else {
                float f4 = f - (j / 180.0f);
                this.c = f4;
                if (f4 < f2) {
                    this.c = f2;
                }
            }
            b();
            invalidateSelf();
        }
    }

    public float getAnimationProgress() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        float f = this.h;
        return f > 0.0f ? an.M(f) : an.M(26.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float f = this.g;
        return f > 0.0f ? an.M(f) : an.M(26.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    public void setAnimationProgress(float f) {
        this.c = f;
        this.d = f;
        b();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    public AnimatedArrowDrawable(int i, boolean z) {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setColor(i);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.f = z;
        b();
    }
}
