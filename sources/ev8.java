// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ev8 implements f15, km0, p05 {
    public final dv8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ fv8 h;

    public ev8(fv8 fv8Var, dv8 dv8Var) {
        this.h = fv8Var;
        this.a = dv8Var;
    }

    @Override // p05
    public final int a() {
        return j().a();
    }

    @Override // km0
    public final jm0 b() {
        return new jm0(this, this, this);
    }

    @Override // p05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        fv8 fv8Var = this.h;
        dv8 dv8Var = this.a;
        float f4 = dv8Var != null ? fv8Var.l : 0.0f;
        if (f4 < 1.0f) {
            b05 b05Var = fv8Var.b;
            if (b05Var == null) {
                b05Var = null;
            }
            b05Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - fv8Var.k;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f3 = f;
                canvas2.translate(-f3, -f2);
                i(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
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
            (um8.A(dv8Var) ? dv8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // f15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        dv8 dv8Var = this.a;
        fv8 fv8Var = this.h;
        float f5 = dv8Var != null ? fv8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (fv8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = fv8Var.k;
                if (f6 > 0.0f) {
                    int p1 = brb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                fv8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - fv8Var.k;
            if (f7 > 0.0f) {
                i(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.e(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // p05
    public final int f() {
        return j().f();
    }

    @Override // p05
    public final int g() {
        return j().g();
    }

    @Override // p05
    public final boolean h() {
        b05 b05Var = this.h.b;
        if (b05Var == null) {
            b05Var = null;
        }
        dv8 dv8Var = this.a;
        dv8 dv8Var2 = um8.A(dv8Var) ? dv8Var : null;
        if (b05Var == null || b05Var.f() <= 1) {
            return false;
        }
        return dv8Var == null || (dv8Var2 != null && dv8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        fv8 fv8Var = this.h;
        boolean z = fv8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(brb.p1(f5, fv8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != fv8Var.i || this.f != max) {
            this.e = fv8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, brb.p1(0.8f, fv8Var.i), fv8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, bq1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final p05 j() {
        b05 b05Var = this.h.b;
        if (b05Var == null) {
            b05Var = null;
        }
        dv8 dv8Var = this.a;
        dv8 dv8Var2 = um8.A(dv8Var) ? dv8Var : null;
        return (dv8Var2 == null || b05Var.f() < dv8Var2.f()) ? b05Var : dv8Var2;
    }

    @Override // km0
    public final void c(jm0 jm0Var) {
    }
}
