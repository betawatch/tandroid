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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lm2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final eg4 n = new eg4((byte) 1);
    public static final int[] r = {-16777216};
    public final jm2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public lm2(Context context) {
        context.getClass();
        this.c = context.getResources();
        jm2 jm2Var = new jm2();
        this.a = jm2Var;
        jm2Var.i = r;
        jm2Var.a(0);
        jm2Var.h = 2.5f;
        jm2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new hm2(this, jm2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new im2(this, jm2Var));
        this.d = ofFloat;
    }

    public static void b(float f, jm2 jm2Var) {
        if (f <= 0.75f) {
            jm2Var.u = jm2Var.i[jm2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = jm2Var.i;
        int i = jm2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        jm2Var.u = ((((i2 >> 24) & q28.d4) + ((int) ((((i3 >> 24) & q28.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & q28.d4) + ((int) ((((i3 >> 16) & q28.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & q28.d4) + ((int) ((((i3 >> 8) & q28.d4) - r4) * f2))) << 8) | ((i2 & q28.d4) + ((int) (f2 * ((i3 & q28.d4) - r2))));
    }

    public final void a(float f, jm2 jm2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, jm2Var);
            float floor = (float) (Math.floor(jm2Var.m / 0.8f) + 1.0d);
            float f3 = jm2Var.k;
            float f4 = jm2Var.l;
            jm2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            jm2Var.f = f4;
            float f5 = jm2Var.m;
            jm2Var.g = jl4.z(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = jm2Var.m;
            float f7 = jm2Var.k;
            eg4 eg4Var = n;
            if (f < 0.5f) {
                f2 = (eg4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - eg4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            jm2Var.e = f7;
            jm2Var.f = f2;
            jm2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        jm2 jm2Var = this.a;
        Paint paint = jm2Var.b;
        RectF rectF = jm2Var.a;
        float f = jm2Var.q;
        float f2 = (jm2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((jm2Var.r * jm2Var.p) / 2.0f, jm2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = jm2Var.e;
        float f4 = jm2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((jm2Var.f + f4) * 360.0f) - f5;
        paint.setColor(jm2Var.u);
        paint.setAlpha(jm2Var.t);
        float f7 = jm2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, jm2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = jm2Var.c;
        if (jm2Var.n) {
            Path path = jm2Var.o;
            if (path == null) {
                Path path2 = new Path();
                jm2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (jm2Var.r * jm2Var.p) / 2.0f;
            jm2Var.o.moveTo(0.0f, 0.0f);
            jm2Var.o.lineTo(jm2Var.r * jm2Var.p, 0.0f);
            Path path3 = jm2Var.o;
            float f10 = jm2Var.r;
            float f11 = jm2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, jm2Var.s * f11);
            jm2Var.o.offset((rectF.centerX() + min) - f9, (jm2Var.h / 2.0f) + rectF.centerY());
            jm2Var.o.close();
            paint2.setColor(jm2Var.u);
            paint2.setAlpha(jm2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(jm2Var.o, paint2);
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
        jm2 jm2Var = this.a;
        float f = jm2Var.e;
        jm2Var.k = f;
        float f2 = jm2Var.f;
        jm2Var.l = f2;
        jm2Var.m = jm2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        jm2Var.a(0);
        jm2Var.k = 0.0f;
        jm2Var.l = 0.0f;
        jm2Var.m = 0.0f;
        jm2Var.e = 0.0f;
        jm2Var.f = 0.0f;
        jm2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        jm2 jm2Var = this.a;
        if (jm2Var.n) {
            jm2Var.n = false;
        }
        jm2Var.a(0);
        jm2Var.k = 0.0f;
        jm2Var.l = 0.0f;
        jm2Var.m = 0.0f;
        jm2Var.e = 0.0f;
        jm2Var.f = 0.0f;
        jm2Var.g = 0.0f;
        invalidateSelf();
    }
}
