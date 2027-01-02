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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class pl1 extends ah0 implements fq7, am5 {
    public final ol1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public f5f Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final d8a c0;
    public final b69 d0;
    public final u51 e;
    public boolean e0;
    public final boolean f;
    public nl1 f0;
    public n57 g0;
    public View h;
    public n57 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public ml1 o0;
    public final ave p0;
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
    public final e8a x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public pl1(ave aveVar, Context context, boolean z) {
        super(context);
        this.e = new u51(this);
        this.w = yhf.w0;
        this.x = new e8a(this);
        this.P = true;
        d8a d8aVar = new d8a(null);
        this.c0 = d8aVar;
        this.d0 = new b69(this, d8aVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new ol1(this);
        this.f = z;
        this.p0 = aveVar;
        d8aVar.b = aveVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return J(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static pl1 y(Context context, s92 s92Var, boolean z, ave aveVar) {
        switch (s92Var.ordinal()) {
            case 13:
                return new n92(aveVar, context, z);
            case 14:
                return new mc2(aveVar, context, z);
            case 15:
                return new wb2(aveVar, context, z);
            case 16:
                return new me2(aveVar, context, z);
            case 17:
                pf2 pf2Var = new pf2(aveVar, context, z);
                pf2Var.I0 = -1;
                return pf2Var;
            case 18:
                return new a82(aveVar, context, z);
            case 19:
                return new nc2(aveVar, context, z);
            case 20:
                return new oc2(aveVar, context, z);
            default:
                return new pl1(aveVar, context, z);
        }
    }

    public StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void B(Canvas canvas, boolean z) {
        Paint N;
        RectF L;
        if (this.f) {
            if (R() && !z) {
                return;
            }
            if (!R() && z) {
                return;
            }
        }
        int width = getWidth();
        int measuredWidth = getMeasuredWidth() / 2;
        e8a e8aVar = this.x;
        if (e8aVar.a(width, measuredWidth) && (L = L(pm.M(4.0f))) != null) {
            e8aVar.c(L, pm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        c0(0.0f, 0.0f);
        boolean z2 = this instanceof ir1;
        ave aveVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || eve.h1(aveVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = eve.u0(i, aveVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(vd4.e(f, Color.alpha(u0)));
            N = this.m0;
        } else {
            N = N(f, 1);
        }
        n57 n57Var = this.g0;
        if (n57Var == null || !n57Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            e8aVar.b(canvas, N, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        D(canvas, N, z);
    }

    public void G(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        e8a e8aVar = this.x;
        e8aVar.getClass();
        canvas.save();
        canvas.translate(e8aVar.g, e8aVar.f);
        pn.drawAnimatedEmojis(canvas, e8aVar.b, e8aVar.k, 0.0f, e8aVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        E(canvas);
        canvas.restore();
        if (this.Q != null) {
            this.c0.c(getMeasuredWidth(), this.T, this.S, this.R);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void H(Canvas canvas, boolean z) {
        if (this.f) {
            if (R() && !z) {
                return;
            }
            if (!R() && z) {
                return;
            }
        }
        I(canvas, z, false, null);
    }

    public final void I(Canvas canvas, boolean z, boolean z2, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            c0(0.0f, 0.0f);
            n57 n57Var = this.g0;
            if (n57Var == null || !n57Var.e6()) {
                return;
            }
            b69 b69Var = this.d0;
            b69Var.getClass();
            b69Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            ol1 ol1Var = this.A0;
            float f = ol1Var.b ? ol1Var.c : 1.0f;
            if (z2) {
                b69Var.e(canvas2, f);
            } else {
                b69Var.d(canvas2, f, num);
            }
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter J(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF L(int i) {
        return null;
    }

    public CharSequence M(n57 n57Var) {
        return null;
    }

    public final Paint N(float f, int i) {
        Paint paint;
        nl1 nl1Var = this.f0;
        if (nl1Var != null) {
            lu6 lu6Var = (lu6) nl1Var;
            if (i == 1) {
                j08 j08Var = ((w47) lu6Var.d).h;
                j08Var.A0 = true;
                on0 on0Var = (on0) lu6Var.c;
                boolean z = j08Var.G0;
                if (on0Var.r != z) {
                    on0Var.r = z;
                    if (on0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        pm.p2(colorMatrix, on0Var.r ? 0.97f : 0.92f);
                        pm.h(colorMatrix, on0Var.r ? 0.12f : -0.06f);
                        on0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        on0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = on0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint P(String str) {
        nl1 nl1Var = this.f0;
        if (nl1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((lu6) nl1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        ave aveVar = this.p0;
        Paint c = aveVar != null ? aveVar.c(str) : null;
        return c != null ? c : eve.W0(str);
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        if (this.l0 >= 0) {
            return false;
        }
        ave aveVar = this.p0;
        return aveVar != null ? aveVar.g() : eve.X.e();
    }

    public final void S() {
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

    public final void U() {
        ml1 ml1Var = this.o0;
        if (ml1Var != null && ml1Var.l()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int V() {
        return -1;
    }

    public boolean W(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void X(CharacterStyle characterStyle) {
        if (this.o0 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.o0.t(this, this.g0.S1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.n;
            if (uRLSpan instanceof dff) {
                TLObject tLObject = ((dff) uRLSpan).c;
                if (tLObject instanceof xvb) {
                    dp4.m(this.o0.B(), -this.o0.a(), (xvb) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof dff) {
                TLObject tLObject2 = ((dff) uRLSpan2).c;
                if (tLObject2 instanceof cvb) {
                    this.o0.O((cvb) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.o0.K(this, this.g0.S1());
        } else if (url.startsWith("http")) {
            i4h.u(getContext(), url);
        } else {
            this.o0.M(Long.parseLong(url));
        }
    }

    public final void Z(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? md6.M0(2131748098, "MessageScheduledUntilOnline") : md6.a0("MessageScheduledOn", null, 2131748134, md6.u(i, false)) : md6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            h0(z2);
        }
    }

    @Override // am5
    public final boolean a() {
        return false;
    }

    public void a0(n57 n57Var, boolean z) {
        sfc sfcVar;
        pl1 pl1Var;
        StaticLayout staticLayout;
        if (n57Var != null) {
            if (this.g0 != n57Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), n57Var.v)) || (!(this.b0 || n57Var.C == null) || z || n57Var.M1))) {
                boolean z2 = i21.a;
                this.v0 = null;
                n57 n57Var2 = this.g0;
                byte b = 0;
                boolean z3 = n57Var2 == null || n57Var2.m1 != n57Var.m1;
                if (!z3) {
                    n57Var.o1 = n57Var2.o1;
                }
                this.g0 = n57Var;
                n57Var.M1 = false;
                this.b0 = n57Var.C != null;
                this.y = 0;
                if (z3 || n57Var.H) {
                    n57Var.H = false;
                    a9c a9cVar = n57Var.k;
                    boolean z4 = (a9cVar == null || (sfcVar = a9cVar.reactions) == null || !sfcVar.reactions_as_tags) ? false : true;
                    boolean e6 = n57Var.e6();
                    ave aveVar = this.p0;
                    b69 b69Var = this.d0;
                    if (e6) {
                        b69Var.r(n57Var, z4, aveVar);
                    } else {
                        b69Var.r(null, false, aveVar);
                    }
                }
                if (n57Var.J0 != -1) {
                    bai.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(pm.M(250.0f), yh5.a(n57Var.v, (TextPaint) P("paintChatActionText")));
                    bu8 X0 = pg1.X0(n57Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                s92 s92Var = n57Var.U;
                s92 s92Var2 = s92.b;
                if (s92Var == s92Var2) {
                    s92Var2 = s92.a(n57Var);
                }
                boolean z5 = s92Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != n57Var && this.o0 != null) {
                    this.h0 = n57Var;
                    post(new qi1(this, n57Var, (byte) 4));
                }
                t(n57Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = pm.M(33.0f);
                    f5f f5fVar = this.Q;
                    if (f5fVar == null) {
                        pl1Var = this;
                        f5f f5fVar2 = new f5f(this.w, pl1Var, this.p0, this.c0, true);
                        pl1Var.Q = f5fVar2;
                        f5fVar2.t = new ll1(pl1Var, b);
                        f5fVar = f5fVar2;
                    } else {
                        pl1Var = this;
                    }
                    if (!f5fVar.e(pl1Var.g0)) {
                        pl1Var.Q.b();
                        pl1Var.Q = null;
                        pl1Var.O = 0;
                    } else if (pl1Var.s0) {
                        pl1Var.Q.a();
                    }
                } else {
                    pl1Var = this;
                    f5f f5fVar3 = pl1Var.Q;
                    if (f5fVar3 != null) {
                        f5fVar3.b();
                        pl1Var.Q = null;
                    }
                    pl1Var.O = 0;
                }
                int paddingTop = pl1Var.getPaddingTop();
                int i = pl1Var.O;
                if (paddingTop != i) {
                    pl1Var.setPadding(0, i, 0, 0);
                }
                dp4.b(n57Var);
                pl1Var.requestLayout();
            }
        }
    }

    public final void c0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    public final void d0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(im2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == jq7.r4) {
            invalidate();
        } else if (i == jq7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    @Override // am5
    public final boolean g() {
        return false;
    }

    public boolean g0() {
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ah0
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override // ah0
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

    public f57 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public ml1 getDelegate() {
        return this.o0;
    }

    @Override // am5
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

    public s92 getItemType() {
        return s92.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // am5
    public n57 getMessageObject() {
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

    public b69 getReactionsLayout() {
        return this.d0;
    }

    public ave getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        e8a e8aVar = this.x;
        return e8aVar.f + e8aVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        n57 n57Var = this.g0;
        return (n57Var == null || !n57Var.t2) ? (TextPaint) P("paintChatActionText") : (TextPaint) P("paintChatActionText2");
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

    public ol1 getTransitionParams() {
        return this.A0;
    }

    public final void h0(boolean z) {
        if (getMeasuredWidth() != 0) {
            z(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (this.a0) {
            v();
        } else if (z) {
            pm.h3(new ll1(this, (byte) 1));
        } else {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        S();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // am5
    public final boolean j() {
        return false;
    }

    @Override // am5
    public final boolean k() {
        return false;
    }

    @Override // am5
    public final void l(aqc aqcVar, boolean z, float f, float f2) {
        ml1 ml1Var = this.o0;
        if (ml1Var != null) {
            ml1Var.v(this, aqcVar, z, f, f2);
        }
    }

    @Override // ah0
    public final boolean n() {
        ml1 ml1Var = this.o0;
        if (ml1Var == null) {
            return false;
        }
        if (ml1Var.m0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        ml1 ml1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (ml1Var = this.o0) == null || ml1Var.l()) ? false : true;
        e8a e8aVar = this.x;
        e8aVar.k = pn.update(0, e8aVar.a, z, e8aVar.k, e8aVar.b);
        jq7.e().b(this, jq7.r4);
        b69 b69Var = this.d0;
        ArrayList arrayList = b69Var.s;
        b69Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((y59) arrayList.get(i)).a();
        }
        f5f f5fVar = this.Q;
        if (f5fVar != null) {
            f5fVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        e8a e8aVar = this.x;
        pn.release(e8aVar.a, e8aVar.k);
        jq7.e().n(this, jq7.r4);
        this.A0.a = false;
        this.d0.p();
        f5f f5fVar = this.Q;
        if (f5fVar != null) {
            f5fVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        B(canvas, false);
        C(canvas);
        e8a e8aVar = this.x;
        StaticLayout staticLayout = e8aVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        ml1 ml1Var = this.o0;
        boolean z = ml1Var == null || ml1Var.l();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = e8aVar.h;
        if (e8aVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(e8aVar.g, e8aVar.f);
            canvas.save();
            wna.d(canvas, arrayList);
            e8aVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                pn.drawAnimatedEmojis(canvas2, e8aVar.b, e8aVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wna wnaVar = (wna) obj;
                wnaVar.h(e8aVar.b.getPaint().getColor());
                wnaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        H(canvas2, false);
        ol1 ol1Var = this.A0;
        ol1Var.a = true;
        ol1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        n57 n57Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && n57Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : n57Var.v);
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
        n57 n57Var = this.g0;
        e8a e8aVar = this.x;
        if (n57Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(14.0f) + this.O + e8aVar.d);
            return;
        }
        Y();
        int max = Math.max(pm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        int cardExtraHeight = n57Var != null ? getCardExtraHeight() : 0;
        int V = V();
        b69 b69Var = this.d0;
        if (V >= 0 && !b69Var.p) {
            int M = pm.M(8.0f) + b69Var.m;
            b69Var.n = M;
            V += M;
        }
        if (this.g0 != null && !b69Var.p) {
            int M2 = pm.M(8.0f) + b69Var.m;
            b69Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (V >= 0) {
            setMeasuredDimension(max, i3 + V);
        } else {
            setMeasuredDimension(max, pm.M(14.0f) + i3 + e8aVar.d + cardExtraHeight);
        }
        b69Var.c = (getMeasuredHeight() - getPaddingTop()) - b69Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        a9c a9cVar;
        boolean z;
        a9c a9cVar2;
        n57 n57Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        e8a e8aVar = this.x;
        boolean z2 = true;
        if (n57Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= e8aVar.n && f <= e8aVar.o) {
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
        f5f f5fVar = this.Q;
        if ((f5fVar != null && f5fVar.d(motionEvent, false)) || W(motionEvent, false) || this.d0.c(motionEvent) || W(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (a9cVar2 = n57Var.k) != null && dj0.r(a9cVar2.action, lcc.class, mcc.class, ncc.class)) {
                this.r = true;
                s();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                m();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < e8aVar.n || f > e8aVar.o) {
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
                u51 u51Var = this.e;
                if (action == 1) {
                    this.r = false;
                    u51Var.c(false);
                    if (this.o0 != null && n57Var.C != null && (a9cVar = n57Var.k) != null && dj0.r(a9cVar.action, occ.class, pcc.class, lcc.class, mcc.class, ncc.class)) {
                        this.o0.K(this, this.g0.S1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    u51Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = e8aVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= e8aVar.e) {
                    float f2 = e8aVar.f;
                    if (y >= f2 && f <= r9 + e8aVar.c && y <= r10 + e8aVar.d) {
                        float f3 = f - e8aVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = e8aVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= e8aVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = e8aVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = n57Var.v;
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
                                X(uRLSpan2);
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

    public void setDelegate(ml1 ml1Var) {
        this.o0 = ml1Var;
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

    public void setMessageObject(n57 n57Var) {
        a0(n57Var, false);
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

    public void setPaintsOverride(nl1 nl1Var) {
        this.f0 = nl1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            U();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        e8a e8aVar = this.x;
        e8aVar.j = z;
        ArrayList arrayList = e8aVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wna) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        a9c a9cVar;
        b9c b9cVar;
        int i;
        fec fecVar;
        jlb O0;
        w8d w8dVar;
        n57 n57Var = this.g0;
        if (n57Var != null) {
            charSequence = M(n57Var);
            if (charSequence == null) {
                boolean u3 = n57Var.u3();
                int i2 = this.w;
                if (u3) {
                    charSequence = n57Var.k.media.user_id != yhf.h(i2).e() ? c4b.e(new Object[0], 2131750796, true) : c4b.e(new Object[]{rd7.w1(i2).b2(Long.valueOf(n57.E0(n57Var.k))).first_name}, 2131750795, true);
                } else {
                    ml1 ml1Var = this.o0;
                    if (ml1Var != null && ml1Var.b() == 0 && n57.R4(n57Var)) {
                        xvb g = rd7.w1(i2).m4.g(-n57.E0(n57Var.k), n57.j2(i2, n57Var.k, true, false));
                        int i3 = dp4.a;
                        if (g != null) {
                            b9c b9cVar2 = n57Var.k.action;
                            if (b9cVar2 instanceof qcc) {
                                charSequence = pm.L2(md6.M0(2131743352, null), dp4.j(g, null, null), "%s");
                            } else if (b9cVar2 instanceof rcc) {
                                rcc rccVar = (rcc) b9cVar2;
                                long d1 = n57Var.d1();
                                boolean D = pth.D(d1);
                                int i4 = n57Var.K1;
                                if (D) {
                                    w8dVar = rd7.w1(i4).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = rd7.w1(i4).O0(Long.valueOf(-d1));
                                    w8dVar = null;
                                }
                                String m = w8dVar != null ? wu2.m(0, w8dVar.first_name, w8dVar.last_name) : O0 != null ? O0.title : null;
                                int i5 = rccVar.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = pm.L2(md6.M0(rccVar.hidden ? 2131743370 : 2131743356, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = pm.L2(pm.L2(md6.M0(rccVar.closed ? 2131743353 : 2131743348, null), dp4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            yvb yvbVar = new yvb();
                                            yvbVar.icon_emoji_id = rccVar.icon_emoji_id;
                                            yvbVar.title = rccVar.title;
                                            charSequence = pm.L2(pm.L2(md6.M0(2131743349, null), dp4.j(yvbVar, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = pm.L2(pm.L2(md6.M0(2131743350, null), rccVar.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        yvb yvbVar2 = new yvb();
                                        yvbVar2.icon_emoji_id = rccVar.icon_emoji_id;
                                        yvbVar2.title = "";
                                        charSequence = pm.L2(pm.L2(md6.M0(2131743351, null), dp4.j(yvbVar2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                a9c a9cVar2 = n57Var.k;
                if (a9cVar2 == null || (fecVar = a9cVar2.media) == null || fecVar.ttl_seconds == 0) {
                    charSequence = pn.cloneSpans(n57Var.v);
                } else if (fecVar.photo != null) {
                    charSequence = md6.M0(2131753900, null);
                } else {
                    dsb dsbVar = fecVar.document;
                    charSequence = ((dsbVar instanceof ssb) || ((fecVar instanceof kec) && dsbVar == null)) ? fecVar.voice ? md6.M0(2131753882, null) : fecVar.round ? md6.M0(2131753893, null) : md6.M0(2131753885, null) : pn.cloneSpans(n57Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        n57 n57Var2 = this.g0;
        CharSequence charSequence2 = (n57Var2 == null || !n57Var2.k2) ? charSequence : "";
        if (n57Var2 != null && (a9cVar = n57Var2.k) != null && (b9cVar = a9cVar.action) != null) {
            if (b9cVar instanceof occ) {
                i = R.drawable.mini_checklist_add;
            } else if (b9cVar instanceof pcc) {
                pcc pccVar = (pcc) b9cVar;
                i = pccVar.incompleted.size() > pccVar.completed.size() ? R.drawable.mini_checklist_undone : R.drawable.mini_checklist_done;
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                spannableStringBuilder.insert(0, (CharSequence) "i ");
                spannableStringBuilder.setSpan(new jm2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        z(this.y, charSequence2);
        if (w()) {
            e8a e8aVar = this.x;
            e8aVar.b = null;
            e8aVar.c = 0;
            e8aVar.d = 0;
            e8aVar.f = 0;
            e8aVar.m = true;
            Stack stack = e8aVar.i;
            ArrayList arrayList = e8aVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            pn.release(e8aVar.a, e8aVar.k);
            e8aVar.k = null;
        }
        if (n57Var != null) {
            u(charSequence2);
        }
        int M = pm.M(12.0f);
        b69 b69Var = this.d0;
        b69Var.b = M;
        b69Var.o(this.y - pm.M(24.0f), 1);
    }

    public boolean w() {
        return false;
    }

    public final boolean x(float f, int i) {
        b69 b69Var = this.d0;
        if (!b69Var.H) {
            return false;
        }
        float y = getY() + b69Var.c;
        return y > f && (y + ((float) b69Var.m)) - ((float) pm.M(16.0f)) < ((float) i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108 A[LOOP:0: B:31:0x0106->B:32:0x0108, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(int i, CharSequence charSequence) {
        int i2;
        float min;
        int size;
        int i3;
        ml1 ml1Var;
        int M = i - pm.M(30.0f);
        if (this.L) {
            M -= pm.M(64.0f);
        }
        int O = O(M);
        if (O >= 0) {
            int i4 = this.u0;
            if (i4 > 0) {
                O = Math.min(i4, O);
            }
            TextPaint textLayoutPaint = getTextLayoutPaint();
            textLayoutPaint.linkColor = textLayoutPaint.getColor();
            n57 n57Var = this.g0;
            boolean z = n57Var == null || !n57Var.k2;
            StaticLayout A = A(O, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + pm.M(7.0f);
            boolean z2 = (!this.f || (ml1Var = this.o0) == null || ml1Var.l()) ? false : true;
            e8a e8aVar = this.x;
            Stack stack = e8aVar.i;
            pl1 pl1Var = e8aVar.a;
            ArrayList arrayList = e8aVar.h;
            e8aVar.b = A;
            e8aVar.m = true;
            e8aVar.k = pn.update(0, pl1Var, z2, e8aVar.k, A);
            e8aVar.c = 0;
            e8aVar.d = 0;
            if (z) {
                try {
                    int lineCount = A.getLineCount();
                    int i5 = 0;
                    while (i5 < lineCount) {
                        try {
                            min = Math.min(A.getLineWidth(i5), O);
                            i2 = textTopOffset;
                        } catch (Exception e) {
                            e = e;
                            i2 = textTopOffset;
                        }
                        try {
                            e8aVar.d = (int) Math.max(e8aVar.d, Math.ceil(A.getLineBottom(i5)));
                            try {
                                e8aVar.c = (int) Math.max(e8aVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                xc4.g(e, true);
                                e8aVar.e = (i - e8aVar.c) / 2;
                                e8aVar.f = i2;
                                e8aVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : e8aVar.e;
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
                            xc4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            e8aVar.e = (i - e8aVar.c) / 2;
            e8aVar.f = i2;
            e8aVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : e8aVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = e8aVar.e;
                wna.a(pl1Var, A, i6, e8aVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((wna) obj).invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        S();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        S();
    }

    public void Y() {
    }

    public void C(Canvas canvas) {
    }

    public void E(Canvas canvas) {
    }

    public int O(int i) {
        return i;
    }

    public void u(CharSequence charSequence) {
    }

    @Override // am5
    public final void b(boolean z, boolean z2) {
    }

    public pl1(Context context) {
        this(null, context, false);
    }

    public void D(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(n57 n57Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
