// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class d61 implements q8 {
    public ore A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final un F;
    public oh2 G;
    public c61 H;
    public int I;
    public int J;
    public int K;
    public ore L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public u15 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public ore U;
    private final Path V;
    public fya W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final s82 a;
    public ge6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final wue d;
    public boolean d0;
    public final ImageReceiver e;
    public ssa e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public z77 i;
    public boolean j;
    public float k;
    public float l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public final RectF s;
    public final RectF t;
    public float u;
    public float v;
    public float w;
    public float x;
    public StaticLayout y;
    public Paint z;

    public d61(s82 s82Var, int i, wue wueVar) {
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.h = textPaint3;
        this.s = new RectF();
        this.t = new RectF();
        this.C = false;
        this.D = false;
        this.O = true;
        this.V = new Path();
        this.a = s82Var;
        this.c = i;
        this.d = wueVar;
        this.e = s82Var.getPhotoImage();
        this.F = new un(s82Var, 0L, 320L, t43.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, s82Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, s82Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, s82Var.getResources().getDisplayMetrics()));
    }

    public static float H(StaticLayout staticLayout) {
        float f = 0.0f;
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            float ceil = (int) Math.ceil(staticLayout.getLineWidth(i));
            if (ceil > f) {
                f = ceil;
            }
        }
        return f;
    }

    public boolean A() {
        return this.j;
    }

    public boolean B() {
        return !this.j;
    }

    public boolean C() {
        return this instanceof tw7;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(z77 z77Var) {
        return z77Var.D == 31;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(z77 z77Var, tl1 tl1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(z77 z77Var, tl1 tl1Var) {
        hr5 hr5Var;
        if (tl1Var == null) {
            return;
        }
        if (z77Var.D == 21 && (hr5Var = (hr5) gg7.w1(this.c).t4.get(z77Var.k.local_id)) != null && hr5Var.a0 != 1.0f) {
            hr5Var.a();
            return;
        }
        s82 s82Var = this.a;
        tl1Var.p(s82Var);
        s82Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof tw7);
    }

    public final void M(boolean z) {
        s82 s82Var = this.a;
        View view = s82Var.H0;
        this.d0 = z;
        view.setPressed(z);
        s82Var.getBounce().c(z);
    }

    public final void N(fwc fwcVar) {
        u15 u15Var = this.P;
        if (u15Var == null) {
            u15Var = new u15(this.d, this.a, false);
            this.P = u15Var;
        }
        u15Var.d((twc) l0b.i(fwcVar.attributes, twc.class));
        this.P.e((zwc) l0b.i(fwcVar.attributes, zwc.class));
    }

    public final void O(z77 z77Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        ijb f = lr3.f(document, ave.U6, 0.3f, null);
        imageReceiver.L(0);
        tq5 c = tq5.c(document);
        Locale locale = Locale.US;
        this.e.b0(c, loa.k(z77Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(z77 z77Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        fya fyaVar = this.W;
        if (fyaVar == null || z == fyaVar.g) {
            return;
        }
        fyaVar.g = z;
        if (z) {
            fyaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.W.n.size(); i++) {
            eya eyaVar = (eya) this.W.n.get(i);
            eyaVar.a = (System.currentTimeMillis() - this.W.Q) + eyaVar.a;
        }
        this.a.invalidate();
    }

    public boolean S() {
        return false;
    }

    public void T(z77 z77Var) {
        if (z77Var.D == 31) {
            this.n = Math.min(this.n, pm.M(192.0f));
            this.o = pm.M(78.0f);
        }
    }

    public boolean U(Drawable drawable) {
        return drawable == this.a0;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x055f  */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        int i;
        float f;
        float f2;
        float f3;
        int i2;
        TextPaint textPaint;
        float f4;
        float M;
        float M2;
        float M3;
        float f5;
        StaticLayout staticLayout;
        float M4;
        int i3;
        s82 s82Var;
        float f6;
        boolean z;
        RectF rectF;
        StaticLayout staticLayout2;
        boolean z2;
        float i4;
        c61 c61Var;
        ore oreVar;
        ore oreVar2;
        Paint paint;
        Canvas canvas2 = canvas;
        z77 z77Var = this.i;
        if (z77Var != null) {
            float e = this.F.e(!this.D);
            d(this.s);
            float f7 = -(this.j ? pm.M(4.0f) : pm.M(12.0f));
            int i5 = this.o;
            int M5 = this.n - pm.M(106.0f);
            this.o = M5;
            boolean z3 = this.j;
            s82 s82Var2 = this.a;
            if (!z3) {
                i = 1;
                f = 2.0f;
                f2 = 10.0f;
                f3 = 1.0f;
                if (z77Var.D == 25) {
                    i5 = (int) (M5 * (pm.S1() ? 1.0f : 1.2f));
                    Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(22.0f), i5);
                } else if (z77Var.F4()) {
                    Q((r3 - i5) / 2.0f, (this.n * 0.075f) + f7 + pm.M(2.0f), i5);
                } else {
                    int i6 = z77Var.D;
                    i2 = this.o;
                    if (i6 == 30) {
                        i5 = (int) (i2 * 1.1f);
                        fac facVar = z77Var.k;
                        if (facVar == null || (facVar.action instanceof hdc)) {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(12.0f), i5);
                        } else {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(22.0f), i5);
                        }
                    } else {
                        Q((r2 - i2) / 2.0f, ((this.n * 0.075f) + f7) - pm.M(4.0f), i2);
                        i5 = i2;
                    }
                }
                textPaint = (TextPaint) s82Var2.P("paintChatActionText");
                TextPaint textPaint2 = this.g;
                if (textPaint != null) {
                }
                if (this.P == null) {
                }
                f4 = 14.0f;
                q(canvas2, z77Var);
                r(canvas2, z77Var);
                if (!G()) {
                }
                if (this.j) {
                }
                if (A()) {
                }
                canvas2.save();
                canvas2.translate(M, M2);
                if (this.y == null) {
                }
                f5 = M3;
                canvas2.restore();
                staticLayout = this.y;
                int i7 = TLObject.FLAG_28;
                if (staticLayout != null) {
                    float j = oreVar2.j() + pm.M(12.0f);
                    float x = vp1.x(this.n - pm.M(16.0f), j, f, M);
                    float height = M2 + this.y.getHeight() + pm.M(f4);
                    paint = this.z;
                    if (paint == null) {
                    }
                    paint.setColor(!ave.I.o() ? 285212671 : 268435456);
                    RectF rectF2 = pm.P;
                    rectF2.set(x, height - pm.M(8.0f), j + x, pm.M(8.0f) + height);
                    canvas2.drawRoundRect(rectF2, pm.M(8.0f), pm.M(8.0f), this.z);
                    this.A.c(x + pm.M(6.0f), height, 1.0f, -855638017, canvas2);
                    f5 += pm.M(24.0f);
                }
                M4 = f5 + pm.M(4.0f);
                if (z77Var.D == 18) {
                }
                canvas2.save();
                canvas2.translate(M, M4);
                if (p(canvas2, z77Var, M, M4)) {
                }
                i3 = 2;
                s82Var = s82Var2;
                f6 = 8.0f;
                z = false;
                canvas2.restore();
                s82Var.d0(this.k, this.l);
                float a = s82Var.getBounce().a(0.02f);
                canvas2.save();
                rectF = this.t;
                canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
                staticLayout2 = this.M;
                wue wueVar = this.d;
                if (staticLayout2 != null) {
                }
                z2 = z77Var.q;
                float f8 = this.Z;
                if (z2) {
                }
                i4 = Utilities.i(f8, 1.0f, 0.0f);
                this.Z = i4;
                if (i4 != 0.0f) {
                }
                if (this.Z != 1.0f) {
                    canvas2.save();
                    float f9 = 1.0f - this.Z;
                    canvas2.scale(f9, f9, rectF.centerX(), rectF.centerY());
                    canvas2.translate(!G() ? 0.0f : pm.M(f6), rectF.top + pm.M(7.0f));
                    canvas2.translate(((this.n - pm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                    this.M.draw(canvas2);
                    canvas2.restore();
                }
                if (z77Var.r) {
                }
                if (this.a0 == null) {
                }
                ge6 ge6Var = this.a0;
                ge6Var.c = -1L;
                ge6Var.e(rectF);
                this.a0.j(16.0f);
                this.a0.draw(canvas2);
                canvas2.restore();
                if (this.T != null) {
                    return;
                } else {
                    return;
                }
            }
            i5 = t(z77Var);
            float f10 = (this.n - i5) / 2.0f;
            float M6 = pm.M(16.0f);
            f2 = 10.0f;
            RectF rectF3 = s82Var2.L0.F;
            f3 = 1.0f;
            float f11 = this.k + f10;
            i = 1;
            float f12 = this.l + M6;
            f = 2.0f;
            float f13 = i5;
            rectF3.set(f11, f12, f11 + f13, f13 + f12);
            if (C()) {
                f10 += pm.M(10.0f);
                M6 += pm.M(10.0f);
                i5 -= pm.M(20.0f);
            }
            Q(v() + f10, M6, Math.max(0, i5));
            if (C()) {
                i2 = pm.M(20.0f) + i5;
                i5 = i2;
            }
            textPaint = (TextPaint) s82Var2.P("paintChatActionText");
            TextPaint textPaint22 = this.g;
            if (textPaint != null) {
                TextPaint textPaint3 = this.f;
                if (textPaint3.getColor() != textPaint.getColor()) {
                    textPaint3.setColor(textPaint.getColor());
                }
                TextPaint textPaint4 = this.h;
                if (textPaint4.getColor() != textPaint.getColor()) {
                    textPaint4.setColor(textPaint.getColor());
                    textPaint4.linkColor = textPaint.getColor();
                }
                if (textPaint22.getColor() != textPaint.getColor()) {
                    textPaint22.setColor(textPaint.getColor());
                    textPaint22.linkColor = textPaint.getColor();
                }
            }
            if (this.P == null && A()) {
                f4 = 14.0f;
                this.P.setBounds((int) (this.u - pm.M(13.33f)), (int) (this.v - pm.M(14.0f)), (int) (this.u + this.w + pm.M(13.33f)), (int) (this.v + this.x + pm.M(14.0f)));
                this.P.draw(canvas2);
            } else {
                f4 = 14.0f;
            }
            q(canvas2, z77Var);
            r(canvas2, z77Var);
            M = !G() ? 0.0f : pm.M(8.0f);
            if (this.j) {
                M2 = pm.M(4.0f) + (this.n * 0.075f) + f7 + this.o;
                if (z77Var.F4()) {
                    M2 += pm.M(12.0f);
                } else if (z77Var.D == 30) {
                    M2 -= pm.M(3.66f);
                }
            } else {
                int M7 = pm.M(16.0f);
                if (i5 > 0) {
                    M7 = (M7 << 1) + i5;
                }
                M2 = M7;
            }
            if (A()) {
                M2 -= pm.M(3.66f);
            }
            canvas2.save();
            canvas2.translate(M, M2);
            if (this.y == null) {
                canvas2.save();
                canvas2.translate(((this.n - pm.M(16.0f)) - this.y.getWidth()) / f, 0.0f);
                this.y.draw(canvas2);
                canvas2.restore();
                float height2 = this.y.getHeight() + M2;
                if (this.B != null) {
                    canvas2.save();
                    canvas2.translate(((this.n - pm.M(16.0f)) - this.B.getWidth()) / f, pm.M(4.0f) + this.y.getHeight());
                    this.B.draw(canvas2);
                    canvas2.restore();
                    height2 += pm.M(f2) + this.B.getHeight();
                }
                M3 = height2 + pm.M(z77Var.D == 25 ? 6.0f : 0.0f);
            } else {
                M3 = M2 - pm.M(4.0f);
            }
            f5 = M3;
            canvas2.restore();
            staticLayout = this.y;
            int i72 = TLObject.FLAG_28;
            if (staticLayout != null && (oreVar2 = this.A) != null) {
                float j2 = oreVar2.j() + pm.M(12.0f);
                float x2 = vp1.x(this.n - pm.M(16.0f), j2, f, M);
                float height3 = M2 + this.y.getHeight() + pm.M(f4);
                paint = this.z;
                if (paint == null) {
                    paint = new Paint(i);
                    this.z = paint;
                }
                paint.setColor(!ave.I.o() ? 285212671 : 268435456);
                RectF rectF22 = pm.P;
                rectF22.set(x2, height3 - pm.M(8.0f), j2 + x2, pm.M(8.0f) + height3);
                canvas2.drawRoundRect(rectF22, pm.M(8.0f), pm.M(8.0f), this.z);
                this.A.c(x2 + pm.M(6.0f), height3, 1.0f, -855638017, canvas2);
                f5 += pm.M(24.0f);
            }
            M4 = f5 + pm.M(4.0f);
            if (z77Var.D == 18) {
                M4 += pm.M(2.0f);
            }
            canvas2.save();
            canvas2.translate(M, M4);
            if (!p(canvas2, z77Var, M, M4) || (c61Var = this.H) == null) {
                i3 = 2;
                s82Var = s82Var2;
                f6 = 8.0f;
                z = false;
            } else {
                float height4 = c61Var.d.getHeight();
                if (e < f3) {
                    height4 = pm.V1(this.E, height4, e);
                    RectF rectF4 = pm.P;
                    rectF4.set(0.0f, -pm.M(20.0f), s82Var2.getWidth(), height4);
                    canvas2.saveLayerAlpha(rectF4, ws7.d4, 31);
                } else {
                    canvas2.save();
                }
                canvas2.translate(((this.n - pm.M(16.0f)) - this.H.d.getWidth()) / 2.0f, 0.0f);
                this.H.a = (((this.n - pm.M(16.0f)) - this.H.d.getWidth()) / 2.0f) + M;
                c61 c61Var2 = this.H;
                c61Var2.b = M4;
                int color = c61Var2.e.getColor();
                c61 c61Var3 = this.H;
                f6 = 8.0f;
                float f14 = height4;
                ssa.g(s82Var2, false, color, 0, c61Var3.g, 1, c61Var3.d, c61Var3.f, canvas, false);
                c61 c61Var4 = this.H;
                StaticLayout staticLayout3 = c61Var4.d;
                ln lnVar = c61Var4.h;
                ColorFilter K = s82Var2.K(textPaint22.getColor());
                s82Var = s82Var2;
                pn.drawAnimatedEmojis(canvas, staticLayout3, lnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, K);
                canvas2 = canvas;
                if (e >= f3 || this.L == null) {
                    z = false;
                    i3 = 2;
                } else {
                    canvas2.save();
                    if (this.G == null) {
                        this.G = new oh2((byte) 20);
                    }
                    canvas2.translate((-((this.n - pm.M(16.0f)) - this.H.d.getWidth())) / 2.0f, 0.0f);
                    RectF rectF5 = pm.P;
                    rectF5.set((this.I - this.L.c) + pm.M(8.0f), (this.J - this.K) - pm.M(6.0f), pm.M(6.0f) + this.I, this.J);
                    oh2 oh2Var = this.G;
                    float f15 = f3 - e;
                    Paint[] paintArr = (Paint[]) oh2Var.b;
                    z = false;
                    if (paintArr[0] == null) {
                        Paint paint2 = new Paint(1);
                        paintArr[0] = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paintArr[0].setShader((LinearGradient) oh2Var.c);
                    paintArr[0].setAlpha((int) (255.0f * f15));
                    canvas2.drawRect(rectF5, paintArr[0]);
                    rectF5.set((this.I - this.L.c) - pm.M(16.0f), (this.J - this.K) - pm.M(6.0f), (this.I - this.L.c) + pm.M(8.0f), this.J);
                    i3 = 2;
                    this.G.l(canvas2, rectF5, 2, f15);
                    rectF5.set(0.0f, f14 - pm.M(12.0f), s82Var.getWidth(), f14);
                    this.G.l(canvas2, rectF5, 3, (f3 - f15) * f15 * 4.0f);
                    canvas2.restore();
                }
                canvas2.restore();
                if (e < f3 && (oreVar = this.L) != null) {
                    oreVar.c((this.I - oreVar.c) + pm.M(5.0f), (this.J - (this.K / 2.0f)) - pm.M(f3), f3 - e, this.H.e.getColor(), canvas2);
                }
            }
            canvas2.restore();
            s82Var.d0(this.k, this.l);
            float a2 = s82Var.getBounce().a(0.02f);
            canvas2.save();
            rectF = this.t;
            canvas2.scale(a2, a2, rectF.centerX(), rectF.centerY());
            staticLayout2 = this.M;
            wue wueVar2 = this.d;
            if (staticLayout2 != null) {
                canvas2.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), s82Var.N(f3, i3));
                Paint dimPaint = s82Var.getDimPaint();
                if (dimPaint != null) {
                    canvas2.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), dimPaint);
                }
                if (A()) {
                    if (wueVar2 != null ? wueVar2.a() : ave.I.o()) {
                        i72 = 620756991;
                    }
                    Paint paint3 = this.b;
                    paint3.setColor(i72);
                    canvas2.drawRoundRect(rectF, pm.M(15.0f), pm.M(15.0f), paint3);
                }
                if (B()) {
                    this.V.rewind();
                    this.V.addRoundRect(rectF, pm.M(16.0f), pm.M(16.0f), Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.V);
                    if (this.W == null) {
                        fya fyaVar = new fya(10);
                        this.W = fyaVar;
                        fyaVar.N = 100;
                        fyaVar.I = z;
                        fyaVar.L = true;
                        fyaVar.G = z;
                        fyaVar.J = true;
                        fyaVar.H = true;
                        fyaVar.r = (byte) 1;
                        fyaVar.w = 0.98f;
                        fyaVar.v = 0.98f;
                        fyaVar.u = 0.98f;
                        fyaVar.g = z;
                        fyaVar.o = 0.0f;
                        fyaVar.x = (short) 750;
                        fyaVar.y = (short) 750;
                        fyaVar.c();
                        this.W.a.set(rectF);
                        this.W.b.set(rectF);
                        this.W.f();
                    }
                    fya fyaVar2 = this.W;
                    fyaVar2.d(canvas2);
                    if (!fyaVar2.g) {
                        s82Var.invalidate();
                    }
                    canvas2.restore();
                } else {
                    s82Var.invalidate();
                }
            }
            z2 = z77Var.q;
            float f82 = this.Z;
            if (z2) {
                if (f82 != 0.0f) {
                    f82 -= 0.10666667f;
                    this.Z = f82;
                }
            } else if (f82 != 1.0f) {
                f82 += 0.10666667f;
                this.Z = f82;
            }
            i4 = Utilities.i(f82, 1.0f, 0.0f);
            this.Z = i4;
            if (i4 != 0.0f) {
                if (this.Y == null) {
                    this.Y = new RadialProgressView(s82Var.getContext(), null);
                }
                int M8 = pm.M(16.0f);
                canvas2.save();
                float f16 = this.Z;
                canvas2.scale(f16, f16, rectF.centerX(), rectF.centerY());
                this.Y.setSize(M8);
                this.Y.setProgressColor(ave.v0(null, ave.Tc, z));
                this.Y.a(canvas2, rectF.centerX(), rectF.centerY());
                canvas2.restore();
            }
            if (this.Z != 1.0f && this.M != null) {
                canvas2.save();
                float f92 = 1.0f - this.Z;
                canvas2.scale(f92, f92, rectF.centerX(), rectF.centerY());
                canvas2.translate(!G() ? 0.0f : pm.M(f6), rectF.top + pm.M(7.0f));
                canvas2.translate(((this.n - pm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                this.M.draw(canvas2);
                canvas2.restore();
            }
            if (!z77Var.r || D()) {
                if (this.a0 == null) {
                    ge6 ge6Var2 = new ge6(wueVar2);
                    this.a0 = ge6Var2;
                    ge6Var2.setCallback(s82Var);
                    ge6 ge6Var3 = this.a0;
                    ge6Var3.t = 2.0f;
                    ge6Var3.D = true;
                    ge6Var3.g(ave.q1(0.08f, -1), ave.q1(0.2f, -1), ave.q1(0.2f, -1), ave.q1(0.7f, -1));
                    this.a0.x.setStrokeWidth(pm.M(1.0f));
                }
                ge6 ge6Var4 = this.a0;
                ge6Var4.c = -1L;
                ge6Var4.e(rectF);
                this.a0.j(16.0f);
                this.a0.draw(canvas2);
            } else {
                ge6 ge6Var5 = this.a0;
                if (ge6Var5 != null) {
                    ge6Var5.e(rectF);
                    this.a0.j(16.0f);
                    this.a0.a();
                    this.a0.draw(canvas2);
                    if (this.a0.c()) {
                        this.a0.b = -1L;
                    }
                }
            }
            canvas2.restore();
            if (this.T != null || this.U == null) {
                return;
            }
            float M9 = pm.M(2.0f) + (this.n - pm.M(65.0f));
            float f17 = -pm.M(2.0f);
            s82Var.d0(this.k + M9, this.l + f17);
            Paint N = s82Var.N(1.0f, 1);
            canvas2.save();
            canvas2.translate(M9, f17);
            ColorFilter colorFilter = N.getColorFilter();
            PathEffect pathEffect = N.getPathEffect();
            boolean a3 = wueVar2 != null ? wueVar2.a() : ave.I.o();
            ColorMatrixColorFilter colorMatrixColorFilter = this.R;
            if (colorMatrixColorFilter == null || this.Q != a3) {
                ColorMatrix colorMatrix = new ColorMatrix();
                pm.h(colorMatrix, a3 ? 0.1f : -0.08f);
                pm.i(colorMatrix, a3 ? 0.15f : 0.1f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                this.R = colorMatrixColorFilter2;
                this.Q = a3;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            N.setColorFilter(colorMatrixColorFilter);
            N.setPathEffect(this.S);
            canvas2.drawPath(this.T, N);
            N.setColorFilter(colorFilter);
            N.setPathEffect(pathEffect);
            canvas2.rotate(45.0f, pm.M(40.43f), pm.M(24.56f));
            this.U.c(pm.M(40.43f) - (this.U.c / 2.0f), pm.M(26.0f), 1.0f, -1, canvas2);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        c61 c61Var = this.H;
        if (c61Var != null) {
            pn.release(c61Var.i.a, c61Var.h);
        }
        R(true);
    }

    @Override // q8
    public final void d(RectF rectF) {
        c61 c61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 18 && !this.D && (c61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (c61Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override // q8
    public final float f(int i) {
        return i + pm.M(this.j ? 4.0f : 12.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r10.contains(r3, r4) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [d61] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    @Override // q8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        ?? r1;
        boolean z;
        z77 z77Var = this.i;
        byte b = 0;
        if (z77Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        s82 s82Var = this.a;
        tl1 delegate = s82Var.getDelegate();
        int action = motionEvent.getAction();
        ImageReceiver imageReceiver = this.e;
        RectF rectF = this.t;
        RectF rectF2 = this.s;
        if (action == 0) {
            if (delegate != null) {
                if (imageReceiver.G(this.k + x, this.l + y)) {
                    this.b0 = true;
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                if (E(x, y)) {
                    this.b0 = true;
                    z2 = true;
                }
                c61 c61Var = this.H;
                boolean z3 = z2;
                if (c61Var != null) {
                    z3 = z2;
                    if (this.D) {
                        RectF rectF3 = pm.P;
                        float f3 = c61Var.a;
                        rectF3.set(f3, c61Var.b, c61Var.d.getWidth() + f3, this.H.b + r13.d.getHeight());
                        z3 = z2;
                        if (rectF3.contains(x, y)) {
                            this.c0 = true;
                            z3 = true;
                        }
                    }
                }
                r1 = z3;
                if (this.M != null) {
                    r1 = z3;
                    if (!D()) {
                        if (!rectF.contains(x, y)) {
                            r1 = z3;
                            if (this.O) {
                                r1 = z3;
                            }
                        }
                        M(true);
                        r1 = 1;
                    }
                }
                if (r1 == 0 && m()) {
                    this.c0 = true;
                    r1 = 1;
                }
                if (r1 != 0) {
                    s82Var.s();
                }
            }
            r1 = 0;
        } else {
            if (motionEvent.getAction() != 2) {
                s82Var.n();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    View view = s82Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    s82Var.getBounce().c(false);
                    if (delegate != null && z77Var.C != null && m()) {
                        delegate.Q(s82Var, z77Var.S1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(pm.M(24.0f));
                        return true;
                    }
                } else if (action2 == 2) {
                    c61 c61Var2 = this.H;
                    if (c61Var2 == null || !this.D) {
                        this.c0 = false;
                    } else {
                        RectF rectF4 = pm.P;
                        float f4 = c61Var2.a;
                        rectF4.set(f4, c61Var2.b, c61Var2.d.getWidth() + f4, this.H.b + r9.d.getHeight());
                        if (!rectF4.contains(x, y)) {
                            this.c0 = false;
                        }
                    }
                    r1 = 1;
                } else if (action2 == 3) {
                    this.c0 = false;
                    s82Var.getBounce().c(false);
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 == 1) {
                    this.b0 = false;
                    M(false);
                    I(z77Var, delegate);
                } else if (action3 != 2) {
                    if (action3 == 3) {
                        this.b0 = false;
                        M(false);
                    }
                } else if (!rectF.contains(x, y) && !rectF2.contains(x, y)) {
                    M(false);
                }
            } else if (this.b0) {
                int action4 = motionEvent.getAction();
                if (action4 == 1) {
                    this.b0 = false;
                    if (this.D && !this.C && this.H != null) {
                        s(pm.M(16.0f));
                        return true;
                    }
                    K(z77Var, delegate);
                } else if (action4 != 2) {
                    if (action4 == 3) {
                        this.b0 = false;
                    }
                } else if (this.j) {
                    if (!rectF2.contains(x, y)) {
                        this.b0 = false;
                    }
                } else if (!imageReceiver.G(this.k + x, this.l + y)) {
                    this.b0 = false;
                }
            }
            r1 = 0;
        }
        if (r1 == 0 && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            c61 c61Var3 = this.H;
            if (c61Var3 != null && !c61Var3.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    ssa ssaVar = (ssa) obj;
                    Rect bounds = ssaVar.getBounds();
                    c61 c61Var4 = this.H;
                    if (bounds.contains((int) (x - c61Var4.a), (int) (y - c61Var4.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = ssaVar;
                        } else {
                            ssa ssaVar2 = this.e0;
                            if (ssaVar == ssaVar2) {
                                this.f0 = true;
                                c61 c61Var5 = this.H;
                                ssaVar2.q = new b61(this, c61Var5, b);
                                this.e0.j((int) (x - c61Var5.a), (int) (y - c61Var5.b), (float) Math.sqrt(Math.pow(c61Var5.d.getHeight(), 2.0d) + Math.pow(c61Var5.d.getWidth(), 2.0d)), false);
                                s82Var.invalidate();
                            }
                        }
                        b = 1;
                    }
                }
            }
            r1 = b;
        }
        return r1 == 0 ? J(x, y, motionEvent) : r1;
    }

    @Override // q8
    public final float getHeight() {
        return this.j ? this.p : this.n + this.r;
    }

    @Override // q8
    public final float getWidth() {
        return this.n;
    }

    @Override // q8
    public final void h() {
        c61 c61Var = this.H;
        if (c61Var != null) {
            c61Var.h = pn.update(0, (View) c61Var.i.a, false, c61Var.h, c61Var.d);
        }
        R(false);
    }

    @Override // q8
    public boolean i() {
        return true;
    }

    @Override // q8
    public int j() {
        return this.j ? pm.M(6.0f) : pm.M(14.0f) - this.m;
    }

    @Override // q8
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + pm.M(16.0f));
        if (charSequence != null) {
            float M = pm.M(z());
            TextPaint textPaint = this.f;
            textPaint.setTextSize(M);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new xef(pm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            ore oreVar = new ore(spannableStringBuilder, 10.0f, null);
            this.A = oreVar;
            oreVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - pm.M(12.0f), charSequence4);
        c61 c61Var = this.H;
        if (charSequence4 == null) {
            if (c61Var != null) {
                pn.release(c61Var.i.a, c61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (c61Var == null) {
                this.H = new c61(this);
            }
            try {
                charSequence4 = wx3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (!z || this.H.d.getLineCount() <= 3) {
                this.D = false;
                this.F.g(true, true);
                this.E = 0;
            } else {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new ore(rf6.M0(2131750143, null), textPaint2.getTextSize() / pm.p, pm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                c61 c61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                c61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new xef(pm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.P("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.M = staticLayout;
            this.O = z2 && !this.D;
            this.N = H(staticLayout);
        } else {
            this.M = null;
            this.O = false;
            this.N = 0.0f;
        }
        if (str == null) {
            this.T = null;
            this.U = null;
            return;
        }
        if (this.S == null) {
            this.S = new CornerPathEffect(pm.M(5.0f));
        }
        if (this.T == null) {
            Path path = new Path();
            this.T = path;
            a25.d(path, 1.35f, false);
        }
        ore oreVar2 = new ore(str, i, pm.o());
        this.U = oreVar2;
        oreVar2.p = pm.M(62.0f);
    }

    public boolean p(Canvas canvas, z77 z77Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, z77 z77Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        wl1 wl1Var = this.a;
        tl1 delegate = wl1Var.getDelegate();
        if (delegate != null) {
            delegate.k(wl1Var);
            if (wl1Var.getParent() instanceof rb9) {
                ((rb9) wl1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(z77 z77Var) {
        return this.j ? pm.M(78.0f) : this.o;
    }

    public int u() {
        if (this.j) {
            return this.o / 2;
        }
        return 0;
    }

    public float v() {
        return 0.0f;
    }

    public float w(z77 z77Var) {
        if (pm.S1()) {
            return 1.0f;
        }
        int i = z77Var.D;
        return (i == 18 || i == 30) ? 1.2f : 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return pm.M(13.0f);
    }

    public int z() {
        return 16;
    }

    @Override // q8
    public final void e(Canvas canvas) {
    }

    public void o(Canvas canvas) {
    }

    public int a(int i, CharSequence charSequence) {
        return i;
    }

    public void r(Canvas canvas, z77 z77Var) {
    }
}
