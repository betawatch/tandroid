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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ok2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final ub4 n = new ub4((byte) 1);
    public static final int[] r = {-16777216};
    public final mk2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public ok2(Context context) {
        context.getClass();
        this.c = context.getResources();
        mk2 mk2Var = new mk2();
        this.a = mk2Var;
        mk2Var.i = r;
        mk2Var.a(0);
        mk2Var.h = 2.5f;
        mk2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new kk2(this, mk2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new lk2(this, mk2Var));
        this.d = ofFloat;
    }

    public static void b(float f, mk2 mk2Var) {
        if (f <= 0.75f) {
            mk2Var.u = mk2Var.i[mk2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = mk2Var.i;
        int i = mk2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        mk2Var.u = ((((i2 >> 24) & rv7.d4) + ((int) ((((i3 >> 24) & rv7.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & rv7.d4) + ((int) ((((i3 >> 16) & rv7.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & rv7.d4) + ((int) ((((i3 >> 8) & rv7.d4) - r4) * f2))) << 8) | ((i2 & rv7.d4) + ((int) (f2 * ((i3 & rv7.d4) - r2))));
    }

    public final void a(float f, mk2 mk2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, mk2Var);
            float floor = (float) (Math.floor(mk2Var.m / 0.8f) + 1.0d);
            float f3 = mk2Var.k;
            float f4 = mk2Var.l;
            mk2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            mk2Var.f = f4;
            float f5 = mk2Var.m;
            mk2Var.g = io4.z(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = mk2Var.m;
            float f7 = mk2Var.k;
            ub4 ub4Var = n;
            if (f < 0.5f) {
                f2 = (ub4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - ub4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            mk2Var.e = f7;
            mk2Var.f = f2;
            mk2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        mk2 mk2Var = this.a;
        Paint paint = mk2Var.b;
        RectF rectF = mk2Var.a;
        float f = mk2Var.q;
        float f2 = (mk2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((mk2Var.r * mk2Var.p) / 2.0f, mk2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = mk2Var.e;
        float f4 = mk2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((mk2Var.f + f4) * 360.0f) - f5;
        paint.setColor(mk2Var.u);
        paint.setAlpha(mk2Var.t);
        float f7 = mk2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, mk2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = mk2Var.c;
        if (mk2Var.n) {
            Path path = mk2Var.o;
            if (path == null) {
                Path path2 = new Path();
                mk2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (mk2Var.r * mk2Var.p) / 2.0f;
            mk2Var.o.moveTo(0.0f, 0.0f);
            mk2Var.o.lineTo(mk2Var.r * mk2Var.p, 0.0f);
            Path path3 = mk2Var.o;
            float f10 = mk2Var.r;
            float f11 = mk2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, mk2Var.s * f11);
            mk2Var.o.offset((rectF.centerX() + min) - f9, (mk2Var.h / 2.0f) + rectF.centerY());
            mk2Var.o.close();
            paint2.setColor(mk2Var.u);
            paint2.setAlpha(mk2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(mk2Var.o, paint2);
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
        mk2 mk2Var = this.a;
        float f = mk2Var.e;
        mk2Var.k = f;
        float f2 = mk2Var.f;
        mk2Var.l = f2;
        mk2Var.m = mk2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        mk2Var.a(0);
        mk2Var.k = 0.0f;
        mk2Var.l = 0.0f;
        mk2Var.m = 0.0f;
        mk2Var.e = 0.0f;
        mk2Var.f = 0.0f;
        mk2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        mk2 mk2Var = this.a;
        if (mk2Var.n) {
            mk2Var.n = false;
        }
        mk2Var.a(0);
        mk2Var.k = 0.0f;
        mk2Var.l = 0.0f;
        mk2Var.m = 0.0f;
        mk2Var.e = 0.0f;
        mk2Var.f = 0.0f;
        mk2Var.g = 0.0f;
        invalidateSelf();
    }
}
