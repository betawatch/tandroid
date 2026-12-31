// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qx8 implements b45, dn0, k35 {
    public final px8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ rx8 h;

    public qx8(rx8 rx8Var, px8 px8Var) {
        this.h = rx8Var;
        this.a = px8Var;
    }

    @Override // k35
    public final int a() {
        return k().a();
    }

    @Override // dn0
    public final cn0 b() {
        return new cn0(this, this, this);
    }

    @Override // k35
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        rx8 rx8Var = this.h;
        px8 px8Var = this.a;
        float f4 = px8Var != null ? rx8Var.m : 0.0f;
        if (f4 < 1.0f) {
            x25 x25Var = rx8Var.b;
            if (x25Var == null) {
                x25Var = null;
            }
            x25Var.e(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - rx8Var.l;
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
            (qp8.B(px8Var) ? px8Var : null).e(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // b45
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        px8 px8Var = this.a;
        rx8 rx8Var = this.h;
        float f5 = px8Var != null ? rx8Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (rx8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = rx8Var.l;
                if (f6 > 0.0f) {
                    int q1 = ave.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                rx8Var.b.f(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - rx8Var.l;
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

    @Override // k35
    public final int g() {
        return k().g();
    }

    @Override // k35
    public final int h() {
        return k().h();
    }

    @Override // k35
    public final boolean i() {
        x25 x25Var = this.h.b;
        if (x25Var == null) {
            x25Var = null;
        }
        px8 px8Var = this.a;
        px8 px8Var2 = qp8.B(px8Var) ? px8Var : null;
        if (x25Var == null || x25Var.g() <= 1) {
            return false;
        }
        return px8Var == null || (px8Var2 != null && px8Var2.i());
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        rx8 rx8Var = this.h;
        boolean z = rx8Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(ave.q1(f5, rx8Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != rx8Var.j || this.f != max) {
            this.e = rx8Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, ave.q1(0.8f, rx8Var.j), rx8Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, vp1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final k35 k() {
        x25 x25Var = this.h.b;
        if (x25Var == null) {
            x25Var = null;
        }
        px8 px8Var = this.a;
        px8 px8Var2 = qp8.B(px8Var) ? px8Var : null;
        return (px8Var2 == null || x25Var.g() < px8Var2.g()) ? x25Var : px8Var2;
    }

    @Override // dn0
    public final void c(cn0 cn0Var) {
    }
}
