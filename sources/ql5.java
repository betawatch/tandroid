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
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ql5 extends View implements c6c {
    public qk5 H;
    public qk5 I;
    public int J;
    public float K;
    public final /* synthetic */ rl5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final ld0 c;
    public final gm0 d;
    public final gm0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final qk5[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql5(rl5 rl5Var, Context context) {
        super(context);
        this.L = rl5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new ld0((f6c) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new qk5[3];
        this.J = -1;
        this.K = 1.0f;
        gm0 gm0Var = new gm0(9);
        this.d = gm0Var;
        gm0 gm0Var2 = new gm0(12);
        this.e = gm0Var2;
        gm0Var.a = cm.M(76.0f);
        gm0Var.b = cm.M(92.0f);
        gm0Var.b();
        gm0Var2.a = cm.M(80.0f);
        gm0Var2.b = cm.M(95.0f);
        gm0Var2.b();
        paint.setColor(lq2.f(0.0f, j6c.v0(null, j6c.Yg, false), j6c.v0(null, j6c.Zg, false)));
        paint.setAlpha(v18.m1);
        paint2.setColor(lq2.o(-16777216, v18.K1));
    }

    public final void a(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        xm5 xm5Var = this.L.q0;
        int i = (xm5Var.k || !((groupCallParticipant = xm5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) ? 2 : xm5Var.e ? 1 : 0;
        if (i == this.J) {
            return;
        }
        this.J = i;
        qk5[] qk5VarArr = this.y;
        if (qk5VarArr[i] == null) {
            qk5VarArr[i] = new qk5(i);
            int i2 = this.J;
            if (i2 == 2) {
                qk5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{j6c.v0(null, j6c.Rh, false), j6c.v0(null, j6c.Th, false), j6c.v0(null, j6c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                qk5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{j6c.v0(null, j6c.oh, false), j6c.v0(null, j6c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                qk5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{j6c.v0(null, j6c.sh, false), j6c.v0(null, j6c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        qk5 qk5Var = qk5VarArr[this.J];
        qk5 qk5Var2 = this.H;
        if (qk5Var != qk5Var2) {
            this.I = qk5Var2;
            this.H = qk5Var;
            if (qk5Var2 == null || !z) {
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
        qk5 qk5Var;
        float f;
        qk5 qk5Var2;
        super.onDraw(canvas);
        RectF rectF = cm.P;
        nl5 nl5Var = this.L.a;
        rectF.set(nl5Var.getX() + nl5Var.S, nl5Var.getY() + nl5Var.R, (nl5Var.getX() + nl5Var.getMeasuredWidth()) - nl5Var.S, nl5Var.getY() + nl5Var.getMeasuredHeight() + nl5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, f3, width, height);
        imageReceiver.p0((int) nl5Var.b);
        imageReceiver.g(canvas);
        float f4 = nl5Var.b;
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
        qk5 qk5Var3 = this.H;
        if (qk5Var3 != null) {
            qk5Var3.b((int) (this.x - cm.M(100.0f)), (int) (this.w - cm.M(100.0f)), cm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        gm0 gm0Var = this.e;
        gm0Var.e(f11, 1.0f);
        float f12 = this.n;
        gm0 gm0Var2 = this.d;
        gm0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i != 0 || (qk5Var2 = this.I) == null) {
                if (i == 1 && (qk5Var = this.H) != null) {
                    paint.setShader(qk5Var.g);
                    f = this.K;
                }
            } else {
                paint.setShader(qk5Var2.g);
                f = 1.0f - this.K;
            }
            paint.setAlpha((int) (f * 76.0f));
            gm0Var.a(this.w, this.x, canvas, paint);
            gm0Var2.a(this.w, this.x, canvas, paint);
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
        float M = cm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        this.x = (getMeasuredHeight() >> 1) + (rk5.t5 ? 0.0f : (-getMeasuredHeight()) * 0.12f);
        float f = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.p0((int) f);
        imageReceiver.h0(this.w - f, this.x - f, M, M);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            this.f.setColor(lq2.f(0.0f, j6c.v0(null, j6c.Yg, false), j6c.v0(null, j6c.Zg, false)));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
