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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class h61 implements q8 {
    public vub A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final gn F;
    public lp3 G;
    public g61 H;
    public int I;
    public int J;
    public int K;
    public vub L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public h35 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public vub U;
    private final Path V;
    public z4b W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final ea2 a;
    public oh6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ayb d;
    public boolean d0;
    public final ImageReceiver e;
    public dza e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public bb7 i;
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

    public h61(ea2 ea2Var, int i, ayb aybVar) {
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
        this.a = ea2Var;
        this.c = i;
        this.d = aybVar;
        this.e = ea2Var.getPhotoImage();
        this.F = new gn(ea2Var, 0L, 320L, f73.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, ea2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, ea2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, ea2Var.getResources().getDisplayMetrics()));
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
        return this instanceof oz7;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(bb7 bb7Var) {
        return bb7Var.D == 31;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(bb7 bb7Var, im1 im1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(bb7 bb7Var, im1 im1Var) {
        ju5 ju5Var;
        if (im1Var == null) {
            return;
        }
        if (bb7Var.D == 21 && (ju5Var = (ju5) mj7.s1(this.c).p4.get(bb7Var.k.local_id)) != null && ju5Var.X != 1.0f) {
            ju5Var.a();
            return;
        }
        ea2 ea2Var = this.a;
        im1Var.s(ea2Var);
        ea2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof oz7);
    }

    public final void M(boolean z) {
        ea2 ea2Var = this.a;
        View view = ea2Var.E0;
        this.d0 = z;
        view.setPressed(z);
        ea2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        h35 h35Var = this.P;
        if (h35Var == null) {
            h35Var = new h35(this.d, this.a, false);
            this.P = h35Var;
        }
        h35Var.e((TL_stars.starGiftAttributeBackdrop) e7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.f((TL_stars.starGiftAttributePattern) e7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(bb7 bb7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.v0 = true;
        lqb f = ls3.f(document, eyb.U6, 0.3f, null);
        imageReceiver.M(0);
        tt5 b = tt5.b(document);
        Locale locale = Locale.US;
        this.e.d0(b, qs9.j(bb7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(bb7 bb7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.i0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        z4b z4bVar = this.W;
        if (z4bVar == null || z == z4bVar.g) {
            return;
        }
        z4bVar.g = z;
        if (z) {
            z4bVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.W.n.size(); i++) {
            y4b y4bVar = (y4b) this.W.n.get(i);
            y4bVar.a = (System.currentTimeMillis() - this.W.Q) + y4bVar.a;
        }
        this.a.invalidate();
    }

    public boolean S() {
        return false;
    }

    public void T(bb7 bb7Var) {
        if (bb7Var.D == 31) {
            this.n = Math.min(this.n, bm.M(192.0f));
            this.o = bm.M(78.0f);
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
        ea2 ea2Var;
        float f6;
        boolean z;
        RectF rectF;
        StaticLayout staticLayout2;
        boolean z2;
        float i4;
        g61 g61Var;
        vub vubVar;
        vub vubVar2;
        Paint paint;
        Canvas canvas2 = canvas;
        bb7 bb7Var = this.i;
        if (bb7Var != null) {
            float d = this.F.d(!this.D);
            d(this.s);
            float f7 = -(this.j ? bm.M(4.0f) : bm.M(12.0f));
            int i5 = this.o;
            int M5 = this.n - bm.M(106.0f);
            this.o = M5;
            boolean z3 = this.j;
            ea2 ea2Var2 = this.a;
            if (!z3) {
                i = 1;
                f = 2.0f;
                f2 = 10.0f;
                f3 = 1.0f;
                if (bb7Var.D == 25) {
                    i5 = (int) (M5 * (bm.R1() ? 1.0f : 1.2f));
                    Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - bm.M(22.0f), i5);
                } else if (bb7Var.t4()) {
                    Q((r3 - i5) / 2.0f, (this.n * 0.075f) + f7 + bm.M(2.0f), i5);
                } else {
                    int i6 = bb7Var.D;
                    i2 = this.o;
                    if (i6 == 30) {
                        i5 = (int) (i2 * 1.1f);
                        TLRPC.Message message = bb7Var.k;
                        if (message == null || (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - bm.M(12.0f), i5);
                        } else {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - bm.M(22.0f), i5);
                        }
                    } else {
                        Q((r2 - i2) / 2.0f, ((this.n * 0.075f) + f7) - bm.M(4.0f), i2);
                        i5 = i2;
                    }
                }
                textPaint = (TextPaint) ea2Var2.U("paintChatActionText");
                TextPaint textPaint2 = this.g;
                if (textPaint != null) {
                }
                if (this.P == null) {
                }
                f4 = 14.0f;
                q(canvas2, bb7Var);
                r(canvas2, bb7Var);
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
                    float j = vubVar2.j() + bm.M(12.0f);
                    float y = ds1.y(this.n - bm.M(16.0f), j, f, M);
                    float height = M2 + this.y.getHeight() + bm.M(f4);
                    paint = this.z;
                    if (paint == null) {
                    }
                    paint.setColor(!eyb.I.o() ? 285212671 : 268435456);
                    RectF rectF2 = bm.P;
                    rectF2.set(y, height - bm.M(8.0f), j + y, bm.M(8.0f) + height);
                    canvas2.drawRoundRect(rectF2, bm.M(8.0f), bm.M(8.0f), this.z);
                    this.A.c(y + bm.M(6.0f), height, 1.0f, -855638017, canvas2);
                    f5 += bm.M(24.0f);
                }
                M4 = f5 + bm.M(4.0f);
                if (bb7Var.D == 18) {
                }
                canvas2.save();
                canvas2.translate(M, M4);
                if (p(canvas2, bb7Var, M, M4)) {
                }
                i3 = 2;
                ea2Var = ea2Var2;
                f6 = 8.0f;
                z = false;
                canvas2.restore();
                ea2Var.f0(this.k, this.l);
                float a = ea2Var.getBounce().a(0.02f);
                canvas2.save();
                rectF = this.t;
                canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
                staticLayout2 = this.M;
                ayb aybVar = this.d;
                if (staticLayout2 != null) {
                }
                z2 = bb7Var.q;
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
                    canvas2.translate(!G() ? 0.0f : bm.M(f6), rectF.top + bm.M(7.0f));
                    canvas2.translate(((this.n - bm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                    this.M.draw(canvas2);
                    canvas2.restore();
                }
                if (bb7Var.r) {
                }
                if (this.a0 == null) {
                }
                oh6 oh6Var = this.a0;
                oh6Var.c = -1L;
                oh6Var.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
                canvas2.restore();
                if (this.T != null) {
                    return;
                } else {
                    return;
                }
            }
            i5 = t(bb7Var);
            float f10 = (this.n - i5) / 2.0f;
            float M6 = bm.M(16.0f);
            f2 = 10.0f;
            RectF rectF3 = ea2Var2.I0.F;
            f3 = 1.0f;
            float f11 = this.k + f10;
            i = 1;
            float f12 = this.l + M6;
            f = 2.0f;
            float f13 = i5;
            rectF3.set(f11, f12, f11 + f13, f13 + f12);
            if (C()) {
                f10 += bm.M(10.0f);
                M6 += bm.M(10.0f);
                i5 -= bm.M(20.0f);
            }
            Q(v() + f10, M6, Math.max(0, i5));
            if (C()) {
                i2 = bm.M(20.0f) + i5;
                i5 = i2;
            }
            textPaint = (TextPaint) ea2Var2.U("paintChatActionText");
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
                this.P.setBounds((int) (this.u - bm.M(13.33f)), (int) (this.v - bm.M(14.0f)), (int) (this.u + this.w + bm.M(13.33f)), (int) (this.v + this.x + bm.M(14.0f)));
                this.P.draw(canvas2);
            } else {
                f4 = 14.0f;
            }
            q(canvas2, bb7Var);
            r(canvas2, bb7Var);
            M = !G() ? 0.0f : bm.M(8.0f);
            if (this.j) {
                M2 = bm.M(4.0f) + (this.n * 0.075f) + f7 + this.o;
                if (bb7Var.t4()) {
                    M2 += bm.M(12.0f);
                } else if (bb7Var.D == 30) {
                    M2 -= bm.M(3.66f);
                }
            } else {
                int M7 = bm.M(16.0f);
                if (i5 > 0) {
                    M7 = (M7 << 1) + i5;
                }
                M2 = M7;
            }
            if (A()) {
                M2 -= bm.M(3.66f);
            }
            canvas2.save();
            canvas2.translate(M, M2);
            if (this.y == null) {
                canvas2.save();
                canvas2.translate(((this.n - bm.M(16.0f)) - this.y.getWidth()) / f, 0.0f);
                this.y.draw(canvas2);
                canvas2.restore();
                float height2 = this.y.getHeight() + M2;
                if (this.B != null) {
                    canvas2.save();
                    canvas2.translate(((this.n - bm.M(16.0f)) - this.B.getWidth()) / f, bm.M(4.0f) + this.y.getHeight());
                    this.B.draw(canvas2);
                    canvas2.restore();
                    height2 += bm.M(f2) + this.B.getHeight();
                }
                M3 = height2 + bm.M(bb7Var.D == 25 ? 6.0f : 0.0f);
            } else {
                M3 = M2 - bm.M(4.0f);
            }
            f5 = M3;
            canvas2.restore();
            staticLayout = this.y;
            int i72 = TLObject.FLAG_28;
            if (staticLayout != null && (vubVar2 = this.A) != null) {
                float j2 = vubVar2.j() + bm.M(12.0f);
                float y2 = ds1.y(this.n - bm.M(16.0f), j2, f, M);
                float height3 = M2 + this.y.getHeight() + bm.M(f4);
                paint = this.z;
                if (paint == null) {
                    paint = new Paint(i);
                    this.z = paint;
                }
                paint.setColor(!eyb.I.o() ? 285212671 : 268435456);
                RectF rectF22 = bm.P;
                rectF22.set(y2, height3 - bm.M(8.0f), j2 + y2, bm.M(8.0f) + height3);
                canvas2.drawRoundRect(rectF22, bm.M(8.0f), bm.M(8.0f), this.z);
                this.A.c(y2 + bm.M(6.0f), height3, 1.0f, -855638017, canvas2);
                f5 += bm.M(24.0f);
            }
            M4 = f5 + bm.M(4.0f);
            if (bb7Var.D == 18) {
                M4 += bm.M(2.0f);
            }
            canvas2.save();
            canvas2.translate(M, M4);
            if (!p(canvas2, bb7Var, M, M4) || (g61Var = this.H) == null) {
                i3 = 2;
                ea2Var = ea2Var2;
                f6 = 8.0f;
                z = false;
            } else {
                float height4 = g61Var.d.getHeight();
                if (d < f3) {
                    height4 = bm.U1(this.E, height4, d);
                    RectF rectF4 = bm.P;
                    rectF4.set(0.0f, -bm.M(20.0f), ea2Var2.getWidth(), height4);
                    canvas2.saveLayerAlpha(rectF4, sv7.d4, 31);
                } else {
                    canvas2.save();
                }
                canvas2.translate(((this.n - bm.M(16.0f)) - this.H.d.getWidth()) / 2.0f, 0.0f);
                this.H.a = (((this.n - bm.M(16.0f)) - this.H.d.getWidth()) / 2.0f) + M;
                g61 g61Var2 = this.H;
                g61Var2.b = M4;
                int color = g61Var2.e.getColor();
                g61 g61Var3 = this.H;
                f6 = 8.0f;
                float f14 = height4;
                dza.g(ea2Var2, false, color, 0, g61Var3.g, 1, g61Var3.d, g61Var3.f, canvas, false);
                g61 g61Var4 = this.H;
                StaticLayout staticLayout3 = g61Var4.d;
                xm xmVar = g61Var4.h;
                ColorFilter P = ea2Var2.P(textPaint22.getColor());
                ea2Var = ea2Var2;
                bn.drawAnimatedEmojis(canvas, staticLayout3, xmVar, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, P);
                canvas2 = canvas;
                if (d >= f3 || this.L == null) {
                    z = false;
                    i3 = 2;
                } else {
                    canvas2.save();
                    if (this.G == null) {
                        this.G = new lp3((byte) 8);
                    }
                    canvas2.translate((-((this.n - bm.M(16.0f)) - this.H.d.getWidth())) / 2.0f, 0.0f);
                    RectF rectF5 = bm.P;
                    rectF5.set((this.I - this.L.c) + bm.M(8.0f), (this.J - this.K) - bm.M(6.0f), bm.M(6.0f) + this.I, this.J);
                    lp3 lp3Var = this.G;
                    float f15 = f3 - d;
                    Paint[] paintArr = (Paint[]) lp3Var.b;
                    z = false;
                    if (paintArr[0] == null) {
                        Paint paint2 = new Paint(1);
                        paintArr[0] = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paintArr[0].setShader((LinearGradient) lp3Var.c);
                    paintArr[0].setAlpha((int) (255.0f * f15));
                    canvas2.drawRect(rectF5, paintArr[0]);
                    rectF5.set((this.I - this.L.c) - bm.M(16.0f), (this.J - this.K) - bm.M(6.0f), (this.I - this.L.c) + bm.M(8.0f), this.J);
                    i3 = 2;
                    this.G.q(canvas2, rectF5, 2, f15);
                    rectF5.set(0.0f, f14 - bm.M(12.0f), ea2Var.getWidth(), f14);
                    this.G.q(canvas2, rectF5, 3, (f3 - f15) * f15 * 4.0f);
                    canvas2.restore();
                }
                canvas2.restore();
                if (d < f3 && (vubVar = this.L) != null) {
                    vubVar.c((this.I - vubVar.c) + bm.M(5.0f), (this.J - (this.K / 2.0f)) - bm.M(f3), f3 - d, this.H.e.getColor(), canvas2);
                }
            }
            canvas2.restore();
            ea2Var.f0(this.k, this.l);
            float a2 = ea2Var.getBounce().a(0.02f);
            canvas2.save();
            rectF = this.t;
            canvas2.scale(a2, a2, rectF.centerX(), rectF.centerY());
            staticLayout2 = this.M;
            ayb aybVar2 = this.d;
            if (staticLayout2 != null) {
                canvas2.drawRoundRect(rectF, bm.M(15.0f), bm.M(15.0f), ea2Var.S(f3, i3));
                Paint dimPaint = ea2Var.getDimPaint();
                if (dimPaint != null) {
                    canvas2.drawRoundRect(rectF, bm.M(15.0f), bm.M(15.0f), dimPaint);
                }
                if (A()) {
                    if (aybVar2 != null ? aybVar2.a() : eyb.I.o()) {
                        i72 = 620756991;
                    }
                    Paint paint3 = this.b;
                    paint3.setColor(i72);
                    canvas2.drawRoundRect(rectF, bm.M(15.0f), bm.M(15.0f), paint3);
                }
                if (B()) {
                    this.V.rewind();
                    this.V.addRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.V);
                    if (this.W == null) {
                        z4b z4bVar = new z4b(10);
                        this.W = z4bVar;
                        z4bVar.N = 100;
                        z4bVar.I = z;
                        z4bVar.L = true;
                        z4bVar.G = z;
                        z4bVar.J = true;
                        z4bVar.H = true;
                        z4bVar.r = (byte) 1;
                        z4bVar.w = 0.98f;
                        z4bVar.v = 0.98f;
                        z4bVar.u = 0.98f;
                        z4bVar.g = z;
                        z4bVar.o = 0.0f;
                        z4bVar.x = (short) 750;
                        z4bVar.y = (short) 750;
                        z4bVar.c();
                        this.W.a.set(rectF);
                        this.W.b.set(rectF);
                        this.W.f();
                    }
                    z4b z4bVar2 = this.W;
                    z4bVar2.d(canvas2);
                    if (!z4bVar2.g) {
                        ea2Var.invalidate();
                    }
                    canvas2.restore();
                } else {
                    ea2Var.invalidate();
                }
            }
            z2 = bb7Var.q;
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
                    this.Y = new RadialProgressView(ea2Var.getContext(), null);
                }
                int M8 = bm.M(16.0f);
                canvas2.save();
                float f16 = this.Z;
                canvas2.scale(f16, f16, rectF.centerX(), rectF.centerY());
                this.Y.setSize(M8);
                this.Y.setProgressColor(eyb.v0(null, eyb.Tc, z));
                this.Y.a(canvas2, rectF.centerX(), rectF.centerY());
                canvas2.restore();
            }
            if (this.Z != 1.0f && this.M != null) {
                canvas2.save();
                float f92 = 1.0f - this.Z;
                canvas2.scale(f92, f92, rectF.centerX(), rectF.centerY());
                canvas2.translate(!G() ? 0.0f : bm.M(f6), rectF.top + bm.M(7.0f));
                canvas2.translate(((this.n - bm.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                this.M.draw(canvas2);
                canvas2.restore();
            }
            if (!bb7Var.r || D()) {
                if (this.a0 == null) {
                    oh6 oh6Var2 = new oh6(aybVar2);
                    this.a0 = oh6Var2;
                    oh6Var2.setCallback(ea2Var);
                    oh6 oh6Var3 = this.a0;
                    oh6Var3.t = 2.0f;
                    oh6Var3.D = true;
                    oh6Var3.h(eyb.p1(0.08f, -1), eyb.p1(0.2f, -1), eyb.p1(0.2f, -1), eyb.p1(0.7f, -1));
                    this.a0.x.setStrokeWidth(bm.M(1.0f));
                }
                oh6 oh6Var4 = this.a0;
                oh6Var4.c = -1L;
                oh6Var4.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
            } else {
                oh6 oh6Var5 = this.a0;
                if (oh6Var5 != null) {
                    oh6Var5.f(rectF);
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
            float M9 = bm.M(2.0f) + (this.n - bm.M(65.0f));
            float f17 = -bm.M(2.0f);
            ea2Var.f0(this.k + M9, this.l + f17);
            Paint S = ea2Var.S(1.0f, 1);
            canvas2.save();
            canvas2.translate(M9, f17);
            ColorFilter colorFilter = S.getColorFilter();
            PathEffect pathEffect = S.getPathEffect();
            boolean a3 = aybVar2 != null ? aybVar2.a() : eyb.I.o();
            ColorMatrixColorFilter colorMatrixColorFilter = this.R;
            if (colorMatrixColorFilter == null || this.Q != a3) {
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.h(colorMatrix, a3 ? 0.1f : -0.08f);
                bm.i(colorMatrix, a3 ? 0.15f : 0.1f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                this.R = colorMatrixColorFilter2;
                this.Q = a3;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            S.setColorFilter(colorMatrixColorFilter);
            S.setPathEffect(this.S);
            canvas2.drawPath(this.T, S);
            S.setColorFilter(colorFilter);
            S.setPathEffect(pathEffect);
            canvas2.rotate(45.0f, bm.M(40.43f), bm.M(24.56f));
            this.U.c(bm.M(40.43f) - (this.U.c / 2.0f), bm.M(26.0f), 1.0f, -1, canvas2);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        g61 g61Var = this.H;
        if (g61Var != null) {
            bn.release(g61Var.i.a, g61Var.h);
        }
        R(true);
    }

    @Override // q8
    public final void d(RectF rectF) {
        g61 g61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        bb7 bb7Var = this.i;
        if (bb7Var != null && bb7Var.D == 18 && !this.D && (g61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.d(!this.D)) * (g61Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override // q8
    public final float f(int i) {
        return i + bm.M(this.j ? 4.0f : 12.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r10.contains(r3, r4) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [h61] */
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
        bb7 bb7Var = this.i;
        byte b = 0;
        if (bb7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        ea2 ea2Var = this.a;
        im1 delegate = ea2Var.getDelegate();
        int action = motionEvent.getAction();
        ImageReceiver imageReceiver = this.e;
        RectF rectF = this.t;
        RectF rectF2 = this.s;
        if (action == 0) {
            if (delegate != null) {
                if (imageReceiver.H(this.k + x, this.l + y)) {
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
                g61 g61Var = this.H;
                boolean z3 = z2;
                if (g61Var != null) {
                    z3 = z2;
                    if (this.D) {
                        RectF rectF3 = bm.P;
                        float f3 = g61Var.a;
                        rectF3.set(f3, g61Var.b, g61Var.d.getWidth() + f3, this.H.b + r13.d.getHeight());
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
                    ea2Var.v();
                }
            }
            r1 = 0;
        } else {
            if (motionEvent.getAction() != 2) {
                ea2Var.n();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    View view = ea2Var.E0;
                    this.c0 = false;
                    view.setPressed(false);
                    ea2Var.getBounce().c(false);
                    if (delegate != null && bb7Var.C != null && m()) {
                        delegate.z(ea2Var, bb7Var.O1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(bm.M(24.0f));
                        return true;
                    }
                } else if (action2 == 2) {
                    g61 g61Var2 = this.H;
                    if (g61Var2 == null || !this.D) {
                        this.c0 = false;
                    } else {
                        RectF rectF4 = bm.P;
                        float f4 = g61Var2.a;
                        rectF4.set(f4, g61Var2.b, g61Var2.d.getWidth() + f4, this.H.b + r9.d.getHeight());
                        if (!rectF4.contains(x, y)) {
                            this.c0 = false;
                        }
                    }
                    r1 = 1;
                } else if (action2 == 3) {
                    this.c0 = false;
                    ea2Var.getBounce().c(false);
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 == 1) {
                    this.b0 = false;
                    M(false);
                    I(bb7Var, delegate);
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
                        s(bm.M(16.0f));
                        return true;
                    }
                    K(bb7Var, delegate);
                } else if (action4 != 2) {
                    if (action4 == 3) {
                        this.b0 = false;
                    }
                } else if (this.j) {
                    if (!rectF2.contains(x, y)) {
                        this.b0 = false;
                    }
                } else if (!imageReceiver.H(this.k + x, this.l + y)) {
                    this.b0 = false;
                }
            }
            r1 = 0;
        }
        if (r1 == 0 && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            g61 g61Var3 = this.H;
            if (g61Var3 != null && !g61Var3.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    dza dzaVar = (dza) obj;
                    Rect bounds = dzaVar.getBounds();
                    g61 g61Var4 = this.H;
                    if (bounds.contains((int) (x - g61Var4.a), (int) (y - g61Var4.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = dzaVar;
                        } else {
                            dza dzaVar2 = this.e0;
                            if (dzaVar == dzaVar2) {
                                this.f0 = true;
                                g61 g61Var5 = this.H;
                                dzaVar2.q = new f61(this, g61Var5, b);
                                this.e0.j((int) (x - g61Var5.a), (int) (y - g61Var5.b), (float) Math.sqrt(Math.pow(g61Var5.d.getHeight(), 2.0d) + Math.pow(g61Var5.d.getWidth(), 2.0d)), false);
                                ea2Var.invalidate();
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
        g61 g61Var = this.H;
        if (g61Var != null) {
            g61Var.h = bn.update(0, (View) g61Var.i.a, false, g61Var.h, g61Var.d);
        }
        R(false);
    }

    @Override // q8
    public boolean i() {
        return true;
    }

    @Override // q8
    public int j() {
        return this.j ? bm.M(6.0f) : bm.M(14.0f) - this.m;
    }

    @Override // q8
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + bm.M(16.0f));
        if (charSequence != null) {
            float M = bm.M(z());
            TextPaint textPaint = this.f;
            textPaint.setTextSize(M);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new fic(bm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            vub vubVar = new vub(spannableStringBuilder, 10.0f, null);
            this.A = vubVar;
            vubVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - bm.M(12.0f), charSequence4);
        g61 g61Var = this.H;
        if (charSequence4 == null) {
            if (g61Var != null) {
                bn.release(g61Var.i.a, g61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (g61Var == null) {
                this.H = new g61(this);
            }
            try {
                charSequence4 = ry3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (!z || this.H.d.getLineCount() <= 3) {
                this.D = false;
                this.F.f(true, true);
                this.E = 0;
            } else {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new vub(ii6.M0(2131750214, null), textPaint2.getTextSize() / bm.p, bm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                g61 g61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                g61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new fic(bm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.U("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
            this.S = new CornerPathEffect(bm.M(5.0f));
        }
        if (this.T == null) {
            Path path = new Path();
            this.T = path;
            n35.d(path, 1.35f, false);
        }
        vub vubVar2 = new vub(str, i, bm.o());
        this.U = vubVar2;
        vubVar2.p = bm.M(62.0f);
    }

    public boolean p(Canvas canvas, bb7 bb7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, bb7 bb7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.h(canvas, null);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        lm1 lm1Var = this.a;
        im1 delegate = lm1Var.getDelegate();
        if (delegate != null) {
            delegate.n(lm1Var);
            if (lm1Var.getParent() instanceof eg9) {
                ((eg9) lm1Var.getParent()).B0(0, height + i, null);
            }
        }
    }

    public int t(bb7 bb7Var) {
        return this.j ? bm.M(78.0f) : this.o;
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

    public float w(bb7 bb7Var) {
        if (bm.R1()) {
            return 1.0f;
        }
        int i = bb7Var.D;
        return (i == 18 || i == 30) ? 1.2f : 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return bm.M(13.0f);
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

    public void r(Canvas canvas, bb7 bb7Var) {
    }
}
