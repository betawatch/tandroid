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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class lj2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final aa4 n = new aa4();
    public static final int[] r = {-16777216};
    public final jj2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public lj2(Context context) {
        context.getClass();
        this.c = context.getResources();
        jj2 jj2Var = new jj2();
        this.a = jj2Var;
        jj2Var.i = r;
        jj2Var.a(0);
        jj2Var.h = 2.5f;
        jj2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new hj2(this, jj2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new ij2(this, jj2Var));
        this.d = ofFloat;
    }

    public static void b(float f, jj2 jj2Var) {
        if (f <= 0.75f) {
            jj2Var.u = jj2Var.i[jj2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = jj2Var.i;
        int i = jj2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        jj2Var.u = ((((i2 >> 24) & op7.d4) + ((int) ((((i3 >> 24) & op7.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & op7.d4) + ((int) ((((i3 >> 16) & op7.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & op7.d4) + ((int) ((((i3 >> 8) & op7.d4) - r4) * f2))) << 8) | ((i2 & op7.d4) + ((int) (f2 * ((i3 & op7.d4) - r2))));
    }

    public final void a(float f, jj2 jj2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, jj2Var);
            float floor = (float) (Math.floor(jj2Var.m / 0.8f) + 1.0d);
            float f3 = jj2Var.k;
            float f4 = jj2Var.l;
            jj2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            jj2Var.f = f4;
            float f5 = jj2Var.m;
            jj2Var.g = te4.A(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = jj2Var.m;
            float f7 = jj2Var.k;
            aa4 aa4Var = n;
            if (f < 0.5f) {
                f2 = (aa4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - aa4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            jj2Var.e = f7;
            jj2Var.f = f2;
            jj2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        jj2 jj2Var = this.a;
        Paint paint = jj2Var.b;
        RectF rectF = jj2Var.a;
        float f = jj2Var.q;
        float f2 = (jj2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((jj2Var.r * jj2Var.p) / 2.0f, jj2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = jj2Var.e;
        float f4 = jj2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((jj2Var.f + f4) * 360.0f) - f5;
        paint.setColor(jj2Var.u);
        paint.setAlpha(jj2Var.t);
        float f7 = jj2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, jj2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = jj2Var.c;
        if (jj2Var.n) {
            Path path = jj2Var.o;
            if (path == null) {
                Path path2 = new Path();
                jj2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (jj2Var.r * jj2Var.p) / 2.0f;
            jj2Var.o.moveTo(0.0f, 0.0f);
            jj2Var.o.lineTo(jj2Var.r * jj2Var.p, 0.0f);
            Path path3 = jj2Var.o;
            float f10 = jj2Var.r;
            float f11 = jj2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, jj2Var.s * f11);
            jj2Var.o.offset((rectF.centerX() + min) - f9, (jj2Var.h / 2.0f) + rectF.centerY());
            jj2Var.o.close();
            paint2.setColor(jj2Var.u);
            paint2.setAlpha(jj2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(jj2Var.o, paint2);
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
        jj2 jj2Var = this.a;
        float f = jj2Var.e;
        jj2Var.k = f;
        float f2 = jj2Var.f;
        jj2Var.l = f2;
        jj2Var.m = jj2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        jj2Var.a(0);
        jj2Var.k = 0.0f;
        jj2Var.l = 0.0f;
        jj2Var.m = 0.0f;
        jj2Var.e = 0.0f;
        jj2Var.f = 0.0f;
        jj2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        jj2 jj2Var = this.a;
        if (jj2Var.n) {
            jj2Var.n = false;
        }
        jj2Var.a(0);
        jj2Var.k = 0.0f;
        jj2Var.l = 0.0f;
        jj2Var.m = 0.0f;
        jj2Var.e = 0.0f;
        jj2Var.f = 0.0f;
        jj2Var.g = 0.0f;
        invalidateSelf();
    }
}
