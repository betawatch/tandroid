// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hz8 implements f35, im0, o25 {
    public final gz8 a;
    public final Paint b = new Paint(1);
    public final Paint c = new Paint();
    public RadialGradient d;
    public int e;
    public float f;
    public final /* synthetic */ iz8 h;

    public hz8(iz8 iz8Var, gz8 gz8Var) {
        this.h = iz8Var;
        this.a = gz8Var;
    }

    @Override // o25
    public final int a() {
        return j().a();
    }

    @Override // im0
    public final hm0 b() {
        return new hm0(this, this, this);
    }

    @Override // o25
    public final void d(float f, float f2, int i, Canvas canvas, RectF rectF) {
        float f3;
        int i2;
        Canvas canvas2;
        RectF rectF2;
        iz8 iz8Var = this.h;
        gz8 gz8Var = this.a;
        float f4 = gz8Var != null ? iz8Var.l : 0.0f;
        if (f4 < 1.0f) {
            a25 a25Var = iz8Var.b;
            if (a25Var == null) {
                a25Var = null;
            }
            a25Var.d(f, f2, i, canvas, rectF);
            i2 = i;
            canvas2 = canvas;
            rectF2 = rectF;
            float f5 = 1.0f - iz8Var.k;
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
            (xq8.A(gz8Var) ? gz8Var : null).d(f3, f2, i2, canvas2, rectF2);
            if (f4 < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // f35
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        gz8 gz8Var = this.a;
        iz8 iz8Var = this.h;
        float f5 = gz8Var != null ? iz8Var.l : 0.0f;
        if (f5 < 1.0f) {
            if (iz8Var.b == null || !canvas.isHardwareAccelerated()) {
                float f6 = iz8Var.k;
                if (f6 > 0.0f) {
                    int p1 = lvb.p1(f6 * 0.5f, -16777216);
                    Paint paint = this.c;
                    paint.setColor(p1);
                    canvas.drawRect(f, f2, f3, f4, paint);
                }
            } else {
                iz8Var.b.e(f, f2, f3, f4, canvas);
            }
            float f7 = 1.0f - iz8Var.k;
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

    @Override // o25
    public final int f() {
        return j().f();
    }

    @Override // o25
    public final int g() {
        return j().g();
    }

    @Override // o25
    public final boolean h() {
        a25 a25Var = this.h.b;
        if (a25Var == null) {
            a25Var = null;
        }
        gz8 gz8Var = this.a;
        gz8 gz8Var2 = xq8.A(gz8Var) ? gz8Var : null;
        if (a25Var == null || a25Var.f() <= 1) {
            return false;
        }
        return gz8Var == null || (gz8Var2 != null && gz8Var2.h());
    }

    public final void i(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6) {
        iz8 iz8Var = this.h;
        boolean z = iz8Var.j;
        Paint paint = this.b;
        if (!z) {
            paint.setShader(null);
            paint.setColor(lvb.p1(f5, iz8Var.i));
            canvas.drawRect(f - f6, f2 - f6, f3 + f6, f4 + f6, paint);
            return;
        }
        float f7 = f3 - f;
        float max = Math.max(1.0f, 0.65f * f7);
        if (this.d == null || this.e != iz8Var.i || this.f != max) {
            this.e = iz8Var.i;
            this.f = max;
            this.d = new RadialGradient(0.0f, 0.0f, max, lvb.p1(0.8f, iz8Var.i), iz8Var.i, Shader.TileMode.CLAMP);
        }
        canvas.save();
        canvas.translate((f + f3) / 2.0f, (f2 + f4) / 2.0f);
        paint.setShader(this.d);
        paint.setColor(-16777216);
        paint.setAlpha((int) (255.0f * f5));
        canvas.drawRect(((f - f3) / 2.0f) - f6, ((f2 - f4) / 2.0f) - f6, (f7 / 2.0f) + f6, cq1.y(f4, f2, 2.0f, f6), paint);
        canvas.restore();
    }

    public final o25 j() {
        a25 a25Var = this.h.b;
        if (a25Var == null) {
            a25Var = null;
        }
        gz8 gz8Var = this.a;
        gz8 gz8Var2 = xq8.A(gz8Var) ? gz8Var : null;
        return (gz8Var2 == null || a25Var.f() < gz8Var2.f()) ? a25Var : gz8Var2;
    }

    @Override // im0
    public final void c(hm0 hm0Var) {
    }
}
