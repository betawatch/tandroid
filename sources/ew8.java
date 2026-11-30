// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ew8 implements e15, kl0, o05 {
    public final dw8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ fw8 h;

    public ew8(fw8 fw8Var, dw8 dw8Var) {
        this.h = fw8Var;
        this.a = dw8Var;
    }

    @Override // o05
    public final int a() {
        return j().a();
    }

    @Override // kl0
    public final jl0 b() {
        return new jl0(this, this, this);
    }

    @Override // o05
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        fw8 fw8Var = this.h;
        dw8 dw8Var = this.a;
        float f4 = dw8Var != null ? fw8Var.l : 0.0f;
        if (f4 < 1.0f) {
            a05 a05Var = fw8Var.b;
            if (a05Var == null) {
                a05Var = null;
            }
            a05Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - fw8Var.k;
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
            (tn8.A(dw8Var) ? dw8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // e15
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        dw8 dw8Var = this.a;
        fw8 fw8Var = this.h;
        float f5 = dw8Var != null ? fw8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (fw8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = fw8Var.k;
                if (f6 > 0.0f) {
                    int p1 = xrb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                fw8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - fw8Var.k;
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

    @Override // o05
    public final int f() {
        return j().f();
    }

    @Override // o05
    public final int g() {
        return j().g();
    }

    @Override // o05
    public final boolean h() {
        a05 a05Var = this.h.b;
        if (a05Var == null) {
            a05Var = null;
        }
        dw8 dw8Var = this.a;
        dw8 dw8Var2 = tn8.A(dw8Var) ? dw8Var : null;
        if (a05Var == null || a05Var.f() <= 1) {
            return false;
        }
        return dw8Var == null || (dw8Var2 != null && dw8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        fw8 fw8Var = this.h;
        boolean z = fw8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(xrb.p1(f5, fw8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != fw8Var.i || this.f != max) {
            this.e = fw8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, xrb.p1(0.8f, fw8Var.i), fw8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, dp1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final o05 j() {
        a05 a05Var = this.h.b;
        if (a05Var == null) {
            a05Var = null;
        }
        dw8 dw8Var = this.a;
        dw8 dw8Var2 = tn8.A(dw8Var) ? dw8Var : null;
        return (dw8Var2 == null || a05Var.f() < dw8Var2.f()) ? a05Var : dw8Var2;
    }

    @Override // kl0
    public final void c(jl0 jl0Var) {
    }
}
