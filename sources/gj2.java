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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class gj2 extends Drawable implements Animatable {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final da4 n = new da4((byte) 1);
    public static final int[] r = {-16777216};
    public final ej2 a;
    public float b;
    public final Resources c;
    public final ValueAnimator d;
    public float e;
    public boolean f;

    public gj2(Context context) {
        context.getClass();
        this.c = context.getResources();
        ej2 ej2Var = new ej2();
        this.a = ej2Var;
        ej2Var.i = r;
        ej2Var.a(0);
        ej2Var.h = 2.5f;
        ej2Var.b.setStrokeWidth(2.5f);
        invalidateSelf();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new cj2(this, ej2Var, (byte) 0));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(h);
        ofFloat.addListener(new dj2(this, ej2Var));
        this.d = ofFloat;
    }

    public static void b(float f, ej2 ej2Var) {
        if (f <= 0.75f) {
            ej2Var.u = ej2Var.i[ej2Var.j];
            return;
        }
        float f2 = (f - 0.75f) / 0.25f;
        int[] iArr = ej2Var.i;
        int i = ej2Var.j;
        int i2 = iArr[i];
        int i3 = iArr[(i + 1) % iArr.length];
        ej2Var.u = ((((i2 >> 24) & or7.d4) + ((int) ((((i3 >> 24) & or7.d4) - r1) * f2))) << 24) | ((((i2 >> 16) & or7.d4) + ((int) ((((i3 >> 16) & or7.d4) - r3) * f2))) << 16) | ((((i2 >> 8) & or7.d4) + ((int) ((((i3 >> 8) & or7.d4) - r4) * f2))) << 8) | ((i2 & or7.d4) + ((int) (f2 * ((i3 & or7.d4) - r2))));
    }

    public final void a(float f, ej2 ej2Var, boolean z) {
        float f2;
        if (this.f) {
            b(f, ej2Var);
            float floor = (float) (Math.floor(ej2Var.m / 0.8f) + 1.0d);
            float f3 = ej2Var.k;
            float f4 = ej2Var.l;
            ej2Var.e = (((f4 - 0.01f) - f3) * f) + f3;
            ej2Var.f = f4;
            float f5 = ej2Var.m;
            ej2Var.g = nf4.A(floor, f5, f, f5);
            return;
        }
        if (f != 1.0f || z) {
            float f6 = ej2Var.m;
            float f7 = ej2Var.k;
            da4 da4Var = n;
            if (f < 0.5f) {
                f2 = (da4Var.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + f7;
            } else {
                float f8 = f7 + 0.79f;
                f7 = f8 - (((1.0f - da4Var.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f2 = f8;
            }
            float f9 = (0.20999998f * f) + f6;
            float f10 = (f + this.e) * 216.0f;
            ej2Var.e = f7;
            ej2Var.f = f2;
            ej2Var.g = f9;
            this.b = f10;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.b, bounds.exactCenterX(), bounds.exactCenterY());
        ej2 ej2Var = this.a;
        Paint paint = ej2Var.b;
        RectF rectF = ej2Var.a;
        float f = ej2Var.q;
        float f2 = (ej2Var.h / 2.0f) + f;
        if (f <= 0.0f) {
            f2 = (Math.min(bounds.width(), bounds.height()) / 2.0f) - Math.max((ej2Var.r * ej2Var.p) / 2.0f, ej2Var.h / 2.0f);
        }
        rectF.set(bounds.centerX() - f2, bounds.centerY() - f2, bounds.centerX() + f2, bounds.centerY() + f2);
        float f3 = ej2Var.e;
        float f4 = ej2Var.g;
        float f5 = (f3 + f4) * 360.0f;
        float f6 = ((ej2Var.f + f4) * 360.0f) - f5;
        paint.setColor(ej2Var.u);
        paint.setAlpha(ej2Var.t);
        float f7 = ej2Var.h / 2.0f;
        rectF.inset(f7, f7);
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, ej2Var.d);
        float f8 = -f7;
        rectF.inset(f8, f8);
        canvas.drawArc(rectF, f5, f6, false, paint);
        Paint paint2 = ej2Var.c;
        if (ej2Var.n) {
            Path path = ej2Var.o;
            if (path == null) {
                Path path2 = new Path();
                ej2Var.o = path2;
                path2.setFillType(Path.FillType.EVEN_ODD);
            } else {
                path.reset();
            }
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float f9 = (ej2Var.r * ej2Var.p) / 2.0f;
            ej2Var.o.moveTo(0.0f, 0.0f);
            ej2Var.o.lineTo(ej2Var.r * ej2Var.p, 0.0f);
            Path path3 = ej2Var.o;
            float f10 = ej2Var.r;
            float f11 = ej2Var.p;
            path3.lineTo((f10 * f11) / 2.0f, ej2Var.s * f11);
            ej2Var.o.offset((rectF.centerX() + min) - f9, (ej2Var.h / 2.0f) + rectF.centerY());
            ej2Var.o.close();
            paint2.setColor(ej2Var.u);
            paint2.setAlpha(ej2Var.t);
            canvas.save();
            canvas.rotate(f5 + f6, rectF.centerX(), rectF.centerY());
            canvas.drawPath(ej2Var.o, paint2);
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
        ej2 ej2Var = this.a;
        float f = ej2Var.e;
        ej2Var.k = f;
        float f2 = ej2Var.f;
        ej2Var.l = f2;
        ej2Var.m = ej2Var.g;
        if (f2 != f) {
            this.f = true;
            valueAnimator.setDuration(666L);
            valueAnimator.start();
            return;
        }
        ej2Var.a(0);
        ej2Var.k = 0.0f;
        ej2Var.l = 0.0f;
        ej2Var.m = 0.0f;
        ej2Var.e = 0.0f;
        ej2Var.f = 0.0f;
        ej2Var.g = 0.0f;
        valueAnimator.setDuration(1332L);
        valueAnimator.start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.d.cancel();
        this.b = 0.0f;
        ej2 ej2Var = this.a;
        if (ej2Var.n) {
            ej2Var.n = false;
        }
        ej2Var.a(0);
        ej2Var.k = 0.0f;
        ej2Var.l = 0.0f;
        ej2Var.m = 0.0f;
        ej2Var.e = 0.0f;
        ej2Var.f = 0.0f;
        ej2Var.g = 0.0f;
        invalidateSelf();
    }
}
