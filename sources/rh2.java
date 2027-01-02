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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rh2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final x84 n = new x84((byte) 1);
    public static final int[] r = {-16777216};
    public final ph2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public rh2(Context context) {
        context.getClass();
        this.c = context.getResources();
        ph2 ph2Var = new ph2();
        this.a = ph2Var;
        ph2Var.i = r;
        ph2Var.a(0);
        ph2Var.h = 2.5f;
        ph2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new nh2(this, ph2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new oh2(this, ph2Var));
        this.d = ofFloat;
    }

    public static void b(float f, ph2 ph2Var) {
        if (f <= 0.75f) {
            ph2Var.u = ph2Var.i[ph2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = ph2Var.i;
        int i = ph2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        ph2Var.u = ((((i2 >> 24) & jq7.d4) + ((int) ((((i3 >> 24) & jq7.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & jq7.d4) + ((int) ((((i3 >> 16) & jq7.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & jq7.d4) + ((int) ((((i3 >> 8) & jq7.d4) - r4) * f2))) << 8) | ((i2 & jq7.d4) + ((int) (f2 * ((i3 & jq7.d4) - r2))));
    }

    public final void a(float f, ph2 ph2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, ph2Var);
            float floor = (float) (Math.floor(ph2Var.m / 0.8f) + 1.0d);
            float f3 = ph2Var.k;
            float f4 = ph2Var.l;
            ph2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            ph2Var.f = f4;
            float f5 = ph2Var.m;
            ph2Var.g = vd4.A(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = ph2Var.m;
            float f7 = ph2Var.k;
            x84 x84Var = n;
            if (f < 0.5f) {
                f2 = (x84Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - x84Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            ph2Var.e = f7;
            ph2Var.f = f2;
            ph2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        ph2 ph2Var = this.a;
        Paint paint = ph2Var.b;
        RectF rectF = ph2Var.a;
        float f = ph2Var.q;
        float f2 = (ph2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((ph2Var.r * ph2Var.p) / 2.0f, ph2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = ph2Var.e;
        float f4 = ph2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((ph2Var.f + f4) * 360.0f) - f5;
        paint.setColor(ph2Var.u);
        paint.setAlpha(ph2Var.t);
        float f7 = ph2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, ph2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = ph2Var.c;
        if (ph2Var.n) {
            Path path = ph2Var.o;
            if (path == null) {
                Path path2 = new Path();
                ph2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (ph2Var.r * ph2Var.p) / 2.0f;
            ph2Var.o.moveTo(0.0f, 0.0f);
            ph2Var.o.lineTo(ph2Var.r * ph2Var.p, 0.0f);
            Path path3 = ph2Var.o;
            float f10 = ph2Var.r;
            float f11 = ph2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, ph2Var.s * f11);
            ph2Var.o.offset((rectF.centerX() + min) - f9, (ph2Var.h / 2.0f) + rectF.centerY());
            ph2Var.o.close();
            paint2.setColor(ph2Var.u);
            paint2.setAlpha(ph2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(ph2Var.o, paint2);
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
        ph2 ph2Var = this.a;
        float f = ph2Var.e;
        ph2Var.k = f;
        float f2 = ph2Var.f;
        ph2Var.l = f2;
        ph2Var.m = ph2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        ph2Var.a(0);
        ph2Var.k = 0.0f;
        ph2Var.l = 0.0f;
        ph2Var.m = 0.0f;
        ph2Var.e = 0.0f;
        ph2Var.f = 0.0f;
        ph2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        ph2 ph2Var = this.a;
        if (ph2Var.n) {
            ph2Var.n = false;
        }
        ph2Var.a(0);
        ph2Var.k = 0.0f;
        ph2Var.l = 0.0f;
        ph2Var.m = 0.0f;
        ph2Var.e = 0.0f;
        ph2Var.f = 0.0f;
        ph2Var.g = 0.0f;
        invalidateSelf();
    }
}
