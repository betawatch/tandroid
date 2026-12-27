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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mm5 extends View implements ypd {
    public ml5 H;
    public ml5 I;
    public int J;
    public float K;
    public final /* synthetic */ nm5 L;
    public final ImageReceiver a;
    public final ImageReceiver b;
    public final je0 c;
    public final dn0 d;
    public final dn0 e;
    public final Paint f;
    public final Paint h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public final ml5[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm5(nm5 nm5Var, Context context) {
        super(context);
        this.L = nm5Var;
        this.a = new ImageReceiver(null);
        this.b = new ImageReceiver(null);
        this.c = new je0((bqd) null);
        Paint paint = new Paint(1);
        this.f = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.y = new ml5[3];
        this.J = -1;
        this.K = 1.0f;
        dn0 dn0Var = new dn0(9);
        this.d = dn0Var;
        dn0 dn0Var2 = new dn0(12);
        this.e = dn0Var2;
        dn0Var.a = an.M(76.0f);
        dn0Var.b = an.M(92.0f);
        dn0Var.b();
        dn0Var2.a = an.M(80.0f);
        dn0Var2.b = an.M(95.0f);
        dn0Var2.b();
        paint.setColor(fr2.f(0.0f, fqd.v0(null, fqd.Yg, false), fqd.v0(null, fqd.Zg, false)));
        paint.setAlpha(q28.m1);
        paint2.setColor(fr2.p(-16777216, q28.K1));
    }

    public final void a(boolean z) {
        TLRPC.GroupCallParticipant groupCallParticipant;
        tn5 tn5Var = this.L.q0;
        int i = (tn5Var.k || !((groupCallParticipant = tn5Var.h) == null || !groupCallParticipant.muted || groupCallParticipant.can_self_unmute)) ? 2 : tn5Var.e ? 1 : 0;
        if (i == this.J) {
            return;
        }
        this.J = i;
        ml5[] ml5VarArr = this.y;
        if (ml5VarArr[i] == null) {
            ml5VarArr[i] = new ml5(i);
            int i2 = this.J;
            if (i2 == 2) {
                ml5VarArr[i2].g = new LinearGradient(0.0f, 400.0f, 400.0f, 0.0f, new int[]{fqd.v0(null, fqd.Rh, false), fqd.v0(null, fqd.Th, false), fqd.v0(null, fqd.Sh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (i2 == 1) {
                ml5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{fqd.v0(null, fqd.oh, false), fqd.v0(null, fqd.qh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                ml5VarArr[i2].g = new RadialGradient(200.0f, 200.0f, 200.0f, new int[]{fqd.v0(null, fqd.sh, false), fqd.v0(null, fqd.rh, false)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        ml5 ml5Var = ml5VarArr[this.J];
        ml5 ml5Var2 = this.H;
        if (ml5Var != ml5Var2) {
            this.I = ml5Var2;
            this.H = ml5Var;
            if (ml5Var2 == null || !z) {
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
        ml5 ml5Var;
        float f;
        ml5 ml5Var2;
        super.onDraw(canvas);
        RectF rectF = an.P;
        jm5 jm5Var = this.L.a;
        rectF.set(jm5Var.getX() + jm5Var.S, jm5Var.getY() + jm5Var.R, (jm5Var.getX() + jm5Var.getMeasuredWidth()) - jm5Var.S, jm5Var.getY() + jm5Var.getMeasuredHeight() + jm5Var.R);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float width = rectF.width();
        float height = rectF.height();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, f3, width, height);
        imageReceiver.p0((int) jm5Var.b);
        imageReceiver.g(canvas);
        float f4 = jm5Var.b;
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
        ml5 ml5Var3 = this.H;
        if (ml5Var3 != null) {
            ml5Var3.b((int) (this.x - an.M(100.0f)), (int) (this.w - an.M(100.0f)), an.M(200.0f), 16L, this.n);
        }
        float f11 = this.n;
        dn0 dn0Var = this.e;
        dn0Var.e(f11, 1.0f);
        float f12 = this.n;
        dn0 dn0Var2 = this.d;
        dn0Var2.e(f12, 1.0f);
        for (int i = 0; i < 2; i++) {
            Paint paint = this.f;
            if (i != 0 || (ml5Var2 = this.I) == null) {
                if (i == 1 && (ml5Var = this.H) != null) {
                    paint.setShader(ml5Var.g);
                    f = this.K;
                }
            } else {
                paint.setShader(ml5Var2.g);
                f = 1.0f - this.K;
            }
            paint.setAlpha((int) (f * 76.0f));
            dn0Var.a(this.w, this.x, canvas, paint);
            dn0Var2.a(this.w, this.x, canvas, paint);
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
        float M = an.M(157.0f);
        this.w = getMeasuredWidth() >> 1;
        this.x = (getMeasuredHeight() >> 1) + (nl5.t5 ? 0.0f : (-getMeasuredHeight()) * 0.12f);
        float f = M / 2.0f;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.p0((int) f);
        imageReceiver.h0(this.w - f, this.x - f, M, M);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.f.setColor(fr2.f(0.0f, fqd.v0(null, fqd.Yg, false), fqd.v0(null, fqd.Zg, false)));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
