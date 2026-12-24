// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class aa9 implements cb5, jo0, la5 {
    public final z99 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ ba9 h;

    public aa9(ba9 ba9Var, z99 z99Var) {
        this.h = ba9Var;
        this.a = z99Var;
    }

    @Override // la5
    public final int a() {
        return k().a();
    }

    @Override // jo0
    public final io0 b() {
        return new io0(this, this, this);
    }

    @Override // la5
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        ba9 ba9Var = this.h;
        z99 z99Var = this.a;
        float f4 = z99Var != null ? ba9Var.m : 0.0f;
        if (f4 < 1.0f) {
            y95 y95Var = ba9Var.b;
            if (y95Var == null) {
                y95Var = null;
            }
            y95Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - ba9Var.l;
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
            (j19.B(z99Var) ? z99Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // la5
    public final int e() {
        return k().e();
    }

    @Override // la5
    public final int g() {
        return k().g();
    }

    @Override // cb5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        z99 z99Var = this.a;
        ba9 ba9Var = this.h;
        float f5 = z99Var != null ? ba9Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (ba9Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = ba9Var.l;
                if (f6 > 0.0f) {
                    int q1 = l8c.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                ba9Var.b.h(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - ba9Var.l;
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

    @Override // la5
    public final boolean i() {
        y95 y95Var = this.h.b;
        if (y95Var == null) {
            y95Var = null;
        }
        z99 z99Var = this.a;
        z99 z99Var2 = j19.B(z99Var) ? z99Var : null;
        if (y95Var == null || y95Var.e() <= 1) {
            return false;
        }
        return z99Var == null || (z99Var2 != null && z99Var2.i());
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        ba9 ba9Var = this.h;
        boolean z = ba9Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(l8c.q1(f5, ba9Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != ba9Var.j || this.f != max) {
            this.e = ba9Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, l8c.q1(0.8f, ba9Var.j), ba9Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, ds1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final la5 k() {
        y95 y95Var = this.h.b;
        if (y95Var == null) {
            y95Var = null;
        }
        z99 z99Var = this.a;
        z99 z99Var2 = j19.B(z99Var) ? z99Var : null;
        return (z99Var2 == null || y95Var.e() < z99Var2.e()) ? y95Var : z99Var2;
    }

    @Override // jo0
    public final void c(io0 io0Var) {
    }
}
