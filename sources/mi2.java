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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mi2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final g94 n = new g94();
    public static final int[] r = {-16777216};
    public final ki2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public mi2(Context context) {
        context.getClass();
        this.c = context.getResources();
        ki2 ki2Var = new ki2();
        this.a = ki2Var;
        ki2Var.i = r;
        ki2Var.a(0);
        ki2Var.h = 2.5f;
        ki2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ii2(this, ki2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new ji2(this, ki2Var));
        this.d = ofFloat;
    }

    public static void b(float f, ki2 ki2Var) {
        if (f <= 0.75f) {
            ki2Var.u = ki2Var.i[ki2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = ki2Var.i;
        int i = ki2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        ki2Var.u = ((((i2 >> 24) & ep7.d4) + ((int) ((((i3 >> 24) & ep7.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & ep7.d4) + ((int) ((((i3 >> 16) & ep7.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & ep7.d4) + ((int) ((((i3 >> 8) & ep7.d4) - r4) * f2))) << 8) | ((i2 & ep7.d4) + ((int) (f2 * ((i3 & ep7.d4) - r2))));
    }

    public final void a(float f, ki2 ki2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, ki2Var);
            float floor = (float) (Math.floor(ki2Var.m / 0.8f) + 1.0d);
            float f3 = ki2Var.k;
            float f4 = ki2Var.l;
            ki2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            ki2Var.f = f4;
            float f5 = ki2Var.m;
            ki2Var.g = me4.A(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = ki2Var.m;
            float f7 = ki2Var.k;
            g94 g94Var = n;
            if (f < 0.5f) {
                f2 = (g94Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - g94Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            ki2Var.e = f7;
            ki2Var.f = f2;
            ki2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        ki2 ki2Var = this.a;
        Paint paint = ki2Var.b;
        RectF rectF = ki2Var.a;
        float f = ki2Var.q;
        float f2 = (ki2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((ki2Var.r * ki2Var.p) / 2.0f, ki2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = ki2Var.e;
        float f4 = ki2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((ki2Var.f + f4) * 360.0f) - f5;
        paint.setColor(ki2Var.u);
        paint.setAlpha(ki2Var.t);
        float f7 = ki2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, ki2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = ki2Var.c;
        if (ki2Var.n) {
            Path path = ki2Var.o;
            if (path == null) {
                Path path2 = new Path();
                ki2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (ki2Var.r * ki2Var.p) / 2.0f;
            ki2Var.o.moveTo(0.0f, 0.0f);
            ki2Var.o.lineTo(ki2Var.r * ki2Var.p, 0.0f);
            Path path3 = ki2Var.o;
            float f10 = ki2Var.r;
            float f11 = ki2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, ki2Var.s * f11);
            ki2Var.o.offset((rectF.centerX() + min) - f9, (ki2Var.h / 2.0f) + rectF.centerY());
            ki2Var.o.close();
            paint2.setColor(ki2Var.u);
            paint2.setAlpha(ki2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(ki2Var.o, paint2);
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
        ki2 ki2Var = this.a;
        float f = ki2Var.e;
        ki2Var.k = f;
        float f2 = ki2Var.f;
        ki2Var.l = f2;
        ki2Var.m = ki2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        ki2Var.a(0);
        ki2Var.k = 0.0f;
        ki2Var.l = 0.0f;
        ki2Var.m = 0.0f;
        ki2Var.e = 0.0f;
        ki2Var.f = 0.0f;
        ki2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        ki2 ki2Var = this.a;
        if (ki2Var.n) {
            ki2Var.n = false;
        }
        ki2Var.a(0);
        ki2Var.k = 0.0f;
        ki2Var.l = 0.0f;
        ki2Var.m = 0.0f;
        ki2Var.e = 0.0f;
        ki2Var.f = 0.0f;
        ki2Var.g = 0.0f;
        invalidateSelf();
    }
}
