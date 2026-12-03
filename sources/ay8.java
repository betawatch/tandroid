// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ay8 implements x25, im0, g25 {
    public final zx8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ by8 h;

    public ay8(by8 by8Var, zx8 zx8Var) {
        this.h = by8Var;
        this.a = zx8Var;
    }

    @Override // g25
    public final int a() {
        return j().a();
    }

    @Override // im0
    public final hm0 b() {
        return new hm0(this, this, this);
    }

    @Override // g25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        by8 by8Var = this.h;
        zx8 zx8Var = this.a;
        float f4 = zx8Var != null ? by8Var.l : 0.0f;
        if (f4 < 1.0f) {
            s15 s15Var = by8Var.b;
            if (s15Var == null) {
                s15Var = null;
            }
            s15Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - by8Var.k;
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
            (op8.A(zx8Var) ? zx8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // x25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        zx8 zx8Var = this.a;
        by8 by8Var = this.h;
        float f5 = zx8Var != null ? by8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (by8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = by8Var.k;
                if (f6 > 0.0f) {
                    int p1 = wtb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                by8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - by8Var.k;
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

    @Override // g25
    public final int f() {
        return j().f();
    }

    @Override // g25
    public final int g() {
        return j().g();
    }

    @Override // g25
    public final boolean h() {
        s15 s15Var = this.h.b;
        if (s15Var == null) {
            s15Var = null;
        }
        zx8 zx8Var = this.a;
        zx8 zx8Var2 = op8.A(zx8Var) ? zx8Var : null;
        if (s15Var == null || s15Var.f() <= 1) {
            return false;
        }
        return zx8Var == null || (zx8Var2 != null && zx8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        by8 by8Var = this.h;
        boolean z = by8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(wtb.p1(f5, by8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != by8Var.i || this.f != max) {
            this.e = by8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, wtb.p1(0.8f, by8Var.i), by8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, dq1.z(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final g25 j() {
        s15 s15Var = this.h.b;
        if (s15Var == null) {
            s15Var = null;
        }
        zx8 zx8Var = this.a;
        zx8 zx8Var2 = op8.A(zx8Var) ? zx8Var : null;
        return (zx8Var2 == null || s15Var.f() < zx8Var2.f()) ? s15Var : zx8Var2;
    }

    @Override // im0
    public final void c(hm0 hm0Var) {
    }
}
