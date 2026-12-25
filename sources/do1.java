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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class do1 extends di0 implements r28, ww5 {
    public final co1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public rhc Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final oqa c0;
    public final ql9 d0;
    public final t71 e;
    public boolean e0;
    public final boolean f;
    public bo1 f0;
    public qh7 g0;
    public View h;
    public qh7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public ao1 o0;
    public final z6c p0;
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
    public final pqa x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public do1(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.e = new t71(this);
        this.w = yuc.w0;
        this.x = new pqa(this);
        this.P = true;
        oqa oqaVar = new oqa(null);
        this.c0 = oqaVar;
        this.d0 = new ql9(this, oqaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new co1(this);
        this.f = z;
        this.p0 = z6cVar;
        oqaVar.b = z6cVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return L(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static do1 z(Context context, ee2 ee2Var, boolean z, z6c z6cVar) {
        switch (ee2Var.ordinal()) {
            case 13:
                return new yd2(z6cVar, context, z);
            case 14:
                return new gh2(z6cVar, context, z);
            case 15:
                return new og2(z6cVar, context, z);
            case 16:
                return new nj2(z6cVar, context, z);
            case 17:
                qk2 qk2Var = new qk2(z6cVar, context, z);
                qk2Var.I0 = -1;
                return qk2Var;
            case 18:
                return new fc2(z6cVar, context, z);
            case 19:
                return new hh2(z6cVar, context, z);
            case 20:
                return new ih2(z6cVar, context, z);
            default:
                return new do1(z6cVar, context, z);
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
        ao1 ao1Var;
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
            qh7 qh7Var = this.g0;
            boolean z = qh7Var == null || !qh7Var.k2;
            StaticLayout C = C(P, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + cn.M(7.0f);
            boolean z2 = (!this.f || (ao1Var = this.o0) == null || ao1Var.f()) ? false : true;
            pqa pqaVar = this.x;
            Stack stack = pqaVar.i;
            do1 do1Var = pqaVar.a;
            ArrayList arrayList = pqaVar.h;
            pqaVar.b = C;
            pqaVar.m = true;
            pqaVar.k = co.update(0, do1Var, z2, pqaVar.k, C);
            pqaVar.c = 0;
            pqaVar.d = 0;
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
                            pqaVar.d = (int) Math.max(pqaVar.d, Math.ceil(C.getLineBottom(i5)));
                            try {
                                pqaVar.c = (int) Math.max(pqaVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                rk4.g(e, true);
                                pqaVar.e = (i - pqaVar.c) / 2;
                                pqaVar.f = i2;
                                pqaVar.g = C.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - C.getWidth()) / 2 : pqaVar.e;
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
                            rk4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            pqaVar.e = (i - pqaVar.c) / 2;
            pqaVar.f = i2;
            pqaVar.g = C.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - C.getWidth()) / 2 : pqaVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = pqaVar.e;
                z7b.a(do1Var, C, i6, pqaVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((z7b) obj).invalidateSelf();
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
        pqa pqaVar = this.x;
        if (pqaVar.a(width, measuredWidth) && (M = M(cn.M(4.0f))) != null) {
            pqaVar.c(M, cn.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof au1;
        z6c z6cVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || d7c.h1(z6cVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = d7c.u0(i, z6cVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(pl4.f(f, Color.alpha(u0)));
            O = this.m0;
        } else {
            O = O(f, 1);
        }
        qh7 qh7Var = this.g0;
        if (qh7Var == null || !qh7Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            pqaVar.b(canvas, O, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        F(canvas, O, z);
    }

    public void I(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        pqa pqaVar = this.x;
        pqaVar.getClass();
        canvas.save();
        canvas.translate(pqaVar.g, pqaVar.f);
        co.drawAnimatedEmojis(canvas, pqaVar.b, pqaVar.k, 0.0f, pqaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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
            qh7 qh7Var = this.g0;
            if (qh7Var == null || !qh7Var.c6()) {
                return;
            }
            ql9 ql9Var = this.d0;
            ql9Var.getClass();
            ql9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            co1 co1Var = this.A0;
            float f = co1Var.b ? co1Var.c : 1.0f;
            if (z2) {
                ql9Var.e(canvas2, f);
            } else {
                ql9Var.d(canvas2, f, num);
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

    public CharSequence N(qh7 qh7Var) {
        return null;
    }

    public final Paint O(float f, int i) {
        Paint paint;
        bo1 bo1Var = this.f0;
        if (bo1Var != null) {
            z63 z63Var = (z63) bo1Var;
            if (i == 1) {
                pc8 pc8Var = ((wg7) z63Var.d).h;
                pc8Var.A0 = true;
                wo0 wo0Var = (wo0) z63Var.c;
                boolean z = pc8Var.G0;
                if (wo0Var.r != z) {
                    wo0Var.r = z;
                    if (wo0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        cn.p2(colorMatrix, wo0Var.r ? 0.97f : 0.92f);
                        cn.h(colorMatrix, wo0Var.r ? 0.12f : -0.06f);
                        wo0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        wo0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = wo0Var.c(f);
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
        bo1 bo1Var = this.f0;
        if (bo1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((z63) bo1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        z6c z6cVar = this.p0;
        Paint c = z6cVar != null ? z6cVar.c(str) : null;
        return c != null ? c : d7c.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 >= 0) {
            return false;
        }
        z6c z6cVar = this.p0;
        return z6cVar != null ? z6cVar.g() : d7c.X.e();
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
        ao1 ao1Var = this.o0;
        if (ao1Var != null && ao1Var.f()) {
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

    public final void Z(CharacterStyle characterStyle) {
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
            if (uRLSpan instanceof csc) {
                TLObject tLObject = ((csc) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    nx4.m(this.o0.x(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof csc) {
                TLObject tLObject2 = ((csc) uRLSpan2).c;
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
            k31.u(getContext(), url);
        } else {
            this.o0.p0(Long.parseLong(url));
        }
    }

    @Override // ww5
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? uo6.M0(2131748131, "MessageScheduledUntilOnline") : uo6.a0("MessageScheduledOn", null, 2131748167, uo6.u(i, false)) : uo6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            h0(z2);
        }
    }

    @Override // ww5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        ao1 ao1Var = this.o0;
        if (ao1Var != null) {
            ao1Var.K(this, reactionCount, z, f, f2);
        }
    }

    public void c0(qh7 qh7Var, boolean z) {
        TLRPC.TL_messageReactions tL_messageReactions;
        do1 do1Var;
        StaticLayout staticLayout;
        if (qh7Var != null) {
            if (this.g0 != qh7Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), qh7Var.v)) || (!(this.b0 || qh7Var.C == null) || z || qh7Var.M1))) {
                boolean z2 = e41.a;
                this.v0 = null;
                qh7 qh7Var2 = this.g0;
                byte b = 0;
                boolean z3 = qh7Var2 == null || qh7Var2.m1 != qh7Var.m1;
                if (!z3) {
                    qh7Var.o1 = qh7Var2.o1;
                }
                this.g0 = qh7Var;
                qh7Var.M1 = false;
                this.b0 = qh7Var.C != null;
                this.y = 0;
                if (z3 || qh7Var.H) {
                    qh7Var.H = false;
                    TLRPC.Message message = qh7Var.k;
                    boolean z4 = (message == null || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                    boolean c6 = qh7Var.c6();
                    z6c z6cVar = this.p0;
                    ql9 ql9Var = this.d0;
                    if (c6) {
                        ql9Var.r(qh7Var, z4, z6cVar);
                    } else {
                        ql9Var.r(null, false, z6cVar);
                    }
                }
                if (qh7Var.J0 != -1) {
                    slf.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(cn.M(250.0f), ss5.a(qh7Var.v, (TextPaint) Q("paintChatActionText")));
                    s89 X0 = yi1.X0(qh7Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                ee2 ee2Var = qh7Var.U;
                ee2 ee2Var2 = ee2.b;
                if (ee2Var == ee2Var2) {
                    ee2Var2 = ee2.a(qh7Var);
                }
                boolean z5 = ee2Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != qh7Var && this.o0 != null) {
                    this.h0 = qh7Var;
                    post(new bl1(this, qh7Var, (byte) 4));
                }
                t(qh7Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = cn.M(33.0f);
                    rhc rhcVar = this.Q;
                    if (rhcVar == null) {
                        do1Var = this;
                        rhc rhcVar2 = new rhc(this.w, do1Var, this.p0, this.c0, true);
                        do1Var.Q = rhcVar2;
                        rhcVar2.t = new zn1(do1Var, b);
                        rhcVar = rhcVar2;
                    } else {
                        do1Var = this;
                    }
                    if (!rhcVar.e(do1Var.g0)) {
                        do1Var.Q.b();
                        do1Var.Q = null;
                        do1Var.O = 0;
                    } else if (do1Var.s0) {
                        do1Var.Q.a();
                    }
                } else {
                    do1Var = this;
                    rhc rhcVar3 = do1Var.Q;
                    if (rhcVar3 != null) {
                        rhcVar3.b();
                        do1Var.Q = null;
                    }
                    do1Var.O = 0;
                }
                int paddingTop = do1Var.getPaddingTop();
                int i = do1Var.O;
                if (paddingTop != i) {
                    do1Var.setPadding(0, i, 0, 0);
                }
                nx4.b(qh7Var);
                do1Var.requestLayout();
            }
        }
    }

    public final void d0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    @Override // r28
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o1) {
            setSpoilersSuppressed(false);
        } else if (i == v28.r4) {
            invalidate();
        } else if (i == v28.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(mr2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    @Override // ww5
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

    @Override // ww5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public ih7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public ao1 getDelegate() {
        return this.o0;
    }

    @Override // ww5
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

    public ee2 getItemType() {
        return ee2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // ww5
    public qh7 getMessageObject() {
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

    public ql9 getReactionsLayout() {
        return this.d0;
    }

    public z6c getResourcesProvider() {
        return this.p0;
    }

    @Override // ww5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        pqa pqaVar = this.x;
        return pqaVar.f + pqaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        qh7 qh7Var = this.g0;
        return (qh7Var == null || !qh7Var.t2) ? (TextPaint) Q("paintChatActionText") : (TextPaint) Q("paintChatActionText2");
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

    public co1 getTransitionParams() {
        return this.A0;
    }

    @Override // ww5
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
            cn.g3(new zn1(this, (byte) 1));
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

    @Override // ww5
    public final boolean j() {
        return false;
    }

    @Override // di0
    public final boolean l() {
        ao1 ao1Var = this.o0;
        if (ao1Var == null) {
            return false;
        }
        if (ao1Var.X0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ao1 ao1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (ao1Var = this.o0) == null || ao1Var.f()) ? false : true;
        pqa pqaVar = this.x;
        pqaVar.k = co.update(0, pqaVar.a, z, pqaVar.k, pqaVar.b);
        v28.e().b(this, v28.r4);
        ql9 ql9Var = this.d0;
        ArrayList arrayList = ql9Var.s;
        ql9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((nl9) arrayList.get(i)).a();
        }
        rhc rhcVar = this.Q;
        if (rhcVar != null) {
            rhcVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        pqa pqaVar = this.x;
        co.release(pqaVar.a, pqaVar.k);
        v28.e().n(this, v28.r4);
        this.A0.a = false;
        this.d0.p();
        rhc rhcVar = this.Q;
        if (rhcVar != null) {
            rhcVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        D(canvas, false);
        E(canvas);
        pqa pqaVar = this.x;
        StaticLayout staticLayout = pqaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        ao1 ao1Var = this.o0;
        boolean z = ao1Var == null || ao1Var.f();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = pqaVar.h;
        if (pqaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(pqaVar.g, pqaVar.f);
            canvas.save();
            z7b.d(canvas, arrayList);
            pqaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                co.drawAnimatedEmojis(canvas2, pqaVar.b, pqaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z7b z7bVar = (z7b) obj;
                z7bVar.h(pqaVar.b.getPaint().getColor());
                z7bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        J(canvas2, false);
        co1 co1Var = this.A0;
        co1Var.a = true;
        co1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        qh7 qh7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && qh7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : qh7Var.v);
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
        qh7 qh7Var = this.g0;
        pqa pqaVar = this.x;
        if (qh7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(14.0f) + this.O + pqaVar.d);
            return;
        }
        a0();
        int max = Math.max(cn.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        int cardExtraHeight = qh7Var != null ? getCardExtraHeight() : 0;
        int W = W();
        ql9 ql9Var = this.d0;
        if (W >= 0 && !ql9Var.p) {
            int M = cn.M(8.0f) + ql9Var.m;
            ql9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !ql9Var.p) {
            int M2 = cn.M(8.0f) + ql9Var.m;
            ql9Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i3 + W);
        } else {
            setMeasuredDimension(max, cn.M(14.0f) + i3 + pqaVar.d + cardExtraHeight);
        }
        ql9Var.c = (getMeasuredHeight() - getPaddingTop()) - ql9Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        TLRPC.Message message2;
        qh7 qh7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        pqa pqaVar = this.x;
        boolean z2 = true;
        if (qh7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= pqaVar.n && f <= pqaVar.o) {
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
        rhc rhcVar = this.Q;
        if ((rhcVar != null && rhcVar.d(motionEvent, false)) || X(motionEvent, false) || this.d0.c(motionEvent) || X(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = qh7Var.k) != null && qcc.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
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
                    if (f < pqaVar.n || f > pqaVar.o) {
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
                t71 t71Var = this.e;
                if (action == 1) {
                    this.r = false;
                    t71Var.c(false);
                    if (this.o0 != null && qh7Var.C != null && (message = qh7Var.k) != null && qcc.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.L(this, this.g0.R1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    t71Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = pqaVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= pqaVar.e) {
                    float f2 = pqaVar.f;
                    if (y >= f2 && f <= r9 + pqaVar.c && y <= r10 + pqaVar.d) {
                        float f3 = f - pqaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = pqaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= pqaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = pqaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = qh7Var.v;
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
                                Z(uRLSpan2);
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

    public void setDelegate(ao1 ao1Var) {
        this.o0 = ao1Var;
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

    public void setMessageObject(qh7 qh7Var) {
        c0(qh7Var, false);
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

    public void setPaintsOverride(bo1 bo1Var) {
        this.f0 = bo1Var;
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
        pqa pqaVar = this.x;
        pqaVar.j = z;
        ArrayList arrayList = pqaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((z7b) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat O0;
        TLRPC.User user;
        qh7 qh7Var = this.g0;
        if (qh7Var != null) {
            charSequence = N(qh7Var);
            if (charSequence == null) {
                boolean s3 = qh7Var.s3();
                int i2 = this.w;
                if (s3) {
                    charSequence = qh7Var.k.media.user_id != yuc.h(i2).e() ? lpb.e(new Object[0], 2131750796, true) : lpb.e(new Object[]{cq7.w1(i2).b2(Long.valueOf(qh7.E0(qh7Var.k))).first_name}, 2131750795, true);
                } else {
                    ao1 ao1Var = this.o0;
                    if (ao1Var != null && ao1Var.c() == 0 && qh7.P4(qh7Var)) {
                        TLRPC.TL_forumTopic g = cq7.w1(i2).m4.g(-qh7.E0(qh7Var.k), qh7.i2(i2, qh7Var.k, true, false));
                        int i3 = nx4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = qh7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = cn.K2(uo6.M0(2131743450, null), nx4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = qh7Var.d1();
                                boolean D = im3.D(d1);
                                int i4 = qh7Var.K1;
                                if (D) {
                                    user = cq7.w1(i4).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = cq7.w1(i4).O0(Long.valueOf(-d1));
                                    user = null;
                                }
                                String m = user != null ? h03.m(0, user.first_name, user.last_name) : O0 != null ? O0.title : null;
                                int i5 = tL_messageActionTopicEdit.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = cn.K2(uo6.M0(tL_messageActionTopicEdit.hidden ? 2131743468 : 2131743454, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = cn.K2(cn.K2(uo6.M0(tL_messageActionTopicEdit.closed ? 2131743451 : 2131743446, null), nx4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = cn.K2(cn.K2(uo6.M0(2131743447, null), nx4.j(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = cn.K2(cn.K2(uo6.M0(2131743448, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = cn.K2(cn.K2(uo6.M0(2131743449, null), nx4.j(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = qh7Var.k;
                if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                    charSequence = co.cloneSpans(qh7Var.v);
                } else if (messageMedia.photo != null) {
                    charSequence = uo6.M0(2131753900, null);
                } else {
                    TLRPC.Document document = messageMedia.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? uo6.M0(2131753882, null) : messageMedia.round ? uo6.M0(2131753893, null) : uo6.M0(2131753885, null) : co.cloneSpans(qh7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        qh7 qh7Var2 = this.g0;
        CharSequence charSequence2 = (qh7Var2 == null || !qh7Var2.k2) ? charSequence : "";
        if (qh7Var2 != null && (message = qh7Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder.setSpan(new nr2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        B(this.y, charSequence2);
        if (x()) {
            pqa pqaVar = this.x;
            pqaVar.b = null;
            pqaVar.c = 0;
            pqaVar.d = 0;
            pqaVar.f = 0;
            pqaVar.m = true;
            Stack stack = pqaVar.i;
            ArrayList arrayList = pqaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            co.release(pqaVar.a, pqaVar.k);
            pqaVar.k = null;
        }
        if (qh7Var != null) {
            u(charSequence2);
        }
        int M = cn.M(12.0f);
        ql9 ql9Var = this.d0;
        ql9Var.b = M;
        ql9Var.o(this.y - cn.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        ql9 ql9Var = this.d0;
        if (!ql9Var.H) {
            return false;
        }
        float y = getY() + ql9Var.c;
        return y > f && (y + ((float) ql9Var.m)) - ((float) cn.M(16.0f)) < ((float) i);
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

    @Override // ww5
    public final void b(boolean z, boolean z2) {
    }

    public do1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(qh7 qh7Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
