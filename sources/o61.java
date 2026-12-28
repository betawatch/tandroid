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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class o61 implements o8 {
    public qfe A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final sn F;
    public bl2 G;
    public n61 H;
    public int I;
    public int J;
    public int K;
    public qfe L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public m45 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public qfe U;
    private final Path V;
    public i3b W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final y92 a;
    public qh6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final wie d;
    public boolean d0;
    public final ImageReceiver e;
    public pxa e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public xa7 i;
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

    public o61(y92 y92Var, int i, wie wieVar) {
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
        this.a = y92Var;
        this.c = i;
        this.d = wieVar;
        this.e = y92Var.getPhotoImage();
        this.F = new sn(y92Var, 0L, 320L, h63.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, y92Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, y92Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, y92Var.getResources().getDisplayMetrics()));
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
        return this instanceof uz7;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(xa7 xa7Var) {
        return xa7Var.D == 31;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(xa7 xa7Var, lm1 lm1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(xa7 xa7Var, lm1 lm1Var) {
        ou5 ou5Var;
        if (lm1Var == null) {
            return;
        }
        if (xa7Var.D == 21 && (ou5Var = (ou5) gj7.w1(this.c).t4.get(xa7Var.k.local_id)) != null && ou5Var.a0 != 1.0f) {
            ou5Var.a();
            return;
        }
        y92 y92Var = this.a;
        lm1Var.q(y92Var);
        y92Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof uz7);
    }

    public final void M(boolean z) {
        y92 y92Var = this.a;
        View view = y92Var.H0;
        this.d0 = z;
        view.setPressed(z);
        y92Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        m45 m45Var = this.P;
        if (m45Var == null) {
            m45Var = new m45(this.d, this.a, false);
            this.P = m45Var;
        }
        m45Var.d((rpc) o5b.i(starGift.attributes, rpc.class));
        this.P.e((xpc) o5b.i(starGift.attributes, xpc.class));
    }

    public final void O(xa7 xa7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        lob f = at3.f(document, aje.U6, 0.3f, null);
        imageReceiver.L(0);
        yt5 b = yt5.b(document);
        Locale locale = Locale.US;
        this.e.b0(b, emb.j(xa7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(xa7 xa7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        i3b i3bVar = this.W;
        if (i3bVar == null || z == i3bVar.g) {
            return;
        }
        i3bVar.g = z;
        if (z) {
            i3bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.W.n.size(); i++) {
            h3b h3bVar = (h3b) this.W.n.get(i);
            h3bVar.a = (System.currentTimeMillis() - this.W.Q) + h3bVar.a;
        }
        this.a.invalidate();
    }

    public boolean S() {
        return false;
    }

    public void T(xa7 xa7Var) {
        if (xa7Var.D == 31) {
            this.n = Math.min(this.n, nm.M(192.0f));
            this.o = nm.M(78.0f);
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
    @Override // o8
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
        y92 y92Var;
        float f6;
        boolean z;
        RectF rectF;
        StaticLayout staticLayout2;
        boolean z2;
        float i4;
        n61 n61Var;
        qfe qfeVar;
        qfe qfeVar2;
        Paint paint;
        Canvas canvas2 = canvas;
        xa7 xa7Var = this.i;
        if (xa7Var != null) {
            float e = this.F.e(!this.D);
            d(this.s);
            float f7 = -(this.j ? nm.M(4.0f) : nm.M(12.0f));
            int i5 = this.o;
            int M5 = this.n - nm.M(106.0f);
            this.o = M5;
            boolean z3 = this.j;
            y92 y92Var2 = this.a;
            if (!z3) {
                i = 1;
                f = 2.0f;
                f2 = 10.0f;
                f3 = 1.0f;
                if (xa7Var.D == 25) {
                    i5 = (int) (M5 * (nm.S1() ? 1.0f : 1.2f));
                    Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - nm.M(22.0f), i5);
                } else if (xa7Var.E4()) {
                    Q((r3 - i5) / 2.0f, (this.n * 0.075f) + f7 + nm.M(2.0f), i5);
                } else {
                    int i6 = xa7Var.D;
                    i2 = this.o;
                    if (i6 == 30) {
                        i5 = (int) (i2 * 1.1f);
                        TLRPC.Message message = xa7Var.k;
                        if (message == null || (message.action instanceof cec)) {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - nm.M(12.0f), i5);
                        } else {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - nm.M(22.0f), i5);
                        }
                    } else {
                        Q((r2 - i2) / 2.0f, ((this.n * 0.075f) + f7) - nm.M(4.0f), i2);
                        i5 = i2;
                    }
                }
                textPaint = (TextPaint) y92Var2.S("paintChatActionText");
                TextPaint textPaint2 = this.g;
                if (textPaint != null) {
                }
                if (this.P == null) {
                }
                f4 = 14.0f;
                q(canvas2, xa7Var);
                r(canvas2, xa7Var);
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
                    float j = qfeVar2.j() + nm.M(12.0f);
                    float x = mq1.x(this.n - nm.M(16.0f), j, f, M);
                    float height = M2 + this.y.getHeight() + nm.M(f4);
                    paint = this.z;
                    if (paint == null) {
                    }
                    paint.setColor(!aje.I.o() ? 285212671 : 268435456);
                    RectF rectF2 = nm.P;
                    rectF2.set(x, height - nm.M(8.0f), j + x, nm.M(8.0f) + height);
                    canvas2.drawRoundRect(rectF2, nm.M(8.0f), nm.M(8.0f), this.z);
                    this.A.c(x + nm.M(6.0f), height, 1.0f, -855638017, canvas2);
                    f5 += nm.M(24.0f);
                }
                M4 = f5 + nm.M(4.0f);
                if (xa7Var.D == 18) {
                }
                canvas2.save();
                canvas2.translate(M, M4);
                if (p(canvas2, xa7Var, M, M4)) {
                }
                i3 = 2;
                y92Var = y92Var2;
                f6 = 8.0f;
                z = false;
                canvas2.restore();
                y92Var.f0(this.k, this.l);
                float a = y92Var.getBounce().a(0.02f);
                canvas2.save();
                rectF = this.t;
                canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
                staticLayout2 = this.M;
                wie wieVar = this.d;
                if (staticLayout2 != null) {
                }
                z2 = xa7Var.q;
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
                    canvas2.translate(!G() ? 0.0f : nm.M(f6), rectF.top + nm.M(7.0f));
                    canvas2.translate(((this.n - nm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                    this.M.draw(canvas2);
                    canvas2.restore();
                }
                if (xa7Var.r) {
                }
                if (this.a0 == null) {
                }
                qh6 qh6Var = this.a0;
                qh6Var.c = -1L;
                qh6Var.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
                canvas2.restore();
                if (this.T != null) {
                    return;
                } else {
                    return;
                }
            }
            i5 = t(xa7Var);
            float f10 = (this.n - i5) / 2.0f;
            float M6 = nm.M(16.0f);
            f2 = 10.0f;
            RectF rectF3 = y92Var2.L0.F;
            f3 = 1.0f;
            float f11 = this.k + f10;
            i = 1;
            float f12 = this.l + M6;
            f = 2.0f;
            float f13 = i5;
            rectF3.set(f11, f12, f11 + f13, f13 + f12);
            if (C()) {
                f10 += nm.M(10.0f);
                M6 += nm.M(10.0f);
                i5 -= nm.M(20.0f);
            }
            Q(v() + f10, M6, Math.max(0, i5));
            if (C()) {
                i2 = nm.M(20.0f) + i5;
                i5 = i2;
            }
            textPaint = (TextPaint) y92Var2.S("paintChatActionText");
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
                this.P.setBounds((int) (this.u - nm.M(13.33f)), (int) (this.v - nm.M(14.0f)), (int) (this.u + this.w + nm.M(13.33f)), (int) (this.v + this.x + nm.M(14.0f)));
                this.P.draw(canvas2);
            } else {
                f4 = 14.0f;
            }
            q(canvas2, xa7Var);
            r(canvas2, xa7Var);
            M = !G() ? 0.0f : nm.M(8.0f);
            if (this.j) {
                M2 = nm.M(4.0f) + (this.n * 0.075f) + f7 + this.o;
                if (xa7Var.E4()) {
                    M2 += nm.M(12.0f);
                } else if (xa7Var.D == 30) {
                    M2 -= nm.M(3.66f);
                }
            } else {
                int M7 = nm.M(16.0f);
                if (i5 > 0) {
                    M7 = (M7 << 1) + i5;
                }
                M2 = M7;
            }
            if (A()) {
                M2 -= nm.M(3.66f);
            }
            canvas2.save();
            canvas2.translate(M, M2);
            if (this.y == null) {
                canvas2.save();
                canvas2.translate(((this.n - nm.M(16.0f)) - this.y.getWidth()) / f, 0.0f);
                this.y.draw(canvas2);
                canvas2.restore();
                float height2 = this.y.getHeight() + M2;
                if (this.B != null) {
                    canvas2.save();
                    canvas2.translate(((this.n - nm.M(16.0f)) - this.B.getWidth()) / f, nm.M(4.0f) + this.y.getHeight());
                    this.B.draw(canvas2);
                    canvas2.restore();
                    height2 += nm.M(f2) + this.B.getHeight();
                }
                M3 = height2 + nm.M(xa7Var.D == 25 ? 6.0f : 0.0f);
            } else {
                M3 = M2 - nm.M(4.0f);
            }
            f5 = M3;
            canvas2.restore();
            staticLayout = this.y;
            int i72 = TLObject.FLAG_28;
            if (staticLayout != null && (qfeVar2 = this.A) != null) {
                float j2 = qfeVar2.j() + nm.M(12.0f);
                float x2 = mq1.x(this.n - nm.M(16.0f), j2, f, M);
                float height3 = M2 + this.y.getHeight() + nm.M(f4);
                paint = this.z;
                if (paint == null) {
                    paint = new Paint(i);
                    this.z = paint;
                }
                paint.setColor(!aje.I.o() ? 285212671 : 268435456);
                RectF rectF22 = nm.P;
                rectF22.set(x2, height3 - nm.M(8.0f), j2 + x2, nm.M(8.0f) + height3);
                canvas2.drawRoundRect(rectF22, nm.M(8.0f), nm.M(8.0f), this.z);
                this.A.c(x2 + nm.M(6.0f), height3, 1.0f, -855638017, canvas2);
                f5 += nm.M(24.0f);
            }
            M4 = f5 + nm.M(4.0f);
            if (xa7Var.D == 18) {
                M4 += nm.M(2.0f);
            }
            canvas2.save();
            canvas2.translate(M, M4);
            if (!p(canvas2, xa7Var, M, M4) || (n61Var = this.H) == null) {
                i3 = 2;
                y92Var = y92Var2;
                f6 = 8.0f;
                z = false;
            } else {
                float height4 = n61Var.d.getHeight();
                if (e < f3) {
                    height4 = nm.V1(this.E, height4, e);
                    RectF rectF4 = nm.P;
                    rectF4.set(0.0f, -nm.M(20.0f), y92Var2.getWidth(), height4);
                    canvas2.saveLayerAlpha(rectF4, yv7.d4, 31);
                } else {
                    canvas2.save();
                }
                canvas2.translate(((this.n - nm.M(16.0f)) - this.H.d.getWidth()) / 2.0f, 0.0f);
                this.H.a = (((this.n - nm.M(16.0f)) - this.H.d.getWidth()) / 2.0f) + M;
                n61 n61Var2 = this.H;
                n61Var2.b = M4;
                int color = n61Var2.e.getColor();
                n61 n61Var3 = this.H;
                f6 = 8.0f;
                float f14 = height4;
                pxa.g(y92Var2, false, color, 0, n61Var3.g, 1, n61Var3.d, n61Var3.f, canvas, false);
                n61 n61Var4 = this.H;
                StaticLayout staticLayout3 = n61Var4.d;
                jn jnVar = n61Var4.h;
                ColorFilter N = y92Var2.N(textPaint22.getColor());
                y92Var = y92Var2;
                nn.drawAnimatedEmojis(canvas, staticLayout3, jnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, N);
                canvas2 = canvas;
                if (e >= f3 || this.L == null) {
                    z = false;
                    i3 = 2;
                } else {
                    canvas2.save();
                    if (this.G == null) {
                        this.G = new bl2((byte) 17);
                    }
                    canvas2.translate((-((this.n - nm.M(16.0f)) - this.H.d.getWidth())) / 2.0f, 0.0f);
                    RectF rectF5 = nm.P;
                    rectF5.set((this.I - this.L.c) + nm.M(8.0f), (this.J - this.K) - nm.M(6.0f), nm.M(6.0f) + this.I, this.J);
                    bl2 bl2Var = this.G;
                    float f15 = f3 - e;
                    Paint[] paintArr = (Paint[]) bl2Var.b;
                    z = false;
                    if (paintArr[0] == null) {
                        Paint paint2 = new Paint(1);
                        paintArr[0] = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paintArr[0].setShader((LinearGradient) bl2Var.c);
                    paintArr[0].setAlpha((int) (255.0f * f15));
                    canvas2.drawRect(rectF5, paintArr[0]);
                    rectF5.set((this.I - this.L.c) - nm.M(16.0f), (this.J - this.K) - nm.M(6.0f), (this.I - this.L.c) + nm.M(8.0f), this.J);
                    i3 = 2;
                    this.G.l(canvas2, rectF5, 2, f15);
                    rectF5.set(0.0f, f14 - nm.M(12.0f), y92Var.getWidth(), f14);
                    this.G.l(canvas2, rectF5, 3, (f3 - f15) * f15 * 4.0f);
                    canvas2.restore();
                }
                canvas2.restore();
                if (e < f3 && (qfeVar = this.L) != null) {
                    qfeVar.c((this.I - qfeVar.c) + nm.M(5.0f), (this.J - (this.K / 2.0f)) - nm.M(f3), f3 - e, this.H.e.getColor(), canvas2);
                }
            }
            canvas2.restore();
            y92Var.f0(this.k, this.l);
            float a2 = y92Var.getBounce().a(0.02f);
            canvas2.save();
            rectF = this.t;
            canvas2.scale(a2, a2, rectF.centerX(), rectF.centerY());
            staticLayout2 = this.M;
            wie wieVar2 = this.d;
            if (staticLayout2 != null) {
                canvas2.drawRoundRect(rectF, nm.M(15.0f), nm.M(15.0f), y92Var.Q(f3, i3));
                Paint dimPaint = y92Var.getDimPaint();
                if (dimPaint != null) {
                    canvas2.drawRoundRect(rectF, nm.M(15.0f), nm.M(15.0f), dimPaint);
                }
                if (A()) {
                    if (wieVar2 != null ? wieVar2.a() : aje.I.o()) {
                        i72 = 620756991;
                    }
                    Paint paint3 = this.b;
                    paint3.setColor(i72);
                    canvas2.drawRoundRect(rectF, nm.M(15.0f), nm.M(15.0f), paint3);
                }
                if (B()) {
                    this.V.rewind();
                    this.V.addRoundRect(rectF, nm.M(16.0f), nm.M(16.0f), Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.V);
                    if (this.W == null) {
                        i3b i3bVar = new i3b(10);
                        this.W = i3bVar;
                        i3bVar.N = 100;
                        i3bVar.I = z;
                        i3bVar.L = true;
                        i3bVar.G = z;
                        i3bVar.J = true;
                        i3bVar.H = true;
                        i3bVar.r = (byte) 1;
                        i3bVar.w = 0.98f;
                        i3bVar.v = 0.98f;
                        i3bVar.u = 0.98f;
                        i3bVar.g = z;
                        i3bVar.o = 0.0f;
                        i3bVar.x = (short) 750;
                        i3bVar.y = (short) 750;
                        i3bVar.c();
                        this.W.a.set(rectF);
                        this.W.b.set(rectF);
                        this.W.f();
                    }
                    i3b i3bVar2 = this.W;
                    i3bVar2.d(canvas2);
                    if (!i3bVar2.g) {
                        y92Var.invalidate();
                    }
                    canvas2.restore();
                } else {
                    y92Var.invalidate();
                }
            }
            z2 = xa7Var.q;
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
                    this.Y = new RadialProgressView(y92Var.getContext(), null);
                }
                int M8 = nm.M(16.0f);
                canvas2.save();
                float f16 = this.Z;
                canvas2.scale(f16, f16, rectF.centerX(), rectF.centerY());
                this.Y.setSize(M8);
                this.Y.setProgressColor(aje.v0(null, aje.Tc, z));
                this.Y.a(canvas2, rectF.centerX(), rectF.centerY());
                canvas2.restore();
            }
            if (this.Z != 1.0f && this.M != null) {
                canvas2.save();
                float f92 = 1.0f - this.Z;
                canvas2.scale(f92, f92, rectF.centerX(), rectF.centerY());
                canvas2.translate(!G() ? 0.0f : nm.M(f6), rectF.top + nm.M(7.0f));
                canvas2.translate(((this.n - nm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                this.M.draw(canvas2);
                canvas2.restore();
            }
            if (!xa7Var.r || D()) {
                if (this.a0 == null) {
                    qh6 qh6Var2 = new qh6(wieVar2);
                    this.a0 = qh6Var2;
                    qh6Var2.setCallback(y92Var);
                    qh6 qh6Var3 = this.a0;
                    qh6Var3.t = 2.0f;
                    qh6Var3.D = true;
                    qh6Var3.h(aje.q1(0.08f, -1), aje.q1(0.2f, -1), aje.q1(0.2f, -1), aje.q1(0.7f, -1));
                    this.a0.x.setStrokeWidth(nm.M(1.0f));
                }
                qh6 qh6Var4 = this.a0;
                qh6Var4.c = -1L;
                qh6Var4.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
            } else {
                qh6 qh6Var5 = this.a0;
                if (qh6Var5 != null) {
                    qh6Var5.f(rectF);
                    this.a0.k(16.0f);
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
            float M9 = nm.M(2.0f) + (this.n - nm.M(65.0f));
            float f17 = -nm.M(2.0f);
            y92Var.f0(this.k + M9, this.l + f17);
            Paint Q = y92Var.Q(1.0f, 1);
            canvas2.save();
            canvas2.translate(M9, f17);
            ColorFilter colorFilter = Q.getColorFilter();
            PathEffect pathEffect = Q.getPathEffect();
            boolean a3 = wieVar2 != null ? wieVar2.a() : aje.I.o();
            ColorMatrixColorFilter colorMatrixColorFilter = this.R;
            if (colorMatrixColorFilter == null || this.Q != a3) {
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.h(colorMatrix, a3 ? 0.1f : -0.08f);
                nm.i(colorMatrix, a3 ? 0.15f : 0.1f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                this.R = colorMatrixColorFilter2;
                this.Q = a3;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            Q.setColorFilter(colorMatrixColorFilter);
            Q.setPathEffect(this.S);
            canvas2.drawPath(this.T, Q);
            Q.setColorFilter(colorFilter);
            Q.setPathEffect(pathEffect);
            canvas2.rotate(45.0f, nm.M(40.43f), nm.M(24.56f));
            this.U.c(nm.M(40.43f) - (this.U.c / 2.0f), nm.M(26.0f), 1.0f, -1, canvas2);
            canvas.restore();
        }
    }

    @Override // o8
    public final void c() {
        n61 n61Var = this.H;
        if (n61Var != null) {
            nn.release(n61Var.i.a, n61Var.h);
        }
        R(true);
    }

    @Override // o8
    public final void d(RectF rectF) {
        n61 n61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 18 && !this.D && (n61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (n61Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override // o8
    public final float f(int i) {
        return i + nm.M(this.j ? 4.0f : 12.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r10.contains(r3, r4) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [o61] */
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
    @Override // o8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        ?? r1;
        boolean z;
        xa7 xa7Var = this.i;
        byte b = 0;
        if (xa7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        y92 y92Var = this.a;
        lm1 delegate = y92Var.getDelegate();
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
                n61 n61Var = this.H;
                boolean z3 = z2;
                if (n61Var != null) {
                    z3 = z2;
                    if (this.D) {
                        RectF rectF3 = nm.P;
                        float f3 = n61Var.a;
                        rectF3.set(f3, n61Var.b, n61Var.d.getWidth() + f3, this.H.b + r13.d.getHeight());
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
                    y92Var.t();
                }
            }
            r1 = 0;
        } else {
            if (motionEvent.getAction() != 2) {
                y92Var.m();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    View view = y92Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    y92Var.getBounce().c(false);
                    if (delegate != null && xa7Var.C != null && m()) {
                        delegate.M(y92Var, xa7Var.S1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(nm.M(24.0f));
                        return true;
                    }
                } else if (action2 == 2) {
                    n61 n61Var2 = this.H;
                    if (n61Var2 == null || !this.D) {
                        this.c0 = false;
                    } else {
                        RectF rectF4 = nm.P;
                        float f4 = n61Var2.a;
                        rectF4.set(f4, n61Var2.b, n61Var2.d.getWidth() + f4, this.H.b + r9.d.getHeight());
                        if (!rectF4.contains(x, y)) {
                            this.c0 = false;
                        }
                    }
                    r1 = 1;
                } else if (action2 == 3) {
                    this.c0 = false;
                    y92Var.getBounce().c(false);
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 == 1) {
                    this.b0 = false;
                    M(false);
                    I(xa7Var, delegate);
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
                        s(nm.M(16.0f));
                        return true;
                    }
                    K(xa7Var, delegate);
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
            n61 n61Var3 = this.H;
            if (n61Var3 != null && !n61Var3.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    pxa pxaVar = (pxa) obj;
                    Rect bounds = pxaVar.getBounds();
                    n61 n61Var4 = this.H;
                    if (bounds.contains((int) (x - n61Var4.a), (int) (y - n61Var4.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = pxaVar;
                        } else {
                            pxa pxaVar2 = this.e0;
                            if (pxaVar == pxaVar2) {
                                this.f0 = true;
                                n61 n61Var5 = this.H;
                                pxaVar2.q = new m61(this, n61Var5, b);
                                this.e0.j((int) (x - n61Var5.a), (int) (y - n61Var5.b), (float) Math.sqrt(Math.pow(n61Var5.d.getHeight(), 2.0d) + Math.pow(n61Var5.d.getWidth(), 2.0d)), false);
                                y92Var.invalidate();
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

    @Override // o8
    public final float getHeight() {
        return this.j ? this.p : this.n + this.r;
    }

    @Override // o8
    public final float getWidth() {
        return this.n;
    }

    @Override // o8
    public final void h() {
        n61 n61Var = this.H;
        if (n61Var != null) {
            n61Var.h = nn.update(0, (View) n61Var.i.a, false, n61Var.h, n61Var.d);
        }
        R(false);
    }

    @Override // o8
    public boolean i() {
        return true;
    }

    @Override // o8
    public int j() {
        return this.j ? nm.M(6.0f) : nm.M(14.0f) - this.m;
    }

    @Override // o8
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + nm.M(16.0f));
        if (charSequence != null) {
            float M = nm.M(z());
            TextPaint textPaint = this.f;
            textPaint.setTextSize(M);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new a3f(nm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            qfe qfeVar = new qfe(spannableStringBuilder, 10.0f, null);
            this.A = qfeVar;
            qfeVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - nm.M(12.0f), charSequence4);
        n61 n61Var = this.H;
        if (charSequence4 == null) {
            if (n61Var != null) {
                nn.release(n61Var.i.a, n61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (n61Var == null) {
                this.H = new n61(this);
            }
            try {
                charSequence4 = nz3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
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
                this.L = new qfe(ki6.M0(2131750143, null), textPaint2.getTextSize() / nm.p, nm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                n61 n61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                n61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new a3f(nm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.S("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
            this.S = new CornerPathEffect(nm.M(5.0f));
        }
        if (this.T == null) {
            Path path = new Path();
            this.T = path;
            t45.d(path, 1.35f, false);
        }
        qfe qfeVar2 = new qfe(str, i, nm.o());
        this.U = qfeVar2;
        qfeVar2.p = nm.M(62.0f);
    }

    public boolean p(Canvas canvas, xa7 xa7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, xa7 xa7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        om1 om1Var = this.a;
        lm1 delegate = om1Var.getDelegate();
        if (delegate != null) {
            delegate.k(om1Var);
            if (om1Var.getParent() instanceof kf9) {
                ((kf9) om1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(xa7 xa7Var) {
        return this.j ? nm.M(78.0f) : this.o;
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

    public float w(xa7 xa7Var) {
        if (nm.S1()) {
            return 1.0f;
        }
        int i = xa7Var.D;
        return (i == 18 || i == 30) ? 1.2f : 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return nm.M(13.0f);
    }

    public int z() {
        return 16;
    }

    @Override // o8
    public final void e(Canvas canvas) {
    }

    public void o(Canvas canvas) {
    }

    public int a(int i, CharSequence charSequence) {
        return i;
    }

    public void r(Canvas canvas, xa7 xa7Var) {
    }
}
