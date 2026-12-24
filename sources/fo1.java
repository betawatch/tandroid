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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class fo1 extends di0 implements f38, ax5 {
    public final eo1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public bjc Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final ora c0;
    public final qm9 d0;
    public final v71 e;
    public boolean e0;
    public final boolean f;
    public do1 f0;
    public fi7 g0;
    public View h;
    public fi7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public co1 o0;
    public final h8c p0;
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
    public final pra x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public fo1(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.e = new v71(this);
        this.w = hwc.w0;
        this.x = new pra(this);
        this.P = true;
        ora oraVar = new ora(null);
        this.c0 = oraVar;
        this.d0 = new qm9(this, oraVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new eo1(this);
        this.f = z;
        this.p0 = h8cVar;
        oraVar.b = h8cVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return L(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static fo1 z(Context context, fe2 fe2Var, boolean z, h8c h8cVar) {
        switch (fe2Var.ordinal()) {
            case 13:
                return new zd2(h8cVar, context, z);
            case 14:
                return new ih2(h8cVar, context, z);
            case 15:
                return new qg2(h8cVar, context, z);
            case 16:
                return new pj2(h8cVar, context, z);
            case 17:
                sk2 sk2Var = new sk2(h8cVar, context, z);
                sk2Var.I0 = -1;
                return sk2Var;
            case 18:
                return new hc2(h8cVar, context, z);
            case 19:
                return new jh2(h8cVar, context, z);
            case 20:
                return new kh2(h8cVar, context, z);
            default:
                return new fo1(h8cVar, context, z);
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
        co1 co1Var;
        int M = i - cn.M(30.0f);
        if (this.L) {
            M -= cn.M(64.0f);
        }
        int P = P(M);
        if (P >= 0) {
            int i4 = this.u0;
            if (i4 > 0) {
                P = Math.min(i4, P);
            }
            TextPaint textLayoutPaint = getTextLayoutPaint();
            textLayoutPaint.linkColor = textLayoutPaint.getColor();
            fi7 fi7Var = this.g0;
            boolean z = fi7Var == null || !fi7Var.k2;
            StaticLayout C = C(P, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + cn.M(7.0f);
            boolean z2 = (!this.f || (co1Var = this.o0) == null || co1Var.f()) ? false : true;
            pra praVar = this.x;
            Stack stack = praVar.i;
            fo1 fo1Var = praVar.a;
            ArrayList arrayList = praVar.h;
            praVar.b = C;
            praVar.m = true;
            praVar.k = co.update(0, fo1Var, z2, praVar.k, C);
            praVar.c = 0;
            praVar.d = 0;
            if (z) {
                try {
                    int lineCount = C.getLineCount();
                    int i5 = 0;
                    while (i5 < lineCount) {
                        try {
                            min = Math.min(C.getLineWidth(i5), P);
                            i2 = textTopOffset;
                        } catch (Exception e) {
                            e = e;
                            i2 = textTopOffset;
                        }
                        try {
                            praVar.d = (int) Math.max(praVar.d, Math.ceil(C.getLineBottom(i5)));
                            try {
                                praVar.c = (int) Math.max(praVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                tk4.g(e, true);
                                praVar.e = (i - praVar.c) / 2;
                                praVar.f = i2;
                                praVar.g = C.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - C.getWidth()) / 2 : praVar.e;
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
                            tk4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            praVar.e = (i - praVar.c) / 2;
            praVar.f = i2;
            praVar.g = C.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - C.getWidth()) / 2 : praVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = praVar.e;
                y8b.a(fo1Var, C, i6, praVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((y8b) obj).invalidateSelf();
            }
        }
    }

    public StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void D(Canvas canvas, boolean z) {
        Paint O;
        RectF M;
        if (this.f) {
            if (T() && !z) {
                return;
            }
            if (!T() && z) {
                return;
            }
        }
        int width = getWidth();
        int measuredWidth = getMeasuredWidth() / 2;
        pra praVar = this.x;
        if (praVar.a(width, measuredWidth) && (M = M(cn.M(4.0f))) != null) {
            praVar.c(M, cn.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof cu1;
        h8c h8cVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || l8c.h1(h8cVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = l8c.u0(i, h8cVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(rl4.f(f, Color.alpha(u0)));
            O = this.m0;
        } else {
            O = O(f, 1);
        }
        fi7 fi7Var = this.g0;
        if (fi7Var == null || !fi7Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            praVar.b(canvas, O, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        F(canvas, O, z);
    }

    public void I(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        pra praVar = this.x;
        praVar.getClass();
        canvas.save();
        canvas.translate(praVar.g, praVar.f);
        co.drawAnimatedEmojis(canvas, praVar.b, praVar.k, 0.0f, praVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        H(canvas);
        canvas.restore();
        if (this.Q != null) {
            this.c0.c(getMeasuredWidth(), this.T, this.S, this.R);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void J(Canvas canvas, boolean z) {
        if (this.f) {
            if (T() && !z) {
                return;
            }
            if (!T() && z) {
                return;
            }
        }
        K(canvas, z, false, null);
    }

    public final void K(Canvas canvas, boolean z, boolean z2, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            d0(0.0f, 0.0f);
            fi7 fi7Var = this.g0;
            if (fi7Var == null || !fi7Var.c6()) {
                return;
            }
            qm9 qm9Var = this.d0;
            qm9Var.getClass();
            qm9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            eo1 eo1Var = this.A0;
            float f = eo1Var.b ? eo1Var.c : 1.0f;
            if (z2) {
                qm9Var.e(canvas2, f);
            } else {
                qm9Var.d(canvas2, f, num);
            }
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter L(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF M(int i) {
        return null;
    }

    public CharSequence N(fi7 fi7Var) {
        return null;
    }

    public final Paint O(float f, int i) {
        Paint paint;
        do1 do1Var = this.f0;
        if (do1Var != null) {
            b73 b73Var = (b73) do1Var;
            if (i == 1) {
                pd8 pd8Var = ((lh7) b73Var.d).h;
                pd8Var.A0 = true;
                xo0 xo0Var = (xo0) b73Var.c;
                boolean z = pd8Var.G0;
                if (xo0Var.r != z) {
                    xo0Var.r = z;
                    if (xo0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        cn.p2(colorMatrix, xo0Var.r ? 0.97f : 0.92f);
                        cn.h(colorMatrix, xo0Var.r ? 0.12f : -0.06f);
                        xo0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        xo0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = xo0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint Q(String str) {
        do1 do1Var = this.f0;
        if (do1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((b73) do1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        h8c h8cVar = this.p0;
        Paint c = h8cVar != null ? h8cVar.c(str) : null;
        return c != null ? c : l8c.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 >= 0) {
            return false;
        }
        h8c h8cVar = this.p0;
        return h8cVar != null ? h8cVar.g() : l8c.X.e();
    }

    public final void U() {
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

    public final void V() {
        co1 co1Var = this.o0;
        if (co1Var != null && co1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int W() {
        return -1;
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void Y(CharacterStyle characterStyle) {
        if (this.o0 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.o0.p(this, this.g0.R1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.n;
            if (uRLSpan instanceof ltc) {
                TLObject tLObject = ((ltc) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    px4.m(this.o0.x(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof ltc) {
                TLObject tLObject2 = ((ltc) uRLSpan2).c;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    this.o0.C((TLRPC.TL_chatInviteExported) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.o0.L(this, this.g0.R1());
        } else if (url.startsWith("http")) {
            m31.u(getContext(), url);
        } else {
            this.o0.q0(Long.parseLong(url));
        }
    }

    @Override // ax5
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? xo6.M0(2131748128, "MessageScheduledUntilOnline") : xo6.a0("MessageScheduledOn", null, 2131748164, xo6.u(i, false)) : xo6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            h0(z2);
        }
    }

    @Override // ax5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        co1 co1Var = this.o0;
        if (co1Var != null) {
            co1Var.K(this, reactionCount, z, f, f2);
        }
    }

    public void c0(fi7 fi7Var, boolean z) {
        TLRPC.TL_messageReactions tL_messageReactions;
        fo1 fo1Var;
        StaticLayout staticLayout;
        if (fi7Var != null) {
            if (this.g0 != fi7Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), fi7Var.v)) || (!(this.b0 || fi7Var.C == null) || z || fi7Var.M1))) {
                boolean z2 = g41.a;
                this.v0 = null;
                fi7 fi7Var2 = this.g0;
                byte b = 0;
                boolean z3 = fi7Var2 == null || fi7Var2.m1 != fi7Var.m1;
                if (!z3) {
                    fi7Var.o1 = fi7Var2.o1;
                }
                this.g0 = fi7Var;
                fi7Var.M1 = false;
                this.b0 = fi7Var.C != null;
                this.y = 0;
                if (z3 || fi7Var.H) {
                    fi7Var.H = false;
                    TLRPC.Message message = fi7Var.k;
                    boolean z4 = (message == null || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                    boolean c6 = fi7Var.c6();
                    h8c h8cVar = this.p0;
                    qm9 qm9Var = this.d0;
                    if (c6) {
                        qm9Var.r(fi7Var, z4, h8cVar);
                    } else {
                        qm9Var.r(null, false, h8cVar);
                    }
                }
                if (fi7Var.J0 != -1) {
                    anf.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(cn.M(250.0f), ws5.a(fi7Var.v, (TextPaint) Q("paintChatActionText")));
                    r99 X0 = aj1.X0(fi7Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                fe2 fe2Var = fi7Var.U;
                fe2 fe2Var2 = fe2.b;
                if (fe2Var == fe2Var2) {
                    fe2Var2 = fe2.a(fi7Var);
                }
                boolean z5 = fe2Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != fi7Var && this.o0 != null) {
                    this.h0 = fi7Var;
                    post(new dl1(this, fi7Var, (byte) 4));
                }
                t(fi7Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = cn.M(33.0f);
                    bjc bjcVar = this.Q;
                    if (bjcVar == null) {
                        fo1Var = this;
                        bjc bjcVar2 = new bjc(this.w, fo1Var, this.p0, this.c0, true);
                        fo1Var.Q = bjcVar2;
                        bjcVar2.t = new bo1(fo1Var, b);
                        bjcVar = bjcVar2;
                    } else {
                        fo1Var = this;
                    }
                    if (!bjcVar.e(fo1Var.g0)) {
                        fo1Var.Q.b();
                        fo1Var.Q = null;
                        fo1Var.O = 0;
                    } else if (fo1Var.s0) {
                        fo1Var.Q.a();
                    }
                } else {
                    fo1Var = this;
                    bjc bjcVar3 = fo1Var.Q;
                    if (bjcVar3 != null) {
                        bjcVar3.b();
                        fo1Var.Q = null;
                    }
                    fo1Var.O = 0;
                }
                int paddingTop = fo1Var.getPaddingTop();
                int i = fo1Var.O;
                if (paddingTop != i) {
                    fo1Var.setPadding(0, i, 0, 0);
                }
                px4.b(fi7Var);
                fo1Var.requestLayout();
            }
        }
    }

    public final void d0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    @Override // f38
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.o1) {
            setSpoilersSuppressed(false);
        } else if (i == j38.r4) {
            invalidate();
        } else if (i == j38.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(or2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    @Override // ax5
    public final boolean f() {
        return false;
    }

    public final void f0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public boolean g0() {
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // di0
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override // di0
    public int getBoundsRight() {
        return (this.M / 2) + this.x.o;
    }

    public int getCardExtraHeight() {
        return 0;
    }

    @Override // ax5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public xh7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public co1 getDelegate() {
        return this.o0;
    }

    @Override // ax5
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

    public fe2 getItemType() {
        return fe2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // ax5
    public fi7 getMessageObject() {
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

    public qm9 getReactionsLayout() {
        return this.d0;
    }

    public h8c getResourcesProvider() {
        return this.p0;
    }

    @Override // ax5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        pra praVar = this.x;
        return praVar.f + praVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        fi7 fi7Var = this.g0;
        return (fi7Var == null || !fi7Var.t2) ? (TextPaint) Q("paintChatActionText") : (TextPaint) Q("paintChatActionText2");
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

    public eo1 getTransitionParams() {
        return this.A0;
    }

    @Override // ax5
    public final boolean h() {
        return false;
    }

    public final void h0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (this.a0) {
            v();
        } else if (z) {
            cn.g3(new bo1(this, (byte) 1));
        } else {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        U();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ax5
    public final boolean j() {
        return false;
    }

    @Override // di0
    public final boolean l() {
        co1 co1Var = this.o0;
        if (co1Var == null) {
            return false;
        }
        if (co1Var.Y0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        co1 co1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (co1Var = this.o0) == null || co1Var.f()) ? false : true;
        pra praVar = this.x;
        praVar.k = co.update(0, praVar.a, z, praVar.k, praVar.b);
        j38.e().b(this, j38.r4);
        qm9 qm9Var = this.d0;
        ArrayList arrayList = qm9Var.s;
        qm9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((nm9) arrayList.get(i)).a();
        }
        bjc bjcVar = this.Q;
        if (bjcVar != null) {
            bjcVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        pra praVar = this.x;
        co.release(praVar.a, praVar.k);
        j38.e().n(this, j38.r4);
        this.A0.a = false;
        this.d0.p();
        bjc bjcVar = this.Q;
        if (bjcVar != null) {
            bjcVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        D(canvas, false);
        E(canvas);
        pra praVar = this.x;
        StaticLayout staticLayout = praVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        co1 co1Var = this.o0;
        boolean z = co1Var == null || co1Var.f();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = praVar.h;
        if (praVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(praVar.g, praVar.f);
            canvas.save();
            y8b.d(canvas, arrayList);
            praVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                co.drawAnimatedEmojis(canvas2, praVar.b, praVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y8b y8bVar = (y8b) obj;
                y8bVar.h(praVar.b.getPaint().getColor());
                y8bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        J(canvas2, false);
        eo1 eo1Var = this.A0;
        eo1Var.a = true;
        eo1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        fi7 fi7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && fi7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : fi7Var.v);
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
        fi7 fi7Var = this.g0;
        pra praVar = this.x;
        if (fi7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(14.0f) + this.O + praVar.d);
            return;
        }
        a0();
        int max = Math.max(cn.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        int cardExtraHeight = fi7Var != null ? getCardExtraHeight() : 0;
        int W = W();
        qm9 qm9Var = this.d0;
        if (W >= 0 && !qm9Var.p) {
            int M = cn.M(8.0f) + qm9Var.m;
            qm9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !qm9Var.p) {
            int M2 = cn.M(8.0f) + qm9Var.m;
            qm9Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i3 + W);
        } else {
            setMeasuredDimension(max, cn.M(14.0f) + i3 + praVar.d + cardExtraHeight);
        }
        qm9Var.c = (getMeasuredHeight() - getPaddingTop()) - qm9Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        TLRPC.Message message2;
        fi7 fi7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        pra praVar = this.x;
        boolean z2 = true;
        if (fi7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= praVar.n && f <= praVar.o) {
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
        bjc bjcVar = this.Q;
        if ((bjcVar != null && bjcVar.d(motionEvent, false)) || X(motionEvent, false) || this.d0.c(motionEvent) || X(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = fi7Var.k) != null && aec.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                q();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                k();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < praVar.n || f > praVar.o) {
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
                v71 v71Var = this.e;
                if (action == 1) {
                    this.r = false;
                    v71Var.c(false);
                    if (this.o0 != null && fi7Var.C != null && (message = fi7Var.k) != null && aec.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.L(this, this.g0.R1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    v71Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = praVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= praVar.e) {
                    float f2 = praVar.f;
                    if (y >= f2 && f <= r9 + praVar.c && y <= r10 + praVar.d) {
                        float f3 = f - praVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = praVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= praVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = praVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = fi7Var.v;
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
                                Y(uRLSpan2);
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
            h0(false);
        }
    }

    public void setDelegate(co1 co1Var) {
        this.o0 = co1Var;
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

    public void setMessageObject(fi7 fi7Var) {
        c0(fi7Var, false);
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

    public void setPaintsOverride(do1 do1Var) {
        this.f0 = do1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        pra praVar = this.x;
        praVar.j = z;
        ArrayList arrayList = praVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y8b) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat N0;
        TLRPC.User user;
        fi7 fi7Var = this.g0;
        if (fi7Var != null) {
            charSequence = N(fi7Var);
            if (charSequence == null) {
                boolean s3 = fi7Var.s3();
                int i2 = this.w;
                if (s3) {
                    charSequence = fi7Var.k.media.user_id != hwc.h(i2).e() ? kqb.e(new Object[0], 2131750796, true) : kqb.e(new Object[]{pq7.v1(i2).a2(Long.valueOf(fi7.E0(fi7Var.k))).first_name}, 2131750795, true);
                } else {
                    co1 co1Var = this.o0;
                    if (co1Var != null && co1Var.c() == 0 && fi7.P4(fi7Var)) {
                        TLRPC.TL_forumTopic g = pq7.v1(i2).m4.g(-fi7.E0(fi7Var.k), fi7.i2(i2, fi7Var.k, true, false));
                        int i3 = px4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = fi7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = cn.K2(xo6.M0(2131743447, null), px4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = fi7Var.d1();
                                boolean D = km3.D(d1);
                                int i4 = fi7Var.K1;
                                if (D) {
                                    user = pq7.v1(i4).a2(Long.valueOf(d1));
                                    N0 = null;
                                } else {
                                    N0 = pq7.v1(i4).N0(Long.valueOf(-d1));
                                    user = null;
                                }
                                String m = user != null ? j03.m(0, user.first_name, user.last_name) : N0 != null ? N0.title : null;
                                int i5 = tL_messageActionTopicEdit.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = cn.K2(xo6.M0(tL_messageActionTopicEdit.hidden ? 2131743465 : 2131743451, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = cn.K2(cn.K2(xo6.M0(tL_messageActionTopicEdit.closed ? 2131743448 : 2131743443, null), px4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = cn.K2(cn.K2(xo6.M0(2131743444, null), px4.j(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = cn.K2(cn.K2(xo6.M0(2131743445, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = cn.K2(cn.K2(xo6.M0(2131743446, null), px4.j(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = fi7Var.k;
                if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                    charSequence = co.cloneSpans(fi7Var.v);
                } else if (messageMedia.photo != null) {
                    charSequence = xo6.M0(2131753900, null);
                } else {
                    TLRPC.Document document = messageMedia.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? xo6.M0(2131753882, null) : messageMedia.round ? xo6.M0(2131753893, null) : xo6.M0(2131753885, null) : co.cloneSpans(fi7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        fi7 fi7Var2 = this.g0;
        CharSequence charSequence2 = (fi7Var2 == null || !fi7Var2.k2) ? charSequence : "";
        if (fi7Var2 != null && (message = fi7Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i = R.drawable.mini_checklist_add;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                i = tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size() ? R.drawable.mini_checklist_undone : R.drawable.mini_checklist_done;
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                spannableStringBuilder.insert(0, (CharSequence) "i ");
                spannableStringBuilder.setSpan(new pr2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        B(this.y, charSequence2);
        if (x()) {
            pra praVar = this.x;
            praVar.b = null;
            praVar.c = 0;
            praVar.d = 0;
            praVar.f = 0;
            praVar.m = true;
            Stack stack = praVar.i;
            ArrayList arrayList = praVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            co.release(praVar.a, praVar.k);
            praVar.k = null;
        }
        if (fi7Var != null) {
            u(charSequence2);
        }
        int M = cn.M(12.0f);
        qm9 qm9Var = this.d0;
        qm9Var.b = M;
        qm9Var.o(this.y - cn.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        qm9 qm9Var = this.d0;
        if (!qm9Var.H) {
            return false;
        }
        float y = getY() + qm9Var.c;
        return y > f && (y + ((float) qm9Var.m)) - ((float) cn.M(16.0f)) < ((float) i);
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        U();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        U();
    }

    public void a0() {
    }

    public void E(Canvas canvas) {
    }

    public void H(Canvas canvas) {
    }

    public int P(int i) {
        return i;
    }

    public void u(CharSequence charSequence) {
    }

    @Override // ax5
    public final void b(boolean z, boolean z2) {
    }

    public fo1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(fi7 fi7Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
