// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t29 implements v65, jn0, e65 {
    public final s29 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ u29 h;

    public t29(u29 u29Var, s29 s29Var) {
        this.h = u29Var;
        this.a = s29Var;
    }

    @Override // e65
    public final int a() {
        return j().a();
    }

    @Override // jn0
    public final in0 b() {
        return new in0(this, this, this);
    }

    @Override // e65
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        u29 u29Var = this.h;
        s29 s29Var = this.a;
        float f4 = s29Var != null ? u29Var.m : 0.0f;
        if (f4 < 1.0f) {
            r55 r55Var = u29Var.b;
            if (r55Var == null) {
                r55Var = null;
            }
            r55Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - u29Var.l;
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
            (nu8.B(s29Var) ? s29Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // e65
    public final int e() {
        return j().e();
    }

    @Override // e65
    public final int f() {
        return j().f();
    }

    @Override // e65
    public final boolean h() {
        r55 r55Var = this.h.b;
        if (r55Var == null) {
            r55Var = null;
        }
        s29 s29Var = this.a;
        s29 s29Var2 = nu8.B(s29Var) ? s29Var : null;
        if (r55Var == null || r55Var.e() <= 1) {
            return false;
        }
        return s29Var == null || (s29Var2 != null && s29Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        u29 u29Var = this.h;
        boolean z = u29Var.k;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(yle.q1(f5, u29Var.j));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != u29Var.j || this.f != max) {
            this.e = u29Var.j;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, yle.q1(0.8f, u29Var.j), u29Var.j, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, oq1.x(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final e65 j() {
        r55 r55Var = this.h.b;
        if (r55Var == null) {
            r55Var = null;
        }
        s29 s29Var = this.a;
        s29 s29Var2 = nu8.B(s29Var) ? s29Var : null;
        return (s29Var2 == null || r55Var.e() < s29Var2.e()) ? r55Var : s29Var2;
    }

    @Override // v65
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        s29 s29Var = this.a;
        u29 u29Var = this.h;
        float f5 = s29Var != null ? u29Var.m : 0.0f;
        if (f5 < 1.0f) {
            if (u29Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = u29Var.l;
                if (f6 > 0.0f) {
                    int q1 = yle.q1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(q1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                u29Var.b.n(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - u29Var.l;
            if (f7 > 0.0f) {
                i(canvas, f, f2, f3, f4, f7, 0.0f);
            }
        }
        if (f5 > 0.0f) {
            if (f5 < 1.0f) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            this.a.n(f, f2, f3, f4, canvas);
            if (f5 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // jn0
    public final void c(in0 in0Var) {
    }
}
