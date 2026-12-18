// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p89 implements t95, in0, c95 {
    public final o89 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ q89 h;

    public p89(q89 q89Var, o89 o89Var) {
        this.h = q89Var;
        this.a = o89Var;
    }

    @Override // c95
    public final int a() {
        return i().a();
    }

    @Override // in0
    public final hn0 b() {
        return new hn0(this, this, this);
    }

    @Override // c95
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        q89 q89Var = this.h;
        o89 o89Var = this.a;
        float f4 = o89Var != null ? q89Var.n : 0.0f;
        if (f4 < 1.0f) {
            p85 p85Var = q89Var.b;
            if (p85Var == null) {
                p85Var = null;
            }
            p85Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - q89Var.m;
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
            (wz8.B(o89Var) ? o89Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // c95
    public final int e() {
        return i().e();
    }

    @Override // c95
    public final int f() {
        return i().f();
    }

    @Override // c95
    public final boolean g() {
        p85 p85Var = this.h.b;
        if (p85Var == null) {
            p85Var = null;
        }
        o89 o89Var = this.a;
        o89 o89Var2 = wz8.B(o89Var) ? o89Var : null;
        if (p85Var == null || p85Var.e() <= 1) {
            return false;
        }
        return o89Var == null || (o89Var2 != null && o89Var2.g());
    }

    public final void h(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        q89 q89Var = this.h;
        boolean z = q89Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(j6c.p1(f5, q89Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        if (q89Var.l != null) {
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
            q89Var.l.t(f9, f10, f8, f7, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
                return;
            }
            return;
        }
        float f13 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f13);
        if (this.d == null || this.e != q89Var.j || this.f != max) {
            this.e = q89Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, j6c.p1(0.8f, q89Var.j), q89Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f13 / 2.0f) + f6, fr1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final c95 i() {
        p85 p85Var = this.h.b;
        if (p85Var == null) {
            p85Var = null;
        }
        o89 o89Var = this.a;
        o89 o89Var2 = wz8.B(o89Var) ? o89Var : null;
        return (o89Var2 == null || p85Var.e() < o89Var2.e()) ? p85Var : o89Var2;
    }

    @Override // t95
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        o89 o89Var = this.a;
        q89 q89Var = this.h;
        float f5 = o89Var != null ? q89Var.n : 0.0f;
        if (f5 < 1.0f) {
            if (q89Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = q89Var.m;
                if (f6 > 0.0f) {
                    int p1 = j6c.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                q89Var.b.t(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - q89Var.m;
            if (f7 > 0.0f) {
                h(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.t(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // in0
    public final void c(hn0 hn0Var) {
    }
}
