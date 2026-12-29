// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class pm1 extends hh0 implements ax7, er5 {
    public final om1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public hwe Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final xia c0;
    public final bf9 d0;
    public final m61 e;
    public boolean e0;
    public final boolean f;
    public nm1 f0;
    public dc7 g0;
    public View h;
    public dc7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public mm1 o0;
    public final ule p0;
    public float q0;
    public boolean r;
    public final Paint r0;
    public boolean s;
    public boolean s0;
    public View.OnClickListener t0;
    public int u0;
    public SpannableStringBuilder v0;
    public final int w;
    public boolean w0;
    public final yia x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public pm1(ule uleVar, Context context, boolean z) {
        super(context);
        this.e = new m61(this);
        this.w = t9f.w0;
        this.x = new yia(this);
        this.P = true;
        xia xiaVar = new xia(null);
        this.c0 = xiaVar;
        this.d0 = new bf9(this, xiaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new om1(this);
        this.f = z;
        this.p0 = uleVar;
        xiaVar.b = uleVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return N(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static pm1 z(Context context, vb2 vb2Var, boolean z, ule uleVar) {
        switch (vb2Var.ordinal()) {
            case 13:
                return new pb2(uleVar, context, z);
            case 14:
                return new re2(uleVar, context, z);
            case 15:
                return new ae2(uleVar, context, z);
            case 16:
                return new ug2(uleVar, context, z);
            case 17:
                xh2 xh2Var = new xh2(uleVar, context, z);
                xh2Var.I0 = -1;
                return xh2Var;
            case 18:
                return new y92(uleVar, context, z);
            case 19:
                return new se2(uleVar, context, z);
            case 20:
                return new te2(uleVar, context, z);
            default:
                return new pm1(uleVar, context, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108 A[LOOP:0: B:31:0x0106->B:32:0x0108, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(int i, CharSequence charSequence) {
        int i2;
        float min;
        int size;
        int i3;
        mm1 mm1Var;
        int M = i - nm.M(30.0f);
        if (this.L) {
            M -= nm.M(64.0f);
        }
        int R = R(M);
        if (R >= 0) {
            int i4 = this.u0;
            if (i4 > 0) {
                R = Math.min(i4, R);
            }
            TextPaint textLayoutPaint = getTextLayoutPaint();
            textLayoutPaint.linkColor = textLayoutPaint.getColor();
            dc7 dc7Var = this.g0;
            boolean z = dc7Var == null || !dc7Var.k2;
            StaticLayout C = C(R, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + nm.M(7.0f);
            boolean z2 = (!this.f || (mm1Var = this.o0) == null || mm1Var.j()) ? false : true;
            yia yiaVar = this.x;
            Stack stack = yiaVar.i;
            pm1 pm1Var = yiaVar.a;
            ArrayList arrayList = yiaVar.h;
            yiaVar.b = C;
            yiaVar.m = true;
            yiaVar.k = nn.update(0, pm1Var, z2, yiaVar.k, C);
            yiaVar.c = 0;
            yiaVar.d = 0;
            if (z) {
                try {
                    int lineCount = C.getLineCount();
                    int i5 = 0;
                    while (i5 < lineCount) {
                        try {
                            min = Math.min(C.getLineWidth(i5), R);
                            i2 = textTopOffset;
                        } catch (Exception e) {
                            e = e;
                            i2 = textTopOffset;
                        }
                        try {
                            yiaVar.d = (int) Math.max(yiaVar.d, Math.ceil(C.getLineBottom(i5)));
                            try {
                                yiaVar.c = (int) Math.max(yiaVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                ug4.g(e, true);
                                yiaVar.e = (i - yiaVar.c) / 2;
                                yiaVar.f = i2;
                                yiaVar.g = C.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - C.getWidth()) / 2 : yiaVar.e;
                                stack.addAll(arrayList);
                                arrayList.clear();
                                if (charSequence instanceof Spannable) {
                                }
                                size = arrayList.size();
                                i3 = 0;
                                while (i3 < size) {
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            ug4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            yiaVar.e = (i - yiaVar.c) / 2;
            yiaVar.f = i2;
            yiaVar.g = C.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - C.getWidth()) / 2 : yiaVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = yiaVar.e;
                kza.a(pm1Var, C, i6, yiaVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((kza) obj).invalidateSelf();
            }
        }
    }

    public StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void D(Canvas canvas, boolean z) {
        Paint Q;
        RectF O;
        if (this.f) {
            if (W() && !z) {
                return;
            }
            if (!W() && z) {
                return;
            }
        }
        int width = getWidth();
        int measuredWidth = getMeasuredWidth() / 2;
        yia yiaVar = this.x;
        if (yiaVar.a(width, measuredWidth) && (O = O(nm.M(4.0f))) != null) {
            yiaVar.c(O, nm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        f0(0.0f, 0.0f);
        boolean z2 = this instanceof ks1;
        ule uleVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || yle.h1(uleVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = yle.u0(i, uleVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(sh4.f(f, Color.alpha(u0)));
            Q = this.m0;
        } else {
            Q = Q(f, 1);
        }
        dc7 dc7Var = this.g0;
        if (dc7Var == null || !dc7Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            yiaVar.b(canvas, Q, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        F(canvas, Q, z);
    }

    public void K(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        yia yiaVar = this.x;
        yiaVar.getClass();
        canvas.save();
        canvas.translate(yiaVar.g, yiaVar.f);
        nn.drawAnimatedEmojis(canvas, yiaVar.b, yiaVar.k, 0.0f, yiaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        I(canvas);
        canvas.restore();
        if (this.Q != null) {
            this.c0.c(getMeasuredWidth(), this.T, this.S, this.R);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void L(Canvas canvas, boolean z) {
        if (this.f) {
            if (W() && !z) {
                return;
            }
            if (!W() && z) {
                return;
            }
        }
        M(canvas, z, false, null);
    }

    public final void M(Canvas canvas, boolean z, boolean z2, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            f0(0.0f, 0.0f);
            dc7 dc7Var = this.g0;
            if (dc7Var == null || !dc7Var.e6()) {
                return;
            }
            bf9 bf9Var = this.d0;
            bf9Var.getClass();
            bf9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            om1 om1Var = this.A0;
            float f = om1Var.b ? om1Var.c : 1.0f;
            if (z2) {
                bf9Var.e(canvas2, f);
            } else {
                bf9Var.d(canvas2, f, num);
            }
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter N(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF O(int i) {
        return null;
    }

    public CharSequence P(dc7 dc7Var) {
        return null;
    }

    public final Paint Q(float f, int i) {
        Paint paint;
        nm1 nm1Var = this.f0;
        if (nm1Var != null) {
            cl2 cl2Var = (cl2) nm1Var;
            if (i == 1) {
                i78 i78Var = ((jb7) cl2Var.d).h;
                i78Var.A0 = true;
                xn0 xn0Var = (xn0) cl2Var.c;
                boolean z = i78Var.G0;
                if (xn0Var.r != z) {
                    xn0Var.r = z;
                    if (xn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        nm.p2(colorMatrix, xn0Var.r ? 0.97f : 0.92f);
                        nm.h(colorMatrix, xn0Var.r ? 0.12f : -0.06f);
                        xn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        xn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = xn0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint S(String str) {
        nm1 nm1Var = this.f0;
        if (nm1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((cl2) nm1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        ule uleVar = this.p0;
        Paint c = uleVar != null ? uleVar.c(str) : null;
        return c != null ? c : yle.W0(str);
    }

    public boolean U() {
        return false;
    }

    public final boolean W() {
        if (this.l0 >= 0) {
            return false;
        }
        ule uleVar = this.p0;
        return uleVar != null ? uleVar.g() : yle.X.e();
    }

    public final void X() {
        View view = this.h;
        if (view != null) {
            view.invalidate();
        }
        if (!this.w0 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public final void Y() {
        mm1 mm1Var = this.o0;
        if (mm1Var != null && mm1Var.j()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int Z() {
        return -1;
    }

    @Override // er5
    public final boolean a() {
        return false;
    }

    public boolean a0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void b0(CharacterStyle characterStyle) {
        if (this.o0 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.o0.o(this, this.g0.S1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.n;
            if (uRLSpan instanceof z6f) {
                TLObject tLObject = ((z6f) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    lt4.m(this.o0.B(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof z6f) {
                TLObject tLObject2 = ((z6f) uRLSpan2).c;
                if (tLObject2 instanceof o2c) {
                    this.o0.Z((o2c) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.o0.M(this, this.g0.S1());
        } else if (url.startsWith("http")) {
            f21.u(getContext(), url);
        } else {
            this.o0.V(Long.parseLong(url));
        }
    }

    @Override // er5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        mm1 mm1Var = this.o0;
        if (mm1Var != null) {
            mm1Var.D(this, reactionCount, z, f, f2);
        }
    }

    public final void d0(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? fj6.M0(2131748098, "MessageScheduledUntilOnline") : fj6.a0("MessageScheduledOn", null, 2131748134, fj6.u(i, false)) : fj6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            j0(z2);
        }
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ex7.r4) {
            invalidate();
        } else if (i == ex7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public void e0(dc7 dc7Var, boolean z) {
        iic iicVar;
        pm1 pm1Var;
        StaticLayout staticLayout;
        if (dc7Var != null) {
            if (this.g0 != dc7Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), dc7Var.v)) || (!(this.b0 || dc7Var.C == null) || z || dc7Var.M1))) {
                boolean z2 = z21.a;
                this.v0 = null;
                dc7 dc7Var2 = this.g0;
                byte b = 0;
                boolean z3 = dc7Var2 == null || dc7Var2.m1 != dc7Var.m1;
                if (!z3) {
                    dc7Var.o1 = dc7Var2.o1;
                }
                this.g0 = dc7Var;
                dc7Var.M1 = false;
                this.b0 = dc7Var.C != null;
                this.y = 0;
                if (z3 || dc7Var.H) {
                    dc7Var.H = false;
                    TLRPC.Message message = dc7Var.k;
                    boolean z4 = (message == null || (iicVar = message.reactions) == null || !iicVar.reactions_as_tags) ? false : true;
                    boolean e6 = dc7Var.e6();
                    ule uleVar = this.p0;
                    bf9 bf9Var = this.d0;
                    if (e6) {
                        bf9Var.r(dc7Var, z4, uleVar);
                    } else {
                        bf9Var.r(null, false, uleVar);
                    }
                }
                if (dc7Var.J0 != -1) {
                    u0i.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(nm.M(250.0f), an5.a(dc7Var.v, (TextPaint) S("paintChatActionText")));
                    k29 X0 = kh1.X0(dc7Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                vb2 vb2Var = dc7Var.U;
                vb2 vb2Var2 = vb2.b;
                if (vb2Var == vb2Var2) {
                    vb2Var2 = vb2.a(dc7Var);
                }
                boolean z5 = vb2Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != dc7Var && this.o0 != null) {
                    this.h0 = dc7Var;
                    post(new oj1(this, dc7Var, (byte) 4));
                }
                u(dc7Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = nm.M(33.0f);
                    hwe hweVar = this.Q;
                    if (hweVar == null) {
                        pm1Var = this;
                        hwe hweVar2 = new hwe(this.w, pm1Var, this.p0, this.c0, true);
                        pm1Var.Q = hweVar2;
                        hweVar2.t = new lm1(pm1Var, b);
                        hweVar = hweVar2;
                    } else {
                        pm1Var = this;
                    }
                    if (!hweVar.e(pm1Var.g0)) {
                        pm1Var.Q.b();
                        pm1Var.Q = null;
                        pm1Var.O = 0;
                    } else if (pm1Var.s0) {
                        pm1Var.Q.a();
                    }
                } else {
                    pm1Var = this;
                    hwe hweVar3 = pm1Var.Q;
                    if (hweVar3 != null) {
                        hweVar3.b();
                        pm1Var.Q = null;
                    }
                    pm1Var.O = 0;
                }
                int paddingTop = pm1Var.getPaddingTop();
                int i = pm1Var.O;
                if (paddingTop != i) {
                    pm1Var.setPadding(0, i, 0, 0);
                }
                lt4.b(dc7Var);
                pm1Var.requestLayout();
            }
        }
    }

    @Override // er5
    public final boolean f() {
        return false;
    }

    public final void f0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    public final void g0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(so2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // hh0
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override // hh0
    public int getBoundsRight() {
        return (this.M / 2) + this.x.o;
    }

    public int getCardExtraHeight() {
        return 0;
    }

    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public ub7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public mm1 getDelegate() {
        return this.o0;
    }

    @Override // er5
    public float getDeltaBottom() {
        return 0.0f;
    }

    public float getDeltaLeft() {
        return 0.0f;
    }

    public float getDeltaRight() {
        return 0.0f;
    }

    public float getDeltaTop() {
        return 0.0f;
    }

    public vb2 getItemType() {
        return vb2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // er5
    public dc7 getMessageObject() {
        return this.g0;
    }

    public ImageReceiver getPhotoImage() {
        return null;
    }

    public int getPillLeft() {
        return this.x.n;
    }

    public int getPillRight() {
        return this.x.o;
    }

    public bf9 getReactionsLayout() {
        return this.d0;
    }

    public ule getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        yia yiaVar = this.x;
        return yiaVar.f + yiaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        dc7 dc7Var = this.g0;
        return (dc7Var == null || !dc7Var.t2) ? (TextPaint) S("paintChatActionText") : (TextPaint) S("paintChatActionText2");
    }

    public int getTextTopOffset() {
        return 0;
    }

    public int getTextWidth() {
        return this.x.c;
    }

    public int getTextY() {
        return this.x.f;
    }

    public om1 getTransitionParams() {
        return this.A0;
    }

    public final void h0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public boolean i0() {
        return false;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        X();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void j0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (this.a0) {
            w();
        } else if (z) {
            nm.h3(new lm1(this, (byte) 1));
        } else {
            requestLayout();
        }
    }

    @Override // er5
    public final boolean k() {
        return false;
    }

    @Override // er5
    public final boolean l() {
        return false;
    }

    @Override // hh0
    public final boolean o() {
        mm1 mm1Var = this.o0;
        if (mm1Var == null) {
            return false;
        }
        if (mm1Var.L0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        mm1 mm1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (mm1Var = this.o0) == null || mm1Var.j()) ? false : true;
        yia yiaVar = this.x;
        yiaVar.k = nn.update(0, yiaVar.a, z, yiaVar.k, yiaVar.b);
        ex7.e().b(this, ex7.r4);
        bf9 bf9Var = this.d0;
        ArrayList arrayList = bf9Var.s;
        bf9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((ye9) arrayList.get(i)).a();
        }
        hwe hweVar = this.Q;
        if (hweVar != null) {
            hweVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        yia yiaVar = this.x;
        nn.release(yiaVar.a, yiaVar.k);
        ex7.e().n(this, ex7.r4);
        this.A0.a = false;
        this.d0.p();
        hwe hweVar = this.Q;
        if (hweVar != null) {
            hweVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        D(canvas, false);
        E(canvas);
        yia yiaVar = this.x;
        StaticLayout staticLayout = yiaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            w();
        }
        mm1 mm1Var = this.o0;
        boolean z = mm1Var == null || mm1Var.j();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = yiaVar.h;
        if (yiaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(yiaVar.g, yiaVar.f);
            canvas.save();
            kza.d(canvas, arrayList);
            yiaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                nn.drawAnimatedEmojis(canvas2, yiaVar.b, yiaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kza kzaVar = (kza) obj;
                kzaVar.h(yiaVar.b.getPaint().getColor());
                kzaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        L(canvas2, false);
        om1 om1Var = this.A0;
        om1Var.a = true;
        om1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        dc7 dc7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && dc7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : dc7Var.v);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new q1((Object) this, (Object) characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.v0 = spannableStringBuilder;
        }
        if (Build.VERSION.SDK_INT < 24) {
            accessibilityNodeInfo.setContentDescription(spannableStringBuilder.toString());
        } else {
            accessibilityNodeInfo.setText(spannableStringBuilder);
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        dc7 dc7Var = this.g0;
        yia yiaVar = this.x;
        if (dc7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(14.0f) + this.O + yiaVar.d);
            return;
        }
        c0();
        int max = Math.max(nm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            w();
        }
        int cardExtraHeight = dc7Var != null ? getCardExtraHeight() : 0;
        int Z = Z();
        bf9 bf9Var = this.d0;
        if (Z >= 0 && !bf9Var.p) {
            int M = nm.M(8.0f) + bf9Var.m;
            bf9Var.n = M;
            Z += M;
        }
        if (this.g0 != null && !bf9Var.p) {
            int M2 = nm.M(8.0f) + bf9Var.m;
            bf9Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (Z >= 0) {
            setMeasuredDimension(max, i3 + Z);
        } else {
            setMeasuredDimension(max, nm.M(14.0f) + i3 + yiaVar.d + cardExtraHeight);
        }
        bf9Var.c = (getMeasuredHeight() - getPaddingTop()) - bf9Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        TLRPC.Message message2;
        dc7 dc7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        yia yiaVar = this.x;
        boolean z2 = true;
        if (dc7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= yiaVar.n && f <= yiaVar.o) {
                        this.s = true;
                        return true;
                    }
                } else if (this.s) {
                    if (motionEvent.getAction() == 1) {
                        this.t0.onClick(this);
                        this.s = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.s = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        hwe hweVar = this.Q;
        if ((hweVar != null && hweVar.d(motionEvent, false)) || a0(motionEvent, false) || this.d0.c(motionEvent) || a0(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = dc7Var.k) != null && hre.g(message2.action, lhc.class, mhc.class, nhc.class)) {
                this.r = true;
                t();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                m();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < yiaVar.n || f > yiaVar.o) {
                        this.s = false;
                    }
                } else if (motionEvent.getAction() == 1) {
                    View.OnClickListener onClickListener = this.t0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.s = false;
                } else if (motionEvent.getAction() == 3) {
                    this.s = false;
                }
            } else if (this.r) {
                int action = motionEvent.getAction();
                m61 m61Var = this.e;
                if (action == 1) {
                    this.r = false;
                    m61Var.c(false);
                    if (this.o0 != null && dc7Var.C != null && (message = dc7Var.k) != null && hre.g(message.action, ohc.class, phc.class, lhc.class, mhc.class, nhc.class)) {
                        this.o0.M(this, this.g0.S1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    m61Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = yiaVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= yiaVar.e) {
                    float f2 = yiaVar.f;
                    if (y >= f2 && f <= r9 + yiaVar.c && y <= r10 + yiaVar.d) {
                        float f3 = f - yiaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = yiaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= yiaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = yiaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = dc7Var.v;
                if (charSequence instanceof Spannable) {
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(i, i, URLSpan.class);
                    if (uRLSpanArr.length == 0) {
                        this.n = null;
                    } else {
                        if (motionEvent.getAction() == 0) {
                            this.n = uRLSpanArr[0];
                        } else {
                            URLSpan uRLSpan = uRLSpanArr[0];
                            URLSpan uRLSpan2 = this.n;
                            if (uRLSpan == uRLSpan2) {
                                b0(uRLSpan2);
                            }
                        }
                        z = z2;
                    }
                    z2 = z;
                    z = z2;
                }
            }
            this.n = null;
        }
        return !z ? super.onTouchEvent(motionEvent) : z;
    }

    public void setAlwaysVisibleToUser(boolean z) {
        this.e0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.k0 = charSequence;
        if (charSequence != null) {
            j0(false);
        }
    }

    public void setDelegate(mm1 mm1Var) {
        this.o0 = mm1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.x0 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.h = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.w0 = z;
    }

    public void setMessageObject(dc7 dc7Var) {
        e0(dc7Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.t0 = onClickListener;
    }

    public void setOverrideBackgroundColor(int i) {
        this.l0 = i;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.u0 = i;
    }

    public void setPaintsOverride(nm1 nm1Var) {
        this.f0 = nm1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            Y();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        yia yiaVar = this.x;
        yiaVar.j = z;
        ArrayList arrayList = yiaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kza) obj).invalidateSelf();
        }
    }

    public final void w() {
        CharSequence charSequence;
        TLRPC.Message message;
        aec aecVar;
        int i;
        TLRPC.MessageMedia messageMedia;
        bxb O0;
        k2d k2dVar;
        dc7 dc7Var = this.g0;
        if (dc7Var != null) {
            charSequence = P(dc7Var);
            if (charSequence == null) {
                boolean u3 = dc7Var.u3();
                int i2 = this.w;
                if (u3) {
                    charSequence = dc7Var.k.media.user_id != t9f.h(i2).e() ? mgb.e(new Object[0], 2131750796, true) : mgb.e(new Object[]{mk7.w1(i2).b2(Long.valueOf(dc7.E0(dc7Var.k))).first_name}, 2131750795, true);
                } else {
                    mm1 mm1Var = this.o0;
                    if (mm1Var != null && mm1Var.b() == 0 && dc7.R4(dc7Var)) {
                        TLRPC.TL_forumTopic g = mk7.w1(i2).m4.g(-dc7.E0(dc7Var.k), dc7.j2(i2, dc7Var.k, true, false));
                        int i3 = lt4.a;
                        if (g != null) {
                            aec aecVar2 = dc7Var.k.action;
                            if (aecVar2 instanceof qhc) {
                                charSequence = nm.L2(fj6.M0(2131743416, null), lt4.j(g, null, null), "%s");
                            } else if (aecVar2 instanceof rhc) {
                                rhc rhcVar = (rhc) aecVar2;
                                long d1 = dc7Var.d1();
                                boolean D = gj3.D(d1);
                                int i4 = dc7Var.K1;
                                if (D) {
                                    k2dVar = mk7.w1(i4).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = mk7.w1(i4).O0(Long.valueOf(-d1));
                                    k2dVar = null;
                                }
                                String m = k2dVar != null ? jx2.m(0, k2dVar.first_name, k2dVar.last_name) : O0 != null ? O0.title : null;
                                int i5 = rhcVar.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = nm.L2(fj6.M0(rhcVar.hidden ? 2131743434 : 2131743420, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = nm.L2(nm.L2(fj6.M0(rhcVar.closed ? 2131743417 : 2131743412, null), lt4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = rhcVar.icon_emoji_id;
                                            tL_forumTopic.title = rhcVar.title;
                                            charSequence = nm.L2(nm.L2(fj6.M0(2131743413, null), lt4.j(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = nm.L2(nm.L2(fj6.M0(2131743414, null), rhcVar.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = rhcVar.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = nm.L2(nm.L2(fj6.M0(2131743415, null), lt4.j(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = dc7Var.k;
                if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                    charSequence = nn.cloneSpans(dc7Var.v);
                } else if (messageMedia.photo != null) {
                    charSequence = fj6.M0(2131753900, null);
                } else {
                    TLRPC.Document document = messageMedia.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? fj6.M0(2131753882, null) : messageMedia.round ? fj6.M0(2131753893, null) : fj6.M0(2131753885, null) : nn.cloneSpans(dc7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        dc7 dc7Var2 = this.g0;
        CharSequence charSequence2 = (dc7Var2 == null || !dc7Var2.k2) ? charSequence : "";
        if (dc7Var2 != null && (message = dc7Var2.k) != null && (aecVar = message.action) != null) {
            if (aecVar instanceof ohc) {
                i = R.drawable.mini_checklist_add;
            } else if (aecVar instanceof phc) {
                phc phcVar = (phc) aecVar;
                i = phcVar.incompleted.size() > phcVar.completed.size() ? R.drawable.mini_checklist_undone : R.drawable.mini_checklist_done;
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                spannableStringBuilder.insert(0, (CharSequence) "i ");
                spannableStringBuilder.setSpan(new to2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        B(this.y, charSequence2);
        if (x()) {
            yia yiaVar = this.x;
            yiaVar.b = null;
            yiaVar.c = 0;
            yiaVar.d = 0;
            yiaVar.f = 0;
            yiaVar.m = true;
            Stack stack = yiaVar.i;
            ArrayList arrayList = yiaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            nn.release(yiaVar.a, yiaVar.k);
            yiaVar.k = null;
        }
        if (dc7Var != null) {
            v(charSequence2);
        }
        int M = nm.M(12.0f);
        bf9 bf9Var = this.d0;
        bf9Var.b = M;
        bf9Var.o(this.y - nm.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        bf9 bf9Var = this.d0;
        if (!bf9Var.H) {
            return false;
        }
        float y = getY() + bf9Var.c;
        return y > f && (y + ((float) bf9Var.m)) - ((float) nm.M(16.0f)) < ((float) i);
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        X();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        X();
    }

    public void c0() {
    }

    public void E(Canvas canvas) {
    }

    public void I(Canvas canvas) {
    }

    public int R(int i) {
        return i;
    }

    public void v(CharSequence charSequence) {
    }

    @Override // er5
    public final void b(boolean z, boolean z2) {
    }

    public pm1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void u(dc7 dc7Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
