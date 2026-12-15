// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class v19 implements e55, sm0, n45 {
    public final u19 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ w19 h;

    public v19(w19 w19Var, u19 u19Var) {
        this.h = w19Var;
        this.a = u19Var;
    }

    @Override // e55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        u19 u19Var = this.a;
        w19 w19Var = this.h;
        float f5 = u19Var != null ? w19Var.n : 0.0f;
        if (f5 < 1.0f) {
            if (w19Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = w19Var.m;
                if (f6 > 0.0f) {
                    int p1 = eyb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                w19Var.b.J(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - w19Var.m;
            if (f7 > 0.0f) {
                h(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.J(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // n45
    public final int a() {
        return i().a();
    }

    @Override // sm0
    public final rm0 b() {
        return new rm0(this, this, this);
    }

    @Override // n45
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        w19 w19Var = this.h;
        u19 u19Var = this.a;
        float f4 = u19Var != null ? w19Var.n : 0.0f;
        if (f4 < 1.0f) {
            a45 a45Var = w19Var.b;
            if (a45Var == null) {
                a45Var = null;
            }
            a45Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - w19Var.m;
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
            (dt8.B(u19Var) ? u19Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // n45
    public final int e() {
        return i().e();
    }

    @Override // n45
    public final int f() {
        return i().f();
    }

    @Override // n45
    public final boolean g() {
        a45 a45Var = this.h.b;
        if (a45Var == null) {
            a45Var = null;
        }
        u19 u19Var = this.a;
        u19 u19Var2 = dt8.B(u19Var) ? u19Var : null;
        if (a45Var == null || a45Var.e() <= 1) {
            return false;
        }
        return u19Var == null || (u19Var2 != null && u19Var2.g());
    }

    public final void h(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        w19 w19Var = this.h;
        boolean z = w19Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(eyb.p1(f5, w19Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        if (w19Var.l != null) {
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
            w19Var.l.J(f9, f10, f8, f7, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
                return;
            }
            return;
        }
        float f13 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f13);
        if (this.d == null || this.e != w19Var.j || this.f != max) {
            this.e = w19Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, eyb.p1(0.8f, w19Var.j), w19Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (f5 * 255.0f));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f13 / 2.0f) + f6, ds1.y(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final n45 i() {
        a45 a45Var = this.h.b;
        if (a45Var == null) {
            a45Var = null;
        }
        u19 u19Var = this.a;
        u19 u19Var2 = dt8.B(u19Var) ? u19Var : null;
        return (u19Var2 == null || a45Var.e() < u19Var2.e()) ? a45Var : u19Var2;
    }

    @Override // sm0
    public final void c(rm0 rm0Var) {
    }
}
