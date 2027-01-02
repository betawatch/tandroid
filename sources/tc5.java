// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tc5 extends View implements xue {
    public ub5 H;
    public ub5 I;
    public int J;
    public float K;
    public final /* synthetic */ uc5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final md0 c;
    public final yl0 d;
    public final yl0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final ub5[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc5(uc5 uc5Var, Context context) {
        super(context);
        this.L = uc5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new md0((ave) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ub5[3];
        this.J = -1;
        this.K = 1.0f;
        yl0 yl0Var = new yl0(9);
        this.d = yl0Var;
        yl0 yl0Var2 = new yl0(12);
        this.e = yl0Var2;
        yl0Var.a = pm.M(76.0f);
        yl0Var.b = pm.M(92.0f);
        yl0Var.b();
        yl0Var2.a = pm.M(80.0f);
        yl0Var2.b = pm.M(95.0f);
        yl0Var2.b();
        paint.setColor(im2.f(0.0f, eve.v0(null, eve.Yg, false), eve.v0(null, eve.Zg, false)));
        paint.setAlpha(jq7.m1);
        paint2.setColor(im2.p(-16777216, jq7.K1));
    }

    public final void a(boolean z) {
        pwb pwbVar;
        rd5 rd5Var = this.L.q0;
        int i = (rd5Var.k || !((pwbVar = rd5Var.h) == null || !pwbVar.muted || pwbVar.can_self_unmute)) ? 2 : rd5Var.e ? 1 : 0;
        if (i == this.J) {
            return;
        }
        this.J = i;
        ub5[] ub5VarArr = this.y;
        if (ub5VarArr[i] == null) {
            ub5VarArr[i] = new ub5(i);
            int i2 = this.J;
            if (i2 == 2) {
                ub5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{eve.v0(null, eve.Rh, false), eve.v0(null, eve.Th, false), eve.v0(null, eve.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ub5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{eve.v0(null, eve.oh, false), eve.v0(null, eve.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ub5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{eve.v0(null, eve.sh, false), eve.v0(null, eve.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ub5 ub5Var = ub5VarArr[this.J];
        ub5 ub5Var2 = this.H;
        if (ub5Var != ub5Var2) {
            this.I = ub5Var2;
            this.H = ub5Var;
            if (ub5Var2 == null || !z) {
                this.K = 1.0f;
                this.I = null;
            } else {
                this.K = 0.0f;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ub5 ub5Var;
        float f;
        ub5 ub5Var2;
        super.onDraw(canvas);
        RectF rectF = pm.P;
        qc5 qc5Var = this.L.a;
        rectF.set(qc5Var.getX() + qc5Var.S, qc5Var.getY() + qc5Var.R, (qc5Var.getX() + qc5Var.getMeasuredWidth()) - qc5Var.S, qc5Var.getY() + qc5Var.getMeasuredHeight() + qc5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, f3, width, height);
        imageReceiver.o0((int) qc5Var.b);
        imageReceiver.g(canvas);
        float f4 = qc5Var.b;
        canvas.drawRoundRect(rectF, f4, f4, this.h);
        float f5 = this.r;
        float f6 = this.n;
        if (f5 != f6) {
            float f7 = this.s;
            float f8 = (16.0f * f7) + f6;
            this.n = f8;
            if (f7 > 0.0f) {
                if (f8 > f5) {
                    this.n = f5;
                }
                f5 = f8;
            } else {
                if (f8 < f5) {
                    this.n = f5;
                }
                f5 = f8;
            }
        } else {
            f5 = f6;
        }
        float f9 = this.K;
        if (f9 != 1.0f) {
            if (this.I != null) {
                f9 += 0.07272727f;
                this.K = f9;
            }
            if (f9 >= 1.0f) {
                this.K = 1.0f;
                this.I = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        ub5 ub5Var3 = this.H;
        if (ub5Var3 != null) {
            ub5Var3.b((int) (this.x - pm.M(100.0f)), (int) (this.w - pm.M(100.0f)), pm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        yl0 yl0Var = this.e;
        yl0Var.e(f11, 1.0f);
        float f12 = this.n;
        yl0 yl0Var2 = this.d;
        yl0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i != 0 || (ub5Var2 = this.I) == null) {
                if (i == 1 && (ub5Var = this.H) != null) {
                    paint.setShader(ub5Var.g);
                    f = this.K;
                }
            } else {
                paint.setShader(ub5Var2.g);
                f = 1.0f - this.K;
            }
            paint.setAlpha((int) (f * 76.0f));
            yl0Var.a(this.w, this.x, canvas, paint);
            yl0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.g(canvas);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = pm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        this.x = (getMeasuredHeight() >> 1) + (vb5.t5 ? 0.0f : (-getMeasuredHeight()) * 0.12f);
        float f = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0((int) f);
        imageReceiver.g0(this.w - f, this.x - f, M, M);
    }

    @Override // xue
    public final void updateColors() {
        try {
            this.f.setColor(im2.f(0.0f, eve.v0(null, eve.Yg, false), eve.v0(null, eve.Zg, false)));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
