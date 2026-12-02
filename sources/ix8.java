// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ix8 implements b25, vl0, k15 {
    public final hx8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ jx8 h;

    public ix8(jx8 jx8Var, hx8 hx8Var) {
        this.h = jx8Var;
        this.a = hx8Var;
    }

    @Override // k15
    public final int a() {
        return j().a();
    }

    @Override // vl0
    public final ul0 b() {
        return new ul0(this, this, this);
    }

    @Override // k15
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        jx8 jx8Var = this.h;
        hx8 hx8Var = this.a;
        float f4 = hx8Var != null ? jx8Var.l : 0.0f;
        if (f4 < 1.0f) {
            w05 w05Var = jx8Var.b;
            if (w05Var == null) {
                w05Var = null;
            }
            w05Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - jx8Var.k;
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
            (zo8.A(hx8Var) ? hx8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // b25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        hx8 hx8Var = this.a;
        jx8 jx8Var = this.h;
        float f5 = hx8Var != null ? jx8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (jx8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = jx8Var.k;
                if (f6 > 0.0f) {
                    int p1 = etb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                jx8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - jx8Var.k;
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

    @Override // k15
    public final int f() {
        return j().f();
    }

    @Override // k15
    public final int g() {
        return j().g();
    }

    @Override // k15
    public final boolean h() {
        w05 w05Var = this.h.b;
        if (w05Var == null) {
            w05Var = null;
        }
        hx8 hx8Var = this.a;
        hx8 hx8Var2 = zo8.A(hx8Var) ? hx8Var : null;
        if (w05Var == null || w05Var.f() <= 1) {
            return false;
        }
        return hx8Var == null || (hx8Var2 != null && hx8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        jx8 jx8Var = this.h;
        boolean z = jx8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(etb.p1(f5, jx8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != jx8Var.i || this.f != max) {
            this.e = jx8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, etb.p1(0.8f, jx8Var.i), jx8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, pp1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final k15 j() {
        w05 w05Var = this.h.b;
        if (w05Var == null) {
            w05Var = null;
        }
        hx8 hx8Var = this.a;
        hx8 hx8Var2 = zo8.A(hx8Var) ? hx8Var : null;
        return (hx8Var2 == null || w05Var.f() < hx8Var2.f()) ? w05Var : hx8Var2;
    }

    @Override // vl0
    public final void c(ul0 ul0Var) {
    }
}
