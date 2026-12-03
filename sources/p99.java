// default package

import android.animation.LayoutTransition;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class p99 extends FrameLayout {
    public int E;
    public boolean F;
    public q5b G;
    public final m99 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final m99 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ r99 Q;
    public final o99 a;
    public final o99 b;
    public final o99 c;
    public final ImageReceiver d;
    public fa9 e;
    public iq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p99(r99 r99Var, Context context) {
        super(context);
        this.Q = r99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new m99(this, b2);
        this.J = 1.0f;
        this.L = new m99(this, b);
        this.P = true;
        o99 o99Var = new o99(this, context, b2);
        this.a = o99Var;
        o99 o99Var2 = new o99(this, context, b);
        this.b = o99Var2;
        o99Var.getImageReceiver().M(0);
        o99Var.getImageReceiver().v0 = false;
        o99 o99Var3 = new o99(this, context, (byte) 2);
        this.c = o99Var3;
        addView(o99Var, tye.e(34, 34, 17));
        addView(o99Var3, tye.e(34, 34, 17));
        addView(o99Var2, tye.e(34, 34, 17));
        if (r99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        o99Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        o99Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        o99Var2.a.M(0);
        ImageReceiver imageReceiver = o99Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        o99Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        o99 o99Var = this.b;
        dm dmVar = o99Var.e;
        ImageReceiver imageReceiver = dmVar != null ? dmVar.k : o99Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        r99 r99Var = this.Q;
        if (r99Var.y0 != null || this.O || !r99Var.H0) {
            imageReceiver.y().start();
        } else if (imageReceiver.y().b0 <= 2) {
            imageReceiver.y().stop();
        }
    }

    public final void b(int i) {
        if (!this.Q.k0) {
            c();
            this.n = true;
            if (this.r) {
                return;
            }
            this.b.setVisibility(0);
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        ol.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new p89(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(j63.h);
            this.K.setStartDelay((long) (i * this.Q.c));
            this.K.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().y() == null || this.a.getImageReceiver().y().t() || this.n) {
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.F = false;
            this.a.getImageReceiver().y().stop();
            this.a.getImageReceiver().y().I(0, false, false);
            this.H.run();
            return;
        }
        this.F = true;
        this.a.getImageReceiver().y().stop();
        this.a.getImageReceiver().y().I(0, false, false);
        ol.e3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        r99 r99Var = this.Q;
        o99 o99Var = this.b;
        if (z) {
            ol.r(this.H);
            o99 o99Var2 = this.a;
            if (o99Var2.getImageReceiver().y() != null && !o99Var2.getImageReceiver().y().t()) {
                o99Var2.getImageReceiver().y().stop();
                if (r99Var.k0) {
                    o99Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    o99Var2.getImageReceiver().y().I(o99Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            o99Var.setVisibility(4);
            o99Var2.setVisibility(0);
            this.w = false;
            o99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            o99Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            o99Var.animate().cancel();
            if (r99Var.O0) {
                o99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                o99Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                o99Var.setScaleY(0.0f);
                o99Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, fa9 fa9Var) {
        r99 r99Var = this.Q;
        stb stbVar = r99Var.l0;
        byte b = r99Var.N0;
        f(fa9Var, false);
        fa9 fa9Var2 = this.e;
        if (fa9Var2 != null && fa9Var2.equals(fa9Var)) {
            this.E = i;
            e(fa9Var);
            return;
        }
        boolean p = ygc.h(r99Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && fa9Var.d && !p);
        this.I = z;
        o99 o99Var = this.b;
        if (z && this.f == null) {
            iq8 iq8Var = new iq8(1, null, getContext());
            this.f = iq8Var;
            iq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(o99Var.getImageReceiver());
            addView(this.f, tye.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        iq8 iq8Var2 = this.f;
        if (iq8Var2 != null) {
            iq8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = fa9Var;
        this.r = fa9Var.a || (fa9Var.f != null && ((r99Var.n() || r99Var.H0) && gc6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        fa9 fa9Var3 = this.e;
        boolean z2 = fa9Var3.a;
        o99 o99Var2 = this.c;
        o99 o99Var3 = this.a;
        if (z2 || fa9Var3.f != null) {
            e(fa9Var);
            o99Var2.setAnimatedEmojiDrawable(null);
            if (o99Var3.getImageReceiver().y() != null) {
                o99Var3.getImageReceiver().y().I(0, false, false);
            }
            iq8 iq8Var3 = this.f;
            if (iq8Var3 != null) {
                iq8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            o99Var2.getImageReceiver().f();
            o99Var.getImageReceiver().f();
            dm dmVar = new dm(4, r99Var.K, this.e.g);
            dm dmVar2 = new dm(3, r99Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                dmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                dmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = xtb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                vub.x(this, dmVar, i2, stbVar, mode2);
                vub.x(this, dmVar2, i2, stbVar, mode2);
            }
            o99Var2.setAnimatedEmojiDrawable(dmVar);
            o99Var.setAnimatedEmojiDrawable(dmVar2);
            iq8 iq8Var4 = this.f;
            if (iq8Var4 != null) {
                iq8Var4.setAnimatedEmojiDrawable(dmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            o99Var3.setVisibility(0);
            o99Var.setVisibility(8);
        } else {
            o99Var3.setVisibility(8);
            o99Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = o99Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = o99Var.getLayoutParams();
        int M = ol.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = o99Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = o99Var3.getLayoutParams();
        int M2 = ol.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        ul ulVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - ol.M(1.0f);
            fa9 fa9Var = this.e;
            r99 r99Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (fa9Var == null || !fa9Var.a) ? r99Var.I0 : r99Var.J0);
        }
        dm dmVar = this.b.e;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            if (this.E == 0) {
                ulVar.r0(ol.M(6.0f), 0, 0, ol.M(6.0f));
            } else {
                ulVar.q0(this.x ? ol.M(6.0f) : 0);
            }
        }
        fa9 fa9Var2 = this.e;
        if (fa9Var2 != null && fa9Var2.a && this.G != null && gc6.e(8200) && gc6.e(131072)) {
            RectF rectF = ol.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            l79 y = this.a.getImageReceiver().y();
            this.G.j = (int) (r2.b.size() * ((y == null || (i = y.b0) <= 30) ? 0.0f : Utilities.l((i - 30) / 30.0f)));
            this.G.g(rectF);
            this.G.d();
            this.G.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public final void e(fa9 fa9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        o99 o99Var;
        cmb cmbVar;
        ?? r14;
        TLRPC.Document document;
        r99 r99Var = this.Q;
        byte b = r99Var.N0;
        o99 o99Var2 = this.a;
        o99 o99Var3 = this.b;
        if (fa9Var != null && fa9Var.a) {
            o99Var2.getImageReceiver().g0(new l79(R.raw.star_reaction, ol.M(30.0f), ol.M(30.0f)));
            o99Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new q5b(1, mka.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && fa9Var != null && fa9Var.f != null) {
            o99Var2.getImageReceiver().g0(sx3.g(fa9Var.f));
            o99Var3.getImageReceiver().g0(sx3.g(fa9Var.f));
            return;
        }
        fa9 fa9Var2 = this.e;
        if (fa9Var2.b) {
            zg7 s1 = zg7.s1(r99Var.K);
            long j = this.e.g;
            if (s1.X4 != null) {
                for (int i = 0; i < s1.X4.documents.size(); i++) {
                    if (s1.X4.documents.get(i).id == j) {
                        document = s1.X4.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            o99Var3.getImageReceiver().Z(dr5.b(document), "60_60_firstframe", null, null, this.r ? null : mr3.f(document, xtb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (fa9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) hw6.d0(r99Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                cmb f = mr3.f(tL_availableReaction2.activate_animation, xtb.m6, 0.2f, null);
                if (!gc6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    o99Var = o99Var2;
                    boolean z = false;
                    cmbVar = f;
                    if (mka.o() <= 0 || b == 4) {
                        o99Var3.getImageReceiver().Z(dr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : cmbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        o99Var.getImageReceiver().Z(dr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", fa9Var, 0);
                        o99Var3.getImageReceiver().Z(dr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : cmbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    cmbVar = f;
                    o99Var = o99Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    o99Var2.getImageReceiver().Z(dr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", fa9Var, 0);
                    o99Var3.getImageReceiver().Z(dr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : cmbVar, 0L, "tgs", this.e, 0);
                }
                if (o99Var.getImageReceiver().y() != null) {
                    o99Var.getImageReceiver().y().I(r14, r14, true);
                }
                this.c.getImageReceiver().Z(dr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, cmbVar, 0L, "tgs", fa9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                hw6.d0(r99Var.K);
                hw6.o1(imageReceiver, dr5.b(tL_availableReaction.around_animation), ba9.a());
            }
            iq8 iq8Var = this.f;
            if (iq8Var != null) {
                iq8Var.setImageReceiver(o99Var3.getImageReceiver());
            }
        }
    }

    public final void f(fa9 fa9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(fa9Var);
        this.x = contains;
        if (contains != z2) {
            o99 o99Var = this.b;
            o99 o99Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = o99Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                o99Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(j63Var).start();
            } else {
                o99Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                o99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                o99Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                o99Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.K();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        fa9 fa9Var = this.e;
        if (fa9Var != null) {
            String str = fa9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(pf6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        q99 q99Var;
        if (this.P) {
            r99 r99Var = this.Q;
            if (r99Var.R == null) {
                int action = motionEvent.getAction();
                m99 m99Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = r99Var.N0) != 3 && b != 4 && b != 5 && ((q99Var = r99Var.h0) == null || q99Var.l())) {
                        ol.e3(m99Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((r99Var.m0 == null || r99Var.o0 > 0.8f) && r99Var.h0 != null)) {
                    r99Var.s0 = true;
                    if (System.currentTimeMillis() - r99Var.t0 > 300) {
                        r99Var.t0 = System.currentTimeMillis();
                        r99Var.h0.k(this, this.e, r99Var.o0 > 0.8f, false);
                    }
                }
                if (!r99Var.s0 && r99Var.m0 != null) {
                    r99Var.p0 = 0.0f;
                    float f = r99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    r99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new g99(r99Var, f));
                    r99Var.R.addListener(new o18(r99Var, b2));
                    r99Var.R.setDuration(150L);
                    r99Var.R.setInterpolator(j63.f);
                    r99Var.R.start();
                }
                ol.r(m99Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
