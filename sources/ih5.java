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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ih5 extends View implements h0c {
    public ig5 E;
    public ig5 F;
    public int G;
    public float H;
    public final /* synthetic */ jh5 I;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final ad0 c;
    public final pl0 d;
    public final pl0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final ig5[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih5(jh5 jh5Var, Context context) {
        super(context);
        this.I = jh5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new ad0((k0c) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ig5[3];
        this.G = -1;
        this.H = 1.0f;
        pl0 pl0Var = new pl0(9);
        this.d = pl0Var;
        pl0 pl0Var2 = new pl0(12);
        this.e = pl0Var2;
        pl0Var.a = bm.M(76.0f);
        pl0Var.b = bm.M(92.0f);
        pl0Var.b();
        pl0Var2.a = bm.M(80.0f);
        pl0Var2.b = bm.M(95.0f);
        pl0Var2.b();
        paint.setColor(fp2.f(0.0f, p0c.v0(null, p0c.Yg, false), p0c.v0(null, p0c.Zg, false)));
        paint.setAlpha(xw7.m1);
        paint2.setColor(fp2.p(-16777216, xw7.K1));
    }

    public final void a(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        pi5 pi5Var = this.I.n0;
        int i = (pi5Var.k || !((groupCallParticipant = pi5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) ? 2 : pi5Var.e ? 1 : 0;
        if (i == this.G) {
            return;
        }
        this.G = i;
        ig5[] ig5VarArr = this.y;
        if (ig5VarArr[i] == null) {
            ig5VarArr[i] = new ig5(i);
            int i2 = this.G;
            if (i2 == 2) {
                ig5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{p0c.v0(null, p0c.Rh, false), p0c.v0(null, p0c.Th, false), p0c.v0(null, p0c.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ig5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{p0c.v0(null, p0c.oh, false), p0c.v0(null, p0c.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ig5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{p0c.v0(null, p0c.sh, false), p0c.v0(null, p0c.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ig5 ig5Var = ig5VarArr[this.G];
        ig5 ig5Var2 = this.E;
        if (ig5Var != ig5Var2) {
            this.F = ig5Var2;
            this.E = ig5Var;
            if (ig5Var2 == null || !z) {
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
        ig5 ig5Var;
        float f;
        ig5 ig5Var2;
        super.onDraw(canvas);
        RectF rectF = bm.P;
        fh5 fh5Var = this.I.a;
        rectF.set(fh5Var.getX() + fh5Var.P, fh5Var.getY() + fh5Var.O, (fh5Var.getX() + fh5Var.getMeasuredWidth()) - fh5Var.P, fh5Var.getY() + fh5Var.getMeasuredHeight() + fh5Var.O);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, f3, width, height);
        imageReceiver.o0((int) fh5Var.b);
        imageReceiver.g(canvas);
        float f4 = fh5Var.b;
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
        ig5 ig5Var3 = this.E;
        if (ig5Var3 != null) {
            ig5Var3.b((int) (this.x - bm.M(100.0f)), (int) (this.w - bm.M(100.0f)), bm.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        pl0 pl0Var = this.e;
        pl0Var.e(f11, 1.0f);
        float f12 = this.n;
        pl0 pl0Var2 = this.d;
        pl0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i != 0 || (ig5Var2 = this.F) == null) {
                if (i == 1 && (ig5Var = this.E) != null) {
                    paint.setShader(ig5Var.g);
                    f = this.H;
                }
            } else {
                paint.setShader(ig5Var2.g);
                f = 1.0f - this.H;
            }
            paint.setAlpha((int) (f * 76.0f));
            pl0Var.a(this.w, this.x, canvas, paint);
            pl0Var2.a(this.w, this.x, canvas, paint);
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
        float M = bm.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        this.x = (getMeasuredHeight() >> 1) + (jg5.q5 ? 0.0f : (-getMeasuredHeight()) * 0.12f);
        float f = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.o0((int) f);
        imageReceiver.g0(this.w - f, this.x - f, M, M);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            this.f.setColor(fp2.f(0.0f, p0c.v0(null, p0c.Yg, false), p0c.v0(null, p0c.Zg, false)));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
