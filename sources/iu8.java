// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iu8 implements f25, an0, o15 {
    public final hu8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ ju8 h;

    public iu8(ju8 ju8Var, hu8 hu8Var) {
        this.h = ju8Var;
        this.a = hu8Var;
    }

    @Override // o15
    public final int a() {
        return k().a();
    }

    @Override // an0
    public final zm0 b() {
        return new zm0(this, this, this);
    }

    @Override // o15
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        ju8 ju8Var = this.h;
        hu8 hu8Var = this.a;
        float f4 = hu8Var != null ? ju8Var.m : 0.0f;
        if (f4 < 1.0f) {
            b15 b15Var = ju8Var.b;
            if (b15Var == null) {
                b15Var = null;
            }
            b15Var.e(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - ju8Var.l;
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
            (qm8.B(hu8Var) ? hu8Var : null).e(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // f25
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        hu8 hu8Var = this.a;
        ju8 ju8Var = this.h;
        float f5 = hu8Var != null ? ju8Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (ju8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = ju8Var.l;
                if (f6 > 0.0f) {
                    int q1 = eve.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                ju8Var.b.f(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - ju8Var.l;
            if (f7 > 0.0f) {
                j(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.f(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // o15
    public final int g() {
        return k().g();
    }

    @Override // o15
    public final int h() {
        return k().h();
    }

    @Override // o15
    public final boolean i() {
        b15 b15Var = this.h.b;
        if (b15Var == null) {
            b15Var = null;
        }
        hu8 hu8Var = this.a;
        hu8 hu8Var2 = qm8.B(hu8Var) ? hu8Var : null;
        if (b15Var == null || b15Var.g() <= 1) {
            return false;
        }
        return hu8Var == null || (hu8Var2 != null && hu8Var2.i());
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        ju8 ju8Var = this.h;
        boolean z = ju8Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(eve.q1(f5, ju8Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != ju8Var.j || this.f != max) {
            this.e = ju8Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, eve.q1(0.8f, ju8Var.j), ju8Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, op1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final o15 k() {
        b15 b15Var = this.h.b;
        if (b15Var == null) {
            b15Var = null;
        }
        hu8 hu8Var = this.a;
        hu8 hu8Var2 = qm8.B(hu8Var) ? hu8Var : null;
        return (hu8Var2 == null || b15Var.g() < hu8Var2.g()) ? b15Var : hu8Var2;
    }

    @Override // an0
    public final void c(zm0 zm0Var) {
    }
}
