// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class uj2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final ya4 n = new ya4((byte) 1);
    public static final int[] r = {-16777216};
    public final sj2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public uj2(Context context) {
        context.getClass();
        this.c = context.getResources();
        sj2 sj2Var = new sj2();
        this.a = sj2Var;
        sj2Var.i = r;
        sj2Var.a(0);
        sj2Var.h = 2.5f;
        sj2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new qj2(this, sj2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new rj2(this, sj2Var));
        this.d = ofFloat;
    }

    public static void b(float f, sj2 sj2Var) {
        if (f <= 0.75f) {
            sj2Var.u = sj2Var.i[sj2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = sj2Var.i;
        int i = sj2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        sj2Var.u = ((((i2 >> 24) & es7.d4) + ((int) ((((i3 >> 24) & es7.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & es7.d4) + ((int) ((((i3 >> 16) & es7.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & es7.d4) + ((int) ((((i3 >> 8) & es7.d4) - r4) * f2))) << 8) | ((i2 & es7.d4) + ((int) (f2 * ((i3 & es7.d4) - r2))));
    }

    public final void a(float f, sj2 sj2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, sj2Var);
            float floor = (float) (Math.floor(sj2Var.m / 0.8f) + 1.0d);
            float f3 = sj2Var.k;
            float f4 = sj2Var.l;
            sj2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            sj2Var.f = f4;
            float f5 = sj2Var.m;
            sj2Var.g = en4.z(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = sj2Var.m;
            float f7 = sj2Var.k;
            ya4 ya4Var = n;
            if (f < 0.5f) {
                f2 = (ya4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - ya4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            sj2Var.e = f7;
            sj2Var.f = f2;
            sj2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        sj2 sj2Var = this.a;
        Paint paint = sj2Var.b;
        RectF rectF = sj2Var.a;
        float f = sj2Var.q;
        float f2 = (sj2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((sj2Var.r * sj2Var.p) / 2.0f, sj2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = sj2Var.e;
        float f4 = sj2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((sj2Var.f + f4) * 360.0f) - f5;
        paint.setColor(sj2Var.u);
        paint.setAlpha(sj2Var.t);
        float f7 = sj2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, sj2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = sj2Var.c;
        if (sj2Var.n) {
            Path path = sj2Var.o;
            if (path == null) {
                Path path2 = new Path();
                sj2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (sj2Var.r * sj2Var.p) / 2.0f;
            sj2Var.o.moveTo(0.0f, 0.0f);
            sj2Var.o.lineTo(sj2Var.r * sj2Var.p, 0.0f);
            Path path3 = sj2Var.o;
            float f10 = sj2Var.r;
            float f11 = sj2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, sj2Var.s * f11);
            sj2Var.o.offset((rectF.centerX() + min) - f9, (sj2Var.h / 2.0f) + rectF.centerY());
            sj2Var.o.close();
            paint2.setColor(sj2Var.u);
            paint2.setAlpha(sj2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(sj2Var.o, paint2);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.a.t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.t = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        ValueAnimator valueAnimator = this.d;
        valueAnimator.cancel();
        sj2 sj2Var = this.a;
        float f = sj2Var.e;
        sj2Var.k = f;
        float f2 = sj2Var.f;
        sj2Var.l = f2;
        sj2Var.m = sj2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        sj2Var.a(0);
        sj2Var.k = 0.0f;
        sj2Var.l = 0.0f;
        sj2Var.m = 0.0f;
        sj2Var.e = 0.0f;
        sj2Var.f = 0.0f;
        sj2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        sj2 sj2Var = this.a;
        if (sj2Var.n) {
            sj2Var.n = false;
        }
        sj2Var.a(0);
        sj2Var.k = 0.0f;
        sj2Var.l = 0.0f;
        sj2Var.m = 0.0f;
        sj2Var.e = 0.0f;
        sj2Var.f = 0.0f;
        sj2Var.g = 0.0f;
        invalidateSelf();
    }
}
