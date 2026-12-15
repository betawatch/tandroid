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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ug5 extends View implements vxb {
    public tf5 E;
    public tf5 F;
    public int G;
    public float H;
    public final /* synthetic */ vg5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final ad0 c;
    public final ql0 d;
    public final ql0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final tf5[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug5(vg5 vg5Var, Context context) {
        super(context);
        this.I = vg5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new ad0((yxb) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new tf5[3];
        this.G = -1;
        this.H = 1.0f;
        ql0 ql0Var = new ql0(9);
        this.d = ql0Var;
        ql0 ql0Var2 = new ql0(12);
        this.e = ql0Var2;
        ql0Var.a = bm.M(76.0f);
        ql0Var.b = bm.M(92.0f);
        ql0Var.b();
        ql0Var2.a = bm.M(80.0f);
        ql0Var2.b = bm.M(95.0f);
        ql0Var2.b();
        paint.setColor(hp2.f(0.0f, cyb.v0(null, cyb.Yg, false), cyb.v0(null, cyb.Zg, false)));
        paint.setAlpha(rv7.m1);
        paint2.setColor(hp2.o(-16777216, rv7.K1));
    }

    public final void a(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        bi5 bi5Var = this.I.n0;
        int i = (bi5Var.k || !((groupCallParticipant = bi5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) ? 2 : bi5Var.e ? 1 : 0;
        if (i == this.G) {
            return;
        }
        this.G = i;
        tf5[] tf5VarArr = this.y;
        if (tf5VarArr[i] == null) {
            tf5VarArr[i] = new tf5(i);
            int i2 = this.G;
            if (i2 == 2) {
                tf5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{cyb.v0(null, cyb.Rh, false), cyb.v0(null, cyb.Th, false), cyb.v0(null, cyb.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                tf5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{cyb.v0(null, cyb.oh, false), cyb.v0(null, cyb.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                tf5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{cyb.v0(null, cyb.sh, false), cyb.v0(null, cyb.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        tf5 tf5Var = tf5VarArr[this.G];
        tf5 tf5Var2 = this.E;
        if (tf5Var != tf5Var2) {
            this.F = tf5Var2;
            this.E = tf5Var;
            if (tf5Var2 == null || !z) {
                this.H = 1.0f;
                this.F = null;
            } else {
                this.H = 0.0f;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        tf5 tf5Var;
        float f;
        tf5 tf5Var2;
        super.onDraw(canvas);
        RectF rectF = bm.P;
        rg5 rg5Var = this.I.a;
        rectF.set(rg5Var.getX() + rg5Var.P, rg5Var.getY() + rg5Var.O, (rg5Var.getX() + rg5Var.getMeasuredWidth()) - rg5Var.P, rg5Var.getY() + rg5Var.getMeasuredHeight() + rg5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, f3, width, height);
        imageReceiver.q0((int) rg5Var.b);
        imageReceiver.h(canvas, null);
        float f4 = rg5Var.b;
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
        float f9 = this.H;
        if (f9 != 1.0f) {
            if (this.F != null) {
                f9 += 0.07272727f;
                this.H = f9;
            }
            if (f9 >= 1.0f) {
                this.H = 1.0f;
                this.F = null;
            }
        }
        float f10 = (f5 * 0.8f) + 1.0f;
        canvas.save();
        canvas.scale(f10, f10, this.w, this.x);
        tf5 tf5Var3 = this.E;
        if (tf5Var3 != null) {
            tf5Var3.b((int) (this.x - bm.M(100.0f)), (int) (this.w - bm.M(100.0f)), bm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        ql0 ql0Var = this.e;
        ql0Var.e(f11, 1.0f);
        float f12 = this.n;
        ql0 ql0Var2 = this.d;
        ql0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i != 0 || (tf5Var2 = this.F) == null) {
                if (i == 1 && (tf5Var = this.E) != null) {
                    paint.setShader(tf5Var.g);
                    f = this.H;
                }
            } else {
                paint.setShader(tf5Var2.g);
                f = 1.0f - this.H;
            }
            paint.setAlpha((int) (f * 76.0f));
            ql0Var.a(this.w, this.x, canvas, paint);
            ql0Var2.a(this.w, this.x, canvas, paint);
        }
        canvas.restore();
        float f13 = (this.n * 0.2f) + 1.0f;
        canvas.save();
        canvas.scale(f13, f13, this.w, this.x);
        this.a.h(canvas, null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        float M = bm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        this.x = (getMeasuredHeight() >> 1) + (uf5.q5 ? 0.0f : (-getMeasuredHeight()) * 0.12f);
        float f = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.q0((int) f);
        imageReceiver.i0(this.w - f, this.x - f, M, M);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.f.setColor(hp2.f(0.0f, cyb.v0(null, cyb.Yg, false), cyb.v0(null, cyb.Zg, false)));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
