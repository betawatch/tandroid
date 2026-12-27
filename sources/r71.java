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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class r71 implements q8 {
    public vmd A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final go F;
    public s63 G;
    public q71 H;
    public int I;
    public int J;
    public int K;
    public vmd L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public n85 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public vmd U;
    private final Path V;
    public ndb W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final zb2 a;
    public un6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final bqd d;
    public boolean d0;
    public final ImageReceiver e;
    public s7b e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public hh7 i;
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

    public r71(zb2 zb2Var, int i, bqd bqdVar) {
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
        this.a = zb2Var;
        this.c = i;
        this.d = bqdVar;
        this.e = zb2Var.getPhotoImage();
        this.F = new go(zb2Var, 0L, 320L, c93.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, zb2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, zb2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, zb2Var.getResources().getDisplayMetrics()));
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
        return this instanceof n68;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(hh7 hh7Var) {
        return hh7Var.D == 31;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(hh7 hh7Var, vn1 vn1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(hh7 hh7Var, vn1 vn1Var) {
        c06 c06Var;
        if (vn1Var == null) {
            return;
        }
        if (hh7Var.D == 21 && (c06Var = (c06) wp7.w1(this.c).t4.get(hh7Var.k.local_id)) != null && c06Var.a0 != 1.0f) {
            c06Var.a();
            return;
        }
        zb2 zb2Var = this.a;
        vn1Var.p(zb2Var);
        zb2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof n68);
    }

    public final void M(boolean z) {
        zb2 zb2Var = this.a;
        View view = zb2Var.H0;
        this.d0 = z;
        view.setPressed(z);
        zb2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        n85 n85Var = this.P;
        if (n85Var == null) {
            n85Var = new n85(this.d, this.a, false);
            this.P = n85Var;
        }
        n85Var.d((TL_stars.starGiftAttributeBackdrop) tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.e((TL_stars.starGiftAttributePattern) tfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(hh7 hh7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        czb f = aw3.f(document, fqd.U6, 0.3f, null);
        imageReceiver.L(0);
        mz5 b = mz5.b(document);
        Locale locale = Locale.US;
        this.e.c0(b, uwb.i(hh7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(hh7 hh7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.h0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        ndb ndbVar = this.W;
        if (ndbVar == null || z == ndbVar.g) {
            return;
        }
        ndbVar.g = z;
        if (z) {
            ndbVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.W.n.size(); i++) {
            mdb mdbVar = (mdb) this.W.n.get(i);
            mdbVar.a = (System.currentTimeMillis() - this.W.Q) + mdbVar.a;
        }
        this.a.invalidate();
    }

    public boolean S() {
        return false;
    }

    public void T(hh7 hh7Var) {
        if (hh7Var.D == 31) {
            this.n = Math.min(this.n, an.M(192.0f));
            this.o = an.M(78.0f);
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
        zb2 zb2Var;
        float f6;
        boolean z;
        RectF rectF;
        StaticLayout staticLayout2;
        boolean z2;
        float i4;
        q71 q71Var;
        vmd vmdVar;
        vmd vmdVar2;
        Paint paint;
        Canvas canvas2 = canvas;
        hh7 hh7Var = this.i;
        if (hh7Var != null) {
            float e = this.F.e(!this.D);
            d(this.s);
            float f7 = -(this.j ? an.M(4.0f) : an.M(12.0f));
            int i5 = this.o;
            int M5 = this.n - an.M(106.0f);
            this.o = M5;
            boolean z3 = this.j;
            zb2 zb2Var2 = this.a;
            if (!z3) {
                i = 1;
                f = 2.0f;
                f2 = 10.0f;
                f3 = 1.0f;
                if (hh7Var.D == 25) {
                    i5 = (int) (M5 * (an.S1() ? 1.0f : 1.2f));
                    Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - an.M(22.0f), i5);
                } else if (hh7Var.D4()) {
                    Q((r3 - i5) / 2.0f, (this.n * 0.075f) + f7 + an.M(2.0f), i5);
                } else {
                    int i6 = hh7Var.D;
                    i2 = this.o;
                    if (i6 == 30) {
                        i5 = (int) (i2 * 1.1f);
                        TLRPC.Message message = hh7Var.k;
                        if (message == null || (message.action instanceof TLRPC.TL_messageActionStarGift)) {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - an.M(12.0f), i5);
                        } else {
                            Q((r3 - i5) / 2.0f, ((this.n * 0.075f) + f7) - an.M(22.0f), i5);
                        }
                    } else {
                        Q((r2 - i2) / 2.0f, ((this.n * 0.075f) + f7) - an.M(4.0f), i2);
                        i5 = i2;
                    }
                }
                textPaint = (TextPaint) zb2Var2.Q("paintChatActionText");
                TextPaint textPaint2 = this.g;
                if (textPaint != null) {
                }
                if (this.P == null) {
                }
                f4 = 14.0f;
                q(canvas2, hh7Var);
                r(canvas2, hh7Var);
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
                    float j = vmdVar2.j() + an.M(12.0f);
                    float x = wr1.x(this.n - an.M(16.0f), j, f, M);
                    float height = M2 + this.y.getHeight() + an.M(f4);
                    paint = this.z;
                    if (paint == null) {
                    }
                    paint.setColor(!fqd.I.o() ? 285212671 : 268435456);
                    RectF rectF2 = an.P;
                    rectF2.set(x, height - an.M(8.0f), j + x, an.M(8.0f) + height);
                    canvas2.drawRoundRect(rectF2, an.M(8.0f), an.M(8.0f), this.z);
                    this.A.c(x + an.M(6.0f), height, 1.0f, -855638017, canvas2);
                    f5 += an.M(24.0f);
                }
                M4 = f5 + an.M(4.0f);
                if (hh7Var.D == 18) {
                }
                canvas2.save();
                canvas2.translate(M, M4);
                if (p(canvas2, hh7Var, M, M4)) {
                }
                i3 = 2;
                zb2Var = zb2Var2;
                f6 = 8.0f;
                z = false;
                canvas2.restore();
                zb2Var.d0(this.k, this.l);
                float a = zb2Var.getBounce().a(0.02f);
                canvas2.save();
                rectF = this.t;
                canvas2.scale(a, a, rectF.centerX(), rectF.centerY());
                staticLayout2 = this.M;
                bqd bqdVar = this.d;
                if (staticLayout2 != null) {
                }
                z2 = hh7Var.q;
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
                    canvas2.translate(!G() ? 0.0f : an.M(f6), rectF.top + an.M(7.0f));
                    canvas2.translate(((this.n - an.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                    this.M.draw(canvas2);
                    canvas2.restore();
                }
                if (hh7Var.r) {
                }
                if (this.a0 == null) {
                }
                un6 un6Var = this.a0;
                un6Var.c = -1L;
                un6Var.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
                canvas2.restore();
                if (this.T != null) {
                    return;
                } else {
                    return;
                }
            }
            i5 = t(hh7Var);
            float f10 = (this.n - i5) / 2.0f;
            float M6 = an.M(16.0f);
            f2 = 10.0f;
            RectF rectF3 = zb2Var2.L0.F;
            f3 = 1.0f;
            float f11 = this.k + f10;
            i = 1;
            float f12 = this.l + M6;
            f = 2.0f;
            float f13 = i5;
            rectF3.set(f11, f12, f11 + f13, f13 + f12);
            if (C()) {
                f10 += an.M(10.0f);
                M6 += an.M(10.0f);
                i5 -= an.M(20.0f);
            }
            Q(v() + f10, M6, Math.max(0, i5));
            if (C()) {
                i2 = an.M(20.0f) + i5;
                i5 = i2;
            }
            textPaint = (TextPaint) zb2Var2.Q("paintChatActionText");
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
                this.P.setBounds((int) (this.u - an.M(13.33f)), (int) (this.v - an.M(14.0f)), (int) (this.u + this.w + an.M(13.33f)), (int) (this.v + this.x + an.M(14.0f)));
                this.P.draw(canvas2);
            } else {
                f4 = 14.0f;
            }
            q(canvas2, hh7Var);
            r(canvas2, hh7Var);
            M = !G() ? 0.0f : an.M(8.0f);
            if (this.j) {
                M2 = an.M(4.0f) + (this.n * 0.075f) + f7 + this.o;
                if (hh7Var.D4()) {
                    M2 += an.M(12.0f);
                } else if (hh7Var.D == 30) {
                    M2 -= an.M(3.66f);
                }
            } else {
                int M7 = an.M(16.0f);
                if (i5 > 0) {
                    M7 = (M7 << 1) + i5;
                }
                M2 = M7;
            }
            if (A()) {
                M2 -= an.M(3.66f);
            }
            canvas2.save();
            canvas2.translate(M, M2);
            if (this.y == null) {
                canvas2.save();
                canvas2.translate(((this.n - an.M(16.0f)) - this.y.getWidth()) / f, 0.0f);
                this.y.draw(canvas2);
                canvas2.restore();
                float height2 = this.y.getHeight() + M2;
                if (this.B != null) {
                    canvas2.save();
                    canvas2.translate(((this.n - an.M(16.0f)) - this.B.getWidth()) / f, an.M(4.0f) + this.y.getHeight());
                    this.B.draw(canvas2);
                    canvas2.restore();
                    height2 += an.M(f2) + this.B.getHeight();
                }
                M3 = height2 + an.M(hh7Var.D == 25 ? 6.0f : 0.0f);
            } else {
                M3 = M2 - an.M(4.0f);
            }
            f5 = M3;
            canvas2.restore();
            staticLayout = this.y;
            int i72 = TLObject.FLAG_28;
            if (staticLayout != null && (vmdVar2 = this.A) != null) {
                float j2 = vmdVar2.j() + an.M(12.0f);
                float x2 = wr1.x(this.n - an.M(16.0f), j2, f, M);
                float height3 = M2 + this.y.getHeight() + an.M(f4);
                paint = this.z;
                if (paint == null) {
                    paint = new Paint(i);
                    this.z = paint;
                }
                paint.setColor(!fqd.I.o() ? 285212671 : 268435456);
                RectF rectF22 = an.P;
                rectF22.set(x2, height3 - an.M(8.0f), j2 + x2, an.M(8.0f) + height3);
                canvas2.drawRoundRect(rectF22, an.M(8.0f), an.M(8.0f), this.z);
                this.A.c(x2 + an.M(6.0f), height3, 1.0f, -855638017, canvas2);
                f5 += an.M(24.0f);
            }
            M4 = f5 + an.M(4.0f);
            if (hh7Var.D == 18) {
                M4 += an.M(2.0f);
            }
            canvas2.save();
            canvas2.translate(M, M4);
            if (!p(canvas2, hh7Var, M, M4) || (q71Var = this.H) == null) {
                i3 = 2;
                zb2Var = zb2Var2;
                f6 = 8.0f;
                z = false;
            } else {
                float height4 = q71Var.d.getHeight();
                if (e < f3) {
                    height4 = an.V1(this.E, height4, e);
                    RectF rectF4 = an.P;
                    rectF4.set(0.0f, -an.M(20.0f), zb2Var2.getWidth(), height4);
                    canvas2.saveLayerAlpha(rectF4, q28.d4, 31);
                } else {
                    canvas2.save();
                }
                canvas2.translate(((this.n - an.M(16.0f)) - this.H.d.getWidth()) / 2.0f, 0.0f);
                this.H.a = (((this.n - an.M(16.0f)) - this.H.d.getWidth()) / 2.0f) + M;
                q71 q71Var2 = this.H;
                q71Var2.b = M4;
                int color = q71Var2.e.getColor();
                q71 q71Var3 = this.H;
                f6 = 8.0f;
                float f14 = height4;
                s7b.g(zb2Var2, false, color, 0, q71Var3.g, 1, q71Var3.d, q71Var3.f, canvas, false);
                q71 q71Var4 = this.H;
                StaticLayout staticLayout3 = q71Var4.d;
                wn wnVar = q71Var4.h;
                ColorFilter J = zb2Var2.J(textPaint22.getColor());
                zb2Var = zb2Var2;
                ao.drawAnimatedEmojis(canvas, staticLayout3, wnVar, 0.0f, null, 0.0f, 0.0f, 0.0f, 1.0f, J);
                canvas2 = canvas;
                if (e >= f3 || this.L == null) {
                    z = false;
                    i3 = 2;
                } else {
                    canvas2.save();
                    if (this.G == null) {
                        this.G = new s63((byte) 13);
                    }
                    canvas2.translate((-((this.n - an.M(16.0f)) - this.H.d.getWidth())) / 2.0f, 0.0f);
                    RectF rectF5 = an.P;
                    rectF5.set((this.I - this.L.c) + an.M(8.0f), (this.J - this.K) - an.M(6.0f), an.M(6.0f) + this.I, this.J);
                    s63 s63Var = this.G;
                    float f15 = f3 - e;
                    Paint[] paintArr = (Paint[]) s63Var.b;
                    z = false;
                    if (paintArr[0] == null) {
                        Paint paint2 = new Paint(1);
                        paintArr[0] = paint2;
                        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                    }
                    paintArr[0].setShader((LinearGradient) s63Var.c);
                    paintArr[0].setAlpha((int) (255.0f * f15));
                    canvas2.drawRect(rectF5, paintArr[0]);
                    rectF5.set((this.I - this.L.c) - an.M(16.0f), (this.J - this.K) - an.M(6.0f), (this.I - this.L.c) + an.M(8.0f), this.J);
                    i3 = 2;
                    this.G.l(canvas2, rectF5, 2, f15);
                    rectF5.set(0.0f, f14 - an.M(12.0f), zb2Var.getWidth(), f14);
                    this.G.l(canvas2, rectF5, 3, (f3 - f15) * f15 * 4.0f);
                    canvas2.restore();
                }
                canvas2.restore();
                if (e < f3 && (vmdVar = this.L) != null) {
                    vmdVar.c((this.I - vmdVar.c) + an.M(5.0f), (this.J - (this.K / 2.0f)) - an.M(f3), f3 - e, this.H.e.getColor(), canvas2);
                }
            }
            canvas2.restore();
            zb2Var.d0(this.k, this.l);
            float a2 = zb2Var.getBounce().a(0.02f);
            canvas2.save();
            rectF = this.t;
            canvas2.scale(a2, a2, rectF.centerX(), rectF.centerY());
            staticLayout2 = this.M;
            bqd bqdVar2 = this.d;
            if (staticLayout2 != null) {
                canvas2.drawRoundRect(rectF, an.M(15.0f), an.M(15.0f), zb2Var.M(f3, i3));
                Paint dimPaint = zb2Var.getDimPaint();
                if (dimPaint != null) {
                    canvas2.drawRoundRect(rectF, an.M(15.0f), an.M(15.0f), dimPaint);
                }
                if (A()) {
                    if (bqdVar2 != null ? bqdVar2.a() : fqd.I.o()) {
                        i72 = 620756991;
                    }
                    Paint paint3 = this.b;
                    paint3.setColor(i72);
                    canvas2.drawRoundRect(rectF, an.M(15.0f), an.M(15.0f), paint3);
                }
                if (B()) {
                    this.V.rewind();
                    this.V.addRoundRect(rectF, an.M(16.0f), an.M(16.0f), Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.V);
                    if (this.W == null) {
                        ndb ndbVar = new ndb(10);
                        this.W = ndbVar;
                        ndbVar.N = 100;
                        ndbVar.I = z;
                        ndbVar.L = true;
                        ndbVar.G = z;
                        ndbVar.J = true;
                        ndbVar.H = true;
                        ndbVar.r = (byte) 1;
                        ndbVar.w = 0.98f;
                        ndbVar.v = 0.98f;
                        ndbVar.u = 0.98f;
                        ndbVar.g = z;
                        ndbVar.o = 0.0f;
                        ndbVar.x = (short) 750;
                        ndbVar.y = (short) 750;
                        ndbVar.c();
                        this.W.a.set(rectF);
                        this.W.b.set(rectF);
                        this.W.f();
                    }
                    ndb ndbVar2 = this.W;
                    ndbVar2.d(canvas2);
                    if (!ndbVar2.g) {
                        zb2Var.invalidate();
                    }
                    canvas2.restore();
                } else {
                    zb2Var.invalidate();
                }
            }
            z2 = hh7Var.q;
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
                    this.Y = new RadialProgressView(zb2Var.getContext(), null);
                }
                int M8 = an.M(16.0f);
                canvas2.save();
                float f16 = this.Z;
                canvas2.scale(f16, f16, rectF.centerX(), rectF.centerY());
                this.Y.setSize(M8);
                this.Y.setProgressColor(fqd.v0(null, fqd.Tc, z));
                this.Y.a(canvas2, rectF.centerX(), rectF.centerY());
                canvas2.restore();
            }
            if (this.Z != 1.0f && this.M != null) {
                canvas2.save();
                float f92 = 1.0f - this.Z;
                canvas2.scale(f92, f92, rectF.centerX(), rectF.centerY());
                canvas2.translate(!G() ? 0.0f : an.M(f6), rectF.top + an.M(7.0f));
                canvas2.translate(((this.n - an.M(16.0f)) - this.M.getWidth()) / 2.0f, 0.0f);
                this.M.draw(canvas2);
                canvas2.restore();
            }
            if (!hh7Var.r || D()) {
                if (this.a0 == null) {
                    un6 un6Var2 = new un6(bqdVar2);
                    this.a0 = un6Var2;
                    un6Var2.setCallback(zb2Var);
                    un6 un6Var3 = this.a0;
                    un6Var3.t = 2.0f;
                    un6Var3.D = true;
                    un6Var3.h(fqd.q1(0.08f, -1), fqd.q1(0.2f, -1), fqd.q1(0.2f, -1), fqd.q1(0.7f, -1));
                    this.a0.x.setStrokeWidth(an.M(1.0f));
                }
                un6 un6Var4 = this.a0;
                un6Var4.c = -1L;
                un6Var4.f(rectF);
                this.a0.k(16.0f);
                this.a0.draw(canvas2);
            } else {
                un6 un6Var5 = this.a0;
                if (un6Var5 != null) {
                    un6Var5.f(rectF);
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
            float M9 = an.M(2.0f) + (this.n - an.M(65.0f));
            float f17 = -an.M(2.0f);
            zb2Var.d0(this.k + M9, this.l + f17);
            Paint M10 = zb2Var.M(1.0f, 1);
            canvas2.save();
            canvas2.translate(M9, f17);
            ColorFilter colorFilter = M10.getColorFilter();
            PathEffect pathEffect = M10.getPathEffect();
            boolean a3 = bqdVar2 != null ? bqdVar2.a() : fqd.I.o();
            ColorMatrixColorFilter colorMatrixColorFilter = this.R;
            if (colorMatrixColorFilter == null || this.Q != a3) {
                ColorMatrix colorMatrix = new ColorMatrix();
                an.h(colorMatrix, a3 ? 0.1f : -0.08f);
                an.i(colorMatrix, a3 ? 0.15f : 0.1f);
                ColorMatrixColorFilter colorMatrixColorFilter2 = new ColorMatrixColorFilter(colorMatrix);
                this.R = colorMatrixColorFilter2;
                this.Q = a3;
                colorMatrixColorFilter = colorMatrixColorFilter2;
            }
            M10.setColorFilter(colorMatrixColorFilter);
            M10.setPathEffect(this.S);
            canvas2.drawPath(this.T, M10);
            M10.setColorFilter(colorFilter);
            M10.setPathEffect(pathEffect);
            canvas2.rotate(45.0f, an.M(40.43f), an.M(24.56f));
            this.U.c(an.M(40.43f) - (this.U.c / 2.0f), an.M(26.0f), 1.0f, -1, canvas2);
            canvas.restore();
        }
    }

    @Override // q8
    public final void c() {
        q71 q71Var = this.H;
        if (q71Var != null) {
            ao.release(q71Var.i.a, q71Var.h);
        }
        R(true);
    }

    @Override // q8
    public final void d(RectF rectF) {
        q71 q71Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        hh7 hh7Var = this.i;
        if (hh7Var != null && hh7Var.D == 18 && !this.D && (q71Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (q71Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override // q8
    public final float f(int i) {
        return i + an.M(this.j ? 4.0f : 12.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r10.contains(r3, r4) != false) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [r71] */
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
        hh7 hh7Var = this.i;
        byte b = 0;
        if (hh7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        zb2 zb2Var = this.a;
        vn1 delegate = zb2Var.getDelegate();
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
                q71 q71Var = this.H;
                boolean z3 = z2;
                if (q71Var != null) {
                    z3 = z2;
                    if (this.D) {
                        RectF rectF3 = an.P;
                        float f3 = q71Var.a;
                        rectF3.set(f3, q71Var.b, q71Var.d.getWidth() + f3, this.H.b + r13.d.getHeight());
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
                    zb2Var.q();
                }
            }
            r1 = 0;
        } else {
            if (motionEvent.getAction() != 2) {
                zb2Var.k();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 == 1) {
                    View view = zb2Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    zb2Var.getBounce().c(false);
                    if (delegate != null && hh7Var.C != null && m()) {
                        delegate.G(zb2Var, hh7Var.R1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(an.M(24.0f));
                        return true;
                    }
                } else if (action2 == 2) {
                    q71 q71Var2 = this.H;
                    if (q71Var2 == null || !this.D) {
                        this.c0 = false;
                    } else {
                        RectF rectF4 = an.P;
                        float f4 = q71Var2.a;
                        rectF4.set(f4, q71Var2.b, q71Var2.d.getWidth() + f4, this.H.b + r9.d.getHeight());
                        if (!rectF4.contains(x, y)) {
                            this.c0 = false;
                        }
                    }
                    r1 = 1;
                } else if (action2 == 3) {
                    this.c0 = false;
                    zb2Var.getBounce().c(false);
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 == 1) {
                    this.b0 = false;
                    M(false);
                    I(hh7Var, delegate);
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
                        s(an.M(16.0f));
                        return true;
                    }
                    K(hh7Var, delegate);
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
            q71 q71Var3 = this.H;
            if (q71Var3 != null && !q71Var3.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    s7b s7bVar = (s7b) obj;
                    Rect bounds = s7bVar.getBounds();
                    q71 q71Var4 = this.H;
                    if (bounds.contains((int) (x - q71Var4.a), (int) (y - q71Var4.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = s7bVar;
                        } else {
                            s7b s7bVar2 = this.e0;
                            if (s7bVar == s7bVar2) {
                                this.f0 = true;
                                q71 q71Var5 = this.H;
                                s7bVar2.q = new p71(this, q71Var5, b);
                                this.e0.j((int) (x - q71Var5.a), (int) (y - q71Var5.b), (float) Math.sqrt(Math.pow(q71Var5.d.getHeight(), 2.0d) + Math.pow(q71Var5.d.getWidth(), 2.0d)), false);
                                zb2Var.invalidate();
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
        q71 q71Var = this.H;
        if (q71Var != null) {
            q71Var.h = ao.update(0, (View) q71Var.i.a, false, q71Var.h, q71Var.d);
        }
        R(false);
    }

    @Override // q8
    public boolean i() {
        return true;
    }

    @Override // q8
    public int j() {
        return this.j ? an.M(6.0f) : an.M(14.0f) - this.m;
    }

    @Override // q8
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, an.M(20.0f), an.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + an.M(16.0f));
        if (charSequence != null) {
            float M = an.M(z());
            TextPaint textPaint = this.f;
            textPaint.setTextSize(M);
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new wae(an.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            vmd vmdVar = new vmd(spannableStringBuilder, 10.0f, null);
            this.A = vmdVar;
            vmdVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - an.M(12.0f), charSequence4);
        q71 q71Var = this.H;
        if (charSequence4 == null) {
            if (q71Var != null) {
                ao.release(q71Var.i.a, q71Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (q71Var == null) {
                this.H = new q71(this);
            }
            try {
                charSequence4 = o24.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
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
                this.L = new vmd(oo6.M0(2131750143, null), textPaint2.getTextSize() / an.p, an.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                q71 q71Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                q71Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new wae(an.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.Q("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
            this.S = new CornerPathEffect(an.M(5.0f));
        }
        if (this.T == null) {
            Path path = new Path();
            this.T = path;
            t85.d(path, 1.35f, false);
        }
        vmd vmdVar2 = new vmd(str, i, an.o());
        this.U = vmdVar2;
        vmdVar2.p = an.M(62.0f);
    }

    public boolean p(Canvas canvas, hh7 hh7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, hh7 hh7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        yn1 yn1Var = this.a;
        vn1 delegate = yn1Var.getDelegate();
        if (delegate != null) {
            delegate.k(yn1Var);
            if (yn1Var.getParent() instanceof pn9) {
                ((pn9) yn1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(hh7 hh7Var) {
        return this.j ? an.M(78.0f) : this.o;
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

    public float w(hh7 hh7Var) {
        if (an.S1()) {
            return 1.0f;
        }
        int i = hh7Var.D;
        return (i == 18 || i == 30) ? 1.2f : 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return an.M(13.0f);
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

    public void r(Canvas canvas, hh7 hh7Var) {
    }
}
