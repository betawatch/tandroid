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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class lm1 extends rg0 implements nv7, yq5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public k8c N;
    public float O;
    public float P;
    public int Q;
    public boolean R;
    public float S;
    public float T;
    public boolean U;
    public boolean V;
    public final xha W;
    public final yd9 a0;
    public boolean b0;
    public jm1 c0;
    public ab7 d0;
    public final e61 e;
    public ab7 e0;
    public final boolean f;
    public boolean f0;
    public int g0;
    public View h;
    public CharSequence h0;
    public int i0;
    public Paint j0;
    public boolean k0;
    public im1 l0;
    public final yxb m0;
    public URLSpan n;
    public float n0;
    public final Paint o0;
    public boolean p0;
    public View.OnClickListener q0;
    public boolean r;
    public int r0;
    public boolean s;
    public SpannableStringBuilder s0;
    public boolean t0;
    public Runnable u0;
    public PorterDuffColorFilter v0;
    public final int w;
    public int w0;
    public final yha x;
    public final km1 x0;
    public int y;

    public lm1(yxb yxbVar, Context context, boolean z) {
        super(context);
        this.e = new e61(this);
        this.w = dlc.t0;
        this.x = new yha(this);
        this.M = true;
        xha xhaVar = new xha(null);
        this.W = xhaVar;
        this.a0 = new yd9(this, xhaVar);
        this.i0 = -1;
        this.k0 = false;
        this.o0 = new Paint(1);
        this.x0 = new km1(this);
        this.f = z;
        this.m0 = yxbVar;
        xhaVar.b = yxbVar;
    }

    public static lm1 D(Context context, bc2 bc2Var, boolean z, yxb yxbVar) {
        switch (bc2Var.ordinal()) {
            case 13:
                return new vb2(yxbVar, context, z);
            case 14:
                return new cf2(yxbVar, context, z);
            case 15:
                return new je2(yxbVar, context, z);
            case 16:
                return new ih2(yxbVar, context, z);
            case 17:
                li2 li2Var = new li2(yxbVar, context, z);
                li2Var.F0 = -1;
                return li2Var;
            case 18:
                return new da2(yxbVar, context, z);
            case 19:
                return new df2(yxbVar, context, z);
            case 20:
                return new ef2(yxbVar, context, z);
            default:
                return new lm1(yxbVar, context, z);
        }
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return P(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public boolean A() {
        return false;
    }

    public final boolean B(float f, int i) {
        yd9 yd9Var = this.a0;
        if (!yd9Var.H) {
            return false;
        }
        float y = getY() + yd9Var.c;
        return y > f && (y + ((float) yd9Var.m)) - ((float) bm.M(16.0f)) < ((float) i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108 A[LOOP:0: B:31:0x0106->B:32:0x0108, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F(int i, CharSequence charSequence) {
        int i2;
        float min;
        int size;
        int i3;
        im1 im1Var;
        int M = i - bm.M(30.0f);
        if (this.I) {
            M -= bm.M(64.0f);
        }
        int T = T(M);
        if (T >= 0) {
            int i4 = this.r0;
            if (i4 > 0) {
                T = Math.min(i4, T);
            }
            TextPaint textLayoutPaint = getTextLayoutPaint();
            textLayoutPaint.linkColor = textLayoutPaint.getColor();
            ab7 ab7Var = this.d0;
            boolean z = ab7Var == null || !ab7Var.j2;
            StaticLayout G = G(T, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + bm.M(7.0f);
            boolean z2 = (!this.f || (im1Var = this.l0) == null || im1Var.m()) ? false : true;
            yha yhaVar = this.x;
            Stack stack = yhaVar.i;
            lm1 lm1Var = yhaVar.a;
            ArrayList arrayList = yhaVar.h;
            yhaVar.b = G;
            yhaVar.m = true;
            yhaVar.k = bn.update(0, lm1Var, z2, yhaVar.k, G);
            yhaVar.c = 0;
            yhaVar.d = 0;
            if (z) {
                try {
                    int lineCount = G.getLineCount();
                    int i5 = 0;
                    while (i5 < lineCount) {
                        try {
                            min = Math.min(G.getLineWidth(i5), T);
                            i2 = textTopOffset;
                        } catch (Exception e) {
                            e = e;
                            i2 = textTopOffset;
                        }
                        try {
                            yhaVar.d = (int) Math.max(yhaVar.d, Math.ceil(G.getLineBottom(i5)));
                            try {
                                yhaVar.c = (int) Math.max(yhaVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                bg4.g(e, true);
                                yhaVar.e = (i - yhaVar.c) / 2;
                                yhaVar.f = i2;
                                yhaVar.g = G.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - G.getWidth()) / 2 : yhaVar.e;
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
                            bg4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            yhaVar.e = (i - yhaVar.c) / 2;
            yhaVar.f = i2;
            yhaVar.g = G.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - G.getWidth()) / 2 : yhaVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = yhaVar.e;
                cza.a(lm1Var, G, i6, yhaVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((cza) obj).invalidateSelf();
            }
        }
    }

    public StaticLayout G(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void H(Canvas canvas, boolean z) {
        Paint S;
        RectF Q;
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
        yha yhaVar = this.x;
        if (yhaVar.a(width, measuredWidth) && (Q = Q(bm.M(4.0f))) != null) {
            yhaVar.c(Q, bm.M(15.0f));
        }
        if (!this.R) {
            this.Q = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        f0(0.0f, 0.0f);
        boolean z2 = this instanceof ns1;
        yxb yxbVar = this.m0;
        float f = 1.0f;
        float f2 = (!z2 || cyb.g1(yxbVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.i0;
        if (i >= 0) {
            int u0 = cyb.u0(i, yxbVar);
            Paint paint = this.j0;
            if (paint == null) {
                paint = new Paint(1);
                this.j0 = paint;
            }
            paint.setColor(u0);
            this.j0.setAlpha(io4.d(f, Color.alpha(u0)));
            S = this.j0;
        } else {
            S = S(f, 1);
        }
        ab7 ab7Var = this.d0;
        if (ab7Var == null || !ab7Var.j2) {
            Paint paint2 = this.o0;
            int alpha = paint2.getAlpha();
            if (this.n0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            yhaVar.b(canvas, S, this.n0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        J(canvas, S, z);
    }

    public void L(Canvas canvas) {
        canvas.save();
        canvas.translate(this.J / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        yha yhaVar = this.x;
        yhaVar.getClass();
        canvas.save();
        canvas.translate(yhaVar.g, yhaVar.f);
        bn.drawAnimatedEmojis(canvas, yhaVar.b, yhaVar.k, 0.0f, yhaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        K(canvas);
        canvas.restore();
        if (this.N != null) {
            this.W.c(getMeasuredWidth(), this.Q, this.P, this.O);
            this.N.c(canvas, getWidth(), this.J, 0.0f, 1.0f, getAlpha(), this.M);
        }
    }

    public final void M(Canvas canvas, boolean z) {
        if (this.f) {
            if (W() && !z) {
                return;
            }
            if (!W() && z) {
                return;
            }
        }
        N(canvas, z, false, null);
    }

    public final void N(Canvas canvas, boolean z, boolean z2, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            f0(0.0f, 0.0f);
            ab7 ab7Var = this.d0;
            if (ab7Var == null || !ab7Var.S5()) {
                return;
            }
            yd9 yd9Var = this.a0;
            yd9Var.getClass();
            yd9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            km1 km1Var = this.x0;
            float f = km1Var.b ? km1Var.c : 1.0f;
            if (z2) {
                yd9Var.e(canvas2, f);
            } else {
                yd9Var.d(canvas2, f, num);
            }
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter P(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w0 && (porterDuffColorFilter = this.v0) != null) {
            return porterDuffColorFilter;
        }
        this.w0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF Q(int i) {
        return null;
    }

    public CharSequence R(ab7 ab7Var) {
        return null;
    }

    public final Paint S(float f, int i) {
        Paint paint;
        jm1 jm1Var = this.c0;
        if (jm1Var != null) {
            lp3 lp3Var = (lp3) jm1Var;
            if (i == 1) {
                i58 i58Var = ((ga7) lp3Var.d).h;
                i58Var.x0 = true;
                gn0 gn0Var = (gn0) lp3Var.c;
                boolean z = i58Var.D0;
                if (gn0Var.r != z) {
                    gn0Var.r = z;
                    if (gn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        bm.o2(colorMatrix, gn0Var.r ? 0.97f : 0.92f);
                        bm.h(colorMatrix, gn0Var.r ? 0.12f : -0.06f);
                        gn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        gn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = gn0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.W.b(f, i);
    }

    public final Paint U(String str) {
        jm1 jm1Var = this.c0;
        if (jm1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((lp3) jm1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        yxb yxbVar = this.m0;
        Paint c = yxbVar != null ? yxbVar.c(str) : null;
        return c != null ? c : cyb.U0(str);
    }

    public boolean V() {
        return false;
    }

    public final boolean W() {
        if (this.i0 >= 0) {
            return false;
        }
        yxb yxbVar = this.m0;
        return yxbVar != null ? yxbVar.g() : cyb.X.e();
    }

    public final void X() {
        View view = this.h;
        if (view != null) {
            view.invalidate();
        }
        if (!this.t0 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public final void Y() {
        im1 im1Var = this.l0;
        if (im1Var != null && im1Var.m()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int Z() {
        return -1;
    }

    @Override // yq5
    public final boolean a() {
        return false;
    }

    public boolean a0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void b0(CharacterStyle characterStyle) {
        if (this.l0 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.l0.p(this, this.d0.O1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.n;
            if (uRLSpan instanceof kic) {
                TLObject tLObject = ((kic) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    os4.m(this.l0.v(), -this.l0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof kic) {
                TLObject tLObject2 = ((kic) uRLSpan2).c;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    this.l0.w((TLRPC.TL_chatInviteExported) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.l0.z(this, this.d0.O1());
        } else if (url.startsWith("http")) {
            v11.u(getContext(), url);
        } else {
            this.l0.A(Long.parseLong(url));
        }
    }

    @Override // yq5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        im1 im1Var = this.l0;
        if (im1Var != null) {
            im1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final void d0(int i, boolean z, boolean z2) {
        int i2 = this.g0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? hi6.M0(2131748210, "MessageScheduledUntilOnline") : hi6.a0("MessageScheduledOn", null, 2131748246, hi6.u(i, false)) : hi6.u(i, false);
        this.g0 = i;
        CharSequence charSequence = this.h0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.h0 = M0;
            this.s0 = null;
            i0(z2);
        }
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == rv7.n4) {
            invalidate();
        } else if (i == rv7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public void e0(ab7 ab7Var, boolean z) {
        TLRPC.TL_messageReactions tL_messageReactions;
        lm1 lm1Var;
        StaticLayout staticLayout;
        if (ab7Var != null) {
            if (this.d0 != ab7Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), ab7Var.v)) || (!(this.V || ab7Var.C == null) || z || ab7Var.M1))) {
                boolean z2 = o21.a;
                this.s0 = null;
                ab7 ab7Var2 = this.d0;
                byte b = 0;
                boolean z3 = ab7Var2 == null || ab7Var2.m1 != ab7Var.m1;
                if (!z3) {
                    ab7Var.o1 = ab7Var2.o1;
                }
                this.d0 = ab7Var;
                ab7Var.M1 = false;
                this.V = ab7Var.C != null;
                this.y = 0;
                if (z3 || ab7Var.H) {
                    ab7Var.H = false;
                    TLRPC.Message message = ab7Var.k;
                    boolean z4 = (message == null || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                    boolean S5 = ab7Var.S5();
                    yxb yxbVar = this.m0;
                    yd9 yd9Var = this.a0;
                    if (S5) {
                        yd9Var.r(ab7Var, z4, yxbVar);
                    } else {
                        yd9Var.r(null, false, yxbVar);
                    }
                }
                if (ab7Var.J0 != -1) {
                    r9f.b(this, 0.02f, 1.2f);
                    this.r0 = Math.max(bm.M(250.0f), um5.a(ab7Var.v, (TextPaint) U("paintChatActionText")));
                    k19 Q0 = ih1.Q0(ab7Var.v);
                    if (Q0 != null) {
                        Q0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.r0 = 0;
                }
                bc2 bc2Var = ab7Var.U;
                bc2 bc2Var2 = bc2.b;
                if (bc2Var == bc2Var2) {
                    bc2Var2 = bc2.a(ab7Var);
                }
                boolean z5 = bc2Var2 == getItemType();
                this.f0 = z5;
                if (z5) {
                    this.e0 = null;
                } else if (this.e0 != ab7Var && this.l0 != null) {
                    this.e0 = ab7Var;
                    post(new hk1(this, ab7Var, (byte) 2));
                }
                w(ab7Var, this.f0, z3);
                if (this.K && this.E && this.I && (this.F || this.G || this.H)) {
                    this.L = bm.M(33.0f);
                    k8c k8cVar = this.N;
                    if (k8cVar == null) {
                        lm1Var = this;
                        k8c k8cVar2 = new k8c(this.w, lm1Var, this.m0, this.W, true);
                        lm1Var.N = k8cVar2;
                        k8cVar2.t = new hm1(lm1Var, b);
                        k8cVar = k8cVar2;
                    } else {
                        lm1Var = this;
                    }
                    if (!k8cVar.e(lm1Var.d0)) {
                        lm1Var.N.b();
                        lm1Var.N = null;
                        lm1Var.L = 0;
                    } else if (lm1Var.p0) {
                        lm1Var.N.a();
                    }
                } else {
                    lm1Var = this;
                    k8c k8cVar3 = lm1Var.N;
                    if (k8cVar3 != null) {
                        k8cVar3.b();
                        lm1Var.N = null;
                    }
                    lm1Var.L = 0;
                }
                int paddingTop = lm1Var.getPaddingTop();
                int i = lm1Var.L;
                if (paddingTop != i) {
                    lm1Var.setPadding(0, i, 0, 0);
                }
                os4.b(ab7Var);
                lm1Var.requestLayout();
            }
        }
    }

    public final void f0(float f, float f2) {
        this.W.c(getMeasuredWidth(), this.Q, (this.J / 2.0f) + this.P + f, this.O + getPaddingTop() + f2);
    }

    @Override // yq5
    public final boolean g() {
        return false;
    }

    public final void g0(float f, int i) {
        this.R = true;
        this.Q = i;
        this.O = f;
        this.P = 0.0f;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // rg0
    public int getBoundsLeft() {
        return (this.J / 2) + this.x.n;
    }

    @Override // rg0
    public int getBoundsRight() {
        return (this.J / 2) + this.x.o;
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

    public sa7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.g0;
    }

    public im1 getDelegate() {
        return this.l0;
    }

    @Override // yq5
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

    public bc2 getItemType() {
        return bc2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // yq5
    public ab7 getMessageObject() {
        return this.d0;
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

    public yd9 getReactionsLayout() {
        return this.a0;
    }

    public yxb getResourcesProvider() {
        return this.m0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        yha yhaVar = this.x;
        return yhaVar.f + yhaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        ab7 ab7Var = this.d0;
        return (ab7Var == null || !ab7Var.s2) ? (TextPaint) U("paintChatActionText") : (TextPaint) U("paintChatActionText2");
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

    public km1 getTransitionParams() {
        return this.x0;
    }

    public boolean h0() {
        return false;
    }

    public final void i0(boolean z) {
        if (getMeasuredWidth() != 0) {
            F(getMeasuredWidth(), this.h0);
            invalidate();
        }
        if (this.U) {
            z();
        } else if (z) {
            bm.f3(new hm1(this, (byte) 1));
        } else {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        X();
        Runnable runnable = this.u0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // yq5
    public final boolean k() {
        return false;
    }

    @Override // yq5
    public final boolean l() {
        return false;
    }

    @Override // rg0
    public final boolean o() {
        im1 im1Var = this.l0;
        if (im1Var == null) {
            return false;
        }
        if (im1Var.S(this, this.S, this.T)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        im1 im1Var;
        super.onAttachedToWindow();
        this.p0 = true;
        boolean z = (!this.f || (im1Var = this.l0) == null || im1Var.m()) ? false : true;
        yha yhaVar = this.x;
        yhaVar.k = bn.update(0, yhaVar.a, z, yhaVar.k, yhaVar.b);
        rv7.e().b(this, rv7.n4);
        yd9 yd9Var = this.a0;
        ArrayList arrayList = yd9Var.s;
        yd9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((vd9) arrayList.get(i)).a();
        }
        k8c k8cVar = this.N;
        if (k8cVar != null) {
            k8cVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p0 = false;
        this.U = false;
        yha yhaVar = this.x;
        bn.release(yhaVar.a, yhaVar.k);
        rv7.e().n(this, rv7.n4);
        this.x0.a = false;
        this.a0.p();
        k8c k8cVar = this.N;
        if (k8cVar != null) {
            k8cVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.J / 2.0f, getPaddingTop());
        H(canvas, false);
        I(canvas);
        yha yhaVar = this.x;
        StaticLayout staticLayout = yhaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            z();
        }
        im1 im1Var = this.l0;
        boolean z = im1Var == null || im1Var.m();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = yhaVar.h;
        if (yhaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(yhaVar.g, yhaVar.f);
            canvas.save();
            cza.d(canvas, arrayList);
            yhaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                bn.drawAnimatedEmojis(canvas2, yhaVar.b, yhaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cza czaVar = (cza) obj;
                czaVar.h(yhaVar.b.getPaint().getColor());
                czaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        M(canvas2, false);
        km1 km1Var = this.x0;
        km1Var.a = true;
        km1Var.d.a0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.b0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        ab7 ab7Var = this.d0;
        if (TextUtils.isEmpty(this.h0) && ab7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.h0) ? this.h0 : ab7Var.v);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new r1((Object) this, (Object) characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.s0 = spannableStringBuilder;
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
        ab7 ab7Var = this.d0;
        yha yhaVar = this.x;
        if (ab7Var == null && this.h0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(14.0f) + this.L + yhaVar.d);
            return;
        }
        c0();
        int max = Math.max(bm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.U = true;
            this.y = max;
            z();
        }
        int cardExtraHeight = ab7Var != null ? getCardExtraHeight() : 0;
        int Z = Z();
        yd9 yd9Var = this.a0;
        if (Z >= 0 && !yd9Var.p) {
            int M = bm.M(8.0f) + yd9Var.m;
            yd9Var.n = M;
            Z += M;
        }
        if (this.d0 != null && !yd9Var.p) {
            int M2 = bm.M(8.0f) + yd9Var.m;
            yd9Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.L;
        if (Z >= 0) {
            setMeasuredDimension(max, i3 + Z);
        } else {
            setMeasuredDimension(max, bm.M(14.0f) + i3 + yhaVar.d + cardExtraHeight);
        }
        yd9Var.c = (getMeasuredHeight() - getPaddingTop()) - yd9Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        TLRPC.Message message2;
        ab7 ab7Var = this.d0;
        this.S = motionEvent.getX() - (this.J / 2.0f);
        this.T = motionEvent.getY();
        float f = this.S;
        float y = motionEvent.getY() - getPaddingTop();
        yha yhaVar = this.x;
        boolean z2 = true;
        if (ab7Var == null) {
            if (this.q0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= yhaVar.n && f <= yhaVar.o) {
                        this.s = true;
                        return true;
                    }
                } else if (this.s) {
                    if (motionEvent.getAction() == 1) {
                        this.q0.onClick(this);
                        this.s = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.s = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        k8c k8cVar = this.N;
        if ((k8cVar != null && k8cVar.d(motionEvent, false)) || a0(motionEvent, false) || this.a0.c(motionEvent) || a0(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.l0 != null && (message2 = ab7Var.k) != null && j3c.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                v();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                n();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < yhaVar.n || f > yhaVar.o) {
                        this.s = false;
                    }
                } else if (motionEvent.getAction() == 1) {
                    View.OnClickListener onClickListener = this.q0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.s = false;
                } else if (motionEvent.getAction() == 3) {
                    this.s = false;
                }
            } else if (this.r) {
                int action = motionEvent.getAction();
                e61 e61Var = this.e;
                if (action == 1) {
                    this.r = false;
                    e61Var.c(false);
                    if (this.l0 != null && ab7Var.C != null && (message = ab7Var.k) != null && j3c.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.l0.z(this, this.d0.O1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    e61Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = yhaVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= yhaVar.e) {
                    float f2 = yhaVar.f;
                    if (y >= f2 && f <= r9 + yhaVar.c && y <= r10 + yhaVar.d) {
                        float f3 = f - yhaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = yhaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= yhaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = yhaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = ab7Var.v;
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
        this.b0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.h0 = charSequence;
        if (charSequence != null) {
            i0(false);
        }
    }

    public void setDelegate(im1 im1Var) {
        this.l0 = im1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.k0 == z) {
            return;
        }
        this.k0 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.u0 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.h = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.t0 = z;
    }

    public void setMessageObject(ab7 ab7Var) {
        e0(ab7Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.q0 = onClickListener;
    }

    public void setOverrideBackgroundColor(int i) {
        this.i0 = i;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.r0 = i;
    }

    public void setPaintsOverride(jm1 jm1Var) {
        this.c0 = jm1Var;
    }

    public void setScrimReaction(Integer num) {
        this.a0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.M != z) {
            this.M = z;
            Y();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        yha yhaVar = this.x;
        yhaVar.j = z;
        ArrayList arrayList = yhaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cza) obj).invalidateSelf();
        }
    }

    public final void z() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat M0;
        TLRPC.User user;
        ab7 ab7Var = this.d0;
        if (ab7Var != null) {
            charSequence = R(ab7Var);
            if (charSequence == null) {
                boolean i3 = ab7Var.i3();
                int i2 = this.w;
                if (i3) {
                    charSequence = ab7Var.k.media.user_id != dlc.h(i2).e() ? rgb.e(new Object[0], 2131750832, true) : rgb.e(new Object[]{lj7.s1(i2).X1(Long.valueOf(ab7.B0(ab7Var.k))).first_name}, 2131750831, true);
                } else {
                    im1 im1Var = this.l0;
                    if (im1Var != null && im1Var.c() == 0 && ab7.F4(ab7Var)) {
                        TLRPC.TL_forumTopic f = lj7.s1(i2).j4.f(-ab7.B0(ab7Var.k), ab7.c2(i2, ab7Var.k, true, false));
                        int i4 = os4.a;
                        if (f != null) {
                            TLRPC.MessageAction messageAction2 = ab7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = bm.J2(hi6.M0(2131743559, null), os4.j(f, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long a1 = ab7Var.a1();
                                boolean D = si3.D(a1);
                                int i5 = ab7Var.K1;
                                if (D) {
                                    user = lj7.s1(i5).X1(Long.valueOf(a1));
                                    M0 = null;
                                } else {
                                    M0 = lj7.s1(i5).M0(Long.valueOf(-a1));
                                    user = null;
                                }
                                String m = user != null ? by2.m(0, user.first_name, user.last_name) : M0 != null ? M0.title : null;
                                int i6 = tL_messageActionTopicEdit.flags;
                                if ((i6 & 8) != 0) {
                                    charSequence = bm.J2(hi6.M0(tL_messageActionTopicEdit.hidden ? 2131743577 : 2131743563, null), m, "%s");
                                } else if ((i6 & 4) != 0) {
                                    charSequence = bm.J2(bm.J2(hi6.M0(tL_messageActionTopicEdit.closed ? 2131743560 : 2131743555, null), os4.j(f, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i7 = i6 & 1;
                                    int i8 = i6 & 2;
                                    if (i7 != 0) {
                                        if (i8 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = bm.J2(bm.J2(hi6.M0(2131743556, null), os4.j(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = bm.J2(bm.J2(hi6.M0(2131743557, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i8 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = bm.J2(bm.J2(hi6.M0(2131743558, null), os4.j(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = ab7Var.k;
                if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                    charSequence = bn.cloneSpans(ab7Var.v);
                } else if (messageMedia.photo != null) {
                    charSequence = hi6.M0(2131753932, null);
                } else {
                    TLRPC.Document document = messageMedia.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? hi6.M0(2131753914, null) : messageMedia.round ? hi6.M0(2131753925, null) : hi6.M0(2131753917, null) : bn.cloneSpans(ab7Var.v);
                }
            }
        } else {
            charSequence = this.h0;
        }
        ab7 ab7Var2 = this.d0;
        CharSequence charSequence2 = (ab7Var2 == null || !ab7Var2.j2) ? charSequence : "";
        if (ab7Var2 != null && (message = ab7Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder.setSpan(new ip2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        F(this.y, charSequence2);
        if (A()) {
            yha yhaVar = this.x;
            yhaVar.b = null;
            yhaVar.c = 0;
            yhaVar.d = 0;
            yhaVar.f = 0;
            yhaVar.m = true;
            Stack stack = yhaVar.i;
            ArrayList arrayList = yhaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            bn.release(yhaVar.a, yhaVar.k);
            yhaVar.k = null;
        }
        if (ab7Var != null) {
            y(charSequence2);
        }
        int M = bm.M(12.0f);
        yd9 yd9Var = this.a0;
        yd9Var.b = M;
        yd9Var.o(this.y - bm.M(24.0f), 1);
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

    public void I(Canvas canvas) {
    }

    public void K(Canvas canvas) {
    }

    public int T(int i) {
        return i;
    }

    public void c0() {
    }

    public void y(CharSequence charSequence) {
    }

    @Override // yq5
    public final void b(boolean z, boolean z2) {
    }

    public lm1(Context context) {
        this(null, context, false);
    }

    public void J(Canvas canvas, Paint paint, boolean z) {
    }

    public void w(ab7 ab7Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
