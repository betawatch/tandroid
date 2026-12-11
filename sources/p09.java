// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p09 implements q45, sm0, z35 {
    public final o09 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ q09 h;

    public p09(q09 q09Var, o09 o09Var) {
        this.h = q09Var;
        this.a = o09Var;
    }

    @Override // q45
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        o09 o09Var = this.a;
        q09 q09Var = this.h;
        float f5 = o09Var != null ? q09Var.n : 0.0f;
        if (f5 < 1.0f) {
            if (q09Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = q09Var.m;
                if (f6 > 0.0f) {
                    int r1 = jwb.r1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(r1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                q09Var.b.P(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - q09Var.m;
            if (f7 > 0.0f) {
                h(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.P(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // z35
    public final int a() {
        return i().a();
    }

    @Override // sm0
    public final rm0 b() {
        return new rm0(this, this, this);
    }

    @Override // z35
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        q09 q09Var = this.h;
        o09 o09Var = this.a;
        float f4 = o09Var != null ? q09Var.n : 0.0f;
        if (f4 < 1.0f) {
            l35 l35Var = q09Var.b;
            if (l35Var == null) {
                l35Var = null;
            }
            l35Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - q09Var.m;
            if (f5 > 0.0f) {
                canvas2.save();
                float f6 = 1.0f / i2;
                canvas2.scale(f6, f6);
                f3 = f;
                canvas2.translate(-f3, -f2);
                h(canvas2, rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, f5, i2 << 1);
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
            (zr8.A(o09Var) ? o09Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // z35
    public final int e() {
        return i().e();
    }

    @Override // z35
    public final int f() {
        return i().f();
    }

    @Override // z35
    public final boolean g() {
        l35 l35Var = this.h.b;
        if (l35Var == null) {
            l35Var = null;
        }
        o09 o09Var = this.a;
        o09 o09Var2 = zr8.A(o09Var) ? o09Var : null;
        if (l35Var == null || l35Var.e() <= 1) {
            return false;
        }
        return o09Var == null || (o09Var2 != null && o09Var2.g());
    }

    public final void h(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        q09 q09Var = this.h;
        boolean z = q09Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(jwb.r1(f5, q09Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        if (q09Var.l != null) {
            float f9 = f - f6;
            float f10 = f2 - f6;
            float f11 = f3 + f6;
            float f12 = f4 + f6;
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f9, f10, f11, f12, (int) (f5 * 255.0f));
                f8 = f11;
                f7 = f12;
            } else {
                f7 = f12;
                f8 = f11;
            }
            q09Var.l.P(f9, f10, f8, f7, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
                return;
            }
            return;
        }
        float f13 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f13);
        if (this.d == null || this.e != q09Var.j || this.f != max) {
            this.e = q09Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, jwb.r1(0.8f, q09Var.j), q09Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f13 / 2.0f) + f6, kq1.y(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final z35 i() {
        l35 l35Var = this.h.b;
        if (l35Var == null) {
            l35Var = null;
        }
        o09 o09Var = this.a;
        o09 o09Var2 = zr8.A(o09Var) ? o09Var : null;
        return (o09Var2 == null || l35Var.e() < o09Var2.e()) ? l35Var : o09Var2;
    }

    @Override // sm0
    public final void c(rm0 rm0Var) {
    }
}
