// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b99 implements ab5, io0, ja5 {
    public final a99 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ c99 h;

    public b99(c99 c99Var, a99 a99Var) {
        this.h = c99Var;
        this.a = a99Var;
    }

    @Override // ja5
    public final int a() {
        return k().a();
    }

    @Override // io0
    public final ho0 b() {
        return new ho0(this, this, this);
    }

    @Override // ja5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        c99 c99Var = this.h;
        a99 a99Var = this.a;
        float f4 = a99Var != null ? c99Var.m : 0.0f;
        if (f4 < 1.0f) {
            w95 w95Var = c99Var.b;
            if (w95Var == null) {
                w95Var = null;
            }
            w95Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - c99Var.l;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f3 = f;
                canvas2.translate(-f3, -f2);
                j(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
                canvas2.restore();
            } else {
                f3 = f;
            }
        } else {
            f3 = f;
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        if (f4 > 0.0f) {
            if (f4 < 1.0f) {
                canvas2.saveLayerAlpha(null, (int) (f4 * 255.0f));
            }
            (k09.B(a99Var) ? a99Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // ja5
    public final int e() {
        return k().e();
    }

    @Override // ja5
    public final int g() {
        return k().g();
    }

    @Override // ab5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        a99 a99Var = this.a;
        c99 c99Var = this.h;
        float f5 = a99Var != null ? c99Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (c99Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = c99Var.l;
                if (f6 > 0.0f) {
                    int q1 = d7c.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                c99Var.b.h(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - c99Var.l;
            if (f7 > 0.0f) {
                j(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.h(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // ja5
    public final boolean i() {
        w95 w95Var = this.h.b;
        if (w95Var == null) {
            w95Var = null;
        }
        a99 a99Var = this.a;
        a99 a99Var2 = k09.B(a99Var) ? a99Var : null;
        if (w95Var == null || w95Var.e() <= 1) {
            return false;
        }
        return a99Var == null || (a99Var2 != null && a99Var2.i());
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        c99 c99Var = this.h;
        boolean z = c99Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(d7c.q1(f5, c99Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != c99Var.j || this.f != max) {
            this.e = c99Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, d7c.q1(0.8f, c99Var.j), c99Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, bs1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final ja5 k() {
        w95 w95Var = this.h.b;
        if (w95Var == null) {
            w95Var = null;
        }
        a99 a99Var = this.a;
        a99 a99Var2 = k09.B(a99Var) ? a99Var : null;
        return (a99Var2 == null || w95Var.e() < a99Var2.e()) ? w95Var : a99Var2;
    }

    @Override // io0
    public final void c(ho0 ho0Var) {
    }
}
