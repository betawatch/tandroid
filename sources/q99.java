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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class q99 extends FrameLayout {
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
    public final /* synthetic */ s99 Q;
    public final p99 a;
    public final p99 b;
    public final p99 c;
    public final ImageReceiver d;
    public ga9 e;
    public iq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q99(s99 s99Var, Context context) {
        super(context);
        this.Q = s99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new m99(this, b2);
        this.J = 1.0f;
        this.L = new m99(this, b);
        this.P = true;
        p99 p99Var = new p99(this, context, b2);
        this.a = p99Var;
        p99 p99Var2 = new p99(this, context, b);
        this.b = p99Var2;
        p99Var.getImageReceiver().M(0);
        p99Var.getImageReceiver().v0 = false;
        p99 p99Var3 = new p99(this, context, (byte) 2);
        this.c = p99Var3;
        addView(p99Var, sye.e(34, 34, 17));
        addView(p99Var3, sye.e(34, 34, 17));
        addView(p99Var2, sye.e(34, 34, 17));
        if (s99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        p99Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        p99Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        p99Var2.a.M(0);
        ImageReceiver imageReceiver = p99Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        p99Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        p99 p99Var = this.b;
        em emVar = p99Var.e;
        ImageReceiver imageReceiver = emVar != null ? emVar.k : p99Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        s99 s99Var = this.Q;
        if (s99Var.y0 != null || this.O || !s99Var.H0) {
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
        pl.r(this.H);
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
            this.K.setInterpolator(k63.h);
            this.K.setStartDelay((long) (i * this.Q.c));
            this.K.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().y() == null || this.a.getImageReceiver().y().u() || this.n) {
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().u()) {
                this.a.getImageReceiver().y().J(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.F = false;
            this.a.getImageReceiver().y().stop();
            this.a.getImageReceiver().y().J(0, false, false);
            this.H.run();
            return;
        }
        this.F = true;
        this.a.getImageReceiver().y().stop();
        this.a.getImageReceiver().y().J(0, false, false);
        pl.f3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        s99 s99Var = this.Q;
        p99 p99Var = this.b;
        if (z) {
            pl.r(this.H);
            p99 p99Var2 = this.a;
            if (p99Var2.getImageReceiver().y() != null && !p99Var2.getImageReceiver().y().u()) {
                p99Var2.getImageReceiver().y().stop();
                if (s99Var.k0) {
                    p99Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    p99Var2.getImageReceiver().y().J(p99Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            p99Var.setVisibility(4);
            p99Var2.setVisibility(0);
            this.w = false;
            p99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            p99Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            p99Var.animate().cancel();
            if (s99Var.O0) {
                p99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                p99Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                p99Var.setScaleY(0.0f);
                p99Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ga9 ga9Var) {
        s99 s99Var = this.Q;
        stb stbVar = s99Var.l0;
        byte b = s99Var.N0;
        f(ga9Var, false);
        ga9 ga9Var2 = this.e;
        if (ga9Var2 != null && ga9Var2.equals(ga9Var)) {
            this.E = i;
            e(ga9Var);
            return;
        }
        boolean p = ygc.h(s99Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && ga9Var.d && !p);
        this.I = z;
        p99 p99Var = this.b;
        if (z && this.f == null) {
            iq8 iq8Var = new iq8(1, null, getContext());
            this.f = iq8Var;
            iq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(p99Var.getImageReceiver());
            addView(this.f, sye.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        iq8 iq8Var2 = this.f;
        if (iq8Var2 != null) {
            iq8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = ga9Var;
        this.r = ga9Var.a || (ga9Var.f != null && ((s99Var.n() || s99Var.H0) && hc6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ga9 ga9Var3 = this.e;
        boolean z2 = ga9Var3.a;
        p99 p99Var2 = this.c;
        p99 p99Var3 = this.a;
        if (z2 || ga9Var3.f != null) {
            e(ga9Var);
            p99Var2.setAnimatedEmojiDrawable(null);
            if (p99Var3.getImageReceiver().y() != null) {
                p99Var3.getImageReceiver().y().J(0, false, false);
            }
            iq8 iq8Var3 = this.f;
            if (iq8Var3 != null) {
                iq8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            p99Var2.getImageReceiver().f();
            p99Var.getImageReceiver().f();
            em emVar = new em(4, s99Var.K, this.e.g);
            em emVar2 = new em(3, s99Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                emVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                emVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = wtb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                uub.x(this, emVar, i2, stbVar, mode2);
                uub.x(this, emVar2, i2, stbVar, mode2);
            }
            p99Var2.setAnimatedEmojiDrawable(emVar);
            p99Var.setAnimatedEmojiDrawable(emVar2);
            iq8 iq8Var4 = this.f;
            if (iq8Var4 != null) {
                iq8Var4.setAnimatedEmojiDrawable(emVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            p99Var3.setVisibility(0);
            p99Var.setVisibility(8);
        } else {
            p99Var3.setVisibility(8);
            p99Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = p99Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = p99Var.getLayoutParams();
        int M = pl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = p99Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = p99Var3.getLayoutParams();
        int M2 = pl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        vl vlVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - pl.M(1.0f);
            ga9 ga9Var = this.e;
            s99 s99Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (ga9Var == null || !ga9Var.a) ? s99Var.I0 : s99Var.J0);
        }
        em emVar = this.b.e;
        if (emVar != null && (vlVar = emVar.k) != null) {
            if (this.E == 0) {
                vlVar.r0(pl.M(6.0f), 0, 0, pl.M(6.0f));
            } else {
                vlVar.q0(this.x ? pl.M(6.0f) : 0);
            }
        }
        ga9 ga9Var2 = this.e;
        if (ga9Var2 != null && ga9Var2.a && this.G != null && hc6.e(8200) && hc6.e(131072)) {
            RectF rectF = pl.P;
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
    public final void e(ga9 ga9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        p99 p99Var;
        cmb cmbVar;
        ?? r14;
        TLRPC.Document document;
        s99 s99Var = this.Q;
        byte b = s99Var.N0;
        p99 p99Var2 = this.a;
        p99 p99Var3 = this.b;
        if (ga9Var != null && ga9Var.a) {
            p99Var2.getImageReceiver().g0(new l79(R.raw.star_reaction, pl.M(30.0f), pl.M(30.0f)));
            p99Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new q5b(1, mka.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && ga9Var != null && ga9Var.f != null) {
            p99Var2.getImageReceiver().g0(tx3.g(ga9Var.f));
            p99Var3.getImageReceiver().g0(tx3.g(ga9Var.f));
            return;
        }
        ga9 ga9Var2 = this.e;
        if (ga9Var2.b) {
            ah7 s1 = ah7.s1(s99Var.K);
            long j = this.e.g;
            if (s1.Z4 != null) {
                for (int i = 0; i < s1.Z4.documents.size(); i++) {
                    if (s1.Z4.documents.get(i).id == j) {
                        document = s1.Z4.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            p99Var3.getImageReceiver().Z(er5.b(document), "60_60_firstframe", null, null, this.r ? null : nr3.f(document, wtb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (ga9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) iw6.d0(s99Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                cmb f = nr3.f(tL_availableReaction2.activate_animation, wtb.m6, 0.2f, null);
                if (!hc6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    p99Var = p99Var2;
                    boolean z = false;
                    cmbVar = f;
                    if (mka.o() <= 0 || b == 4) {
                        p99Var3.getImageReceiver().Z(er5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : cmbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        p99Var.getImageReceiver().Z(er5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", ga9Var, 0);
                        p99Var3.getImageReceiver().Z(er5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : cmbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    cmbVar = f;
                    p99Var = p99Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    p99Var2.getImageReceiver().Z(er5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, cmbVar, 0L, "tgs", ga9Var, 0);
                    p99Var3.getImageReceiver().Z(er5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : cmbVar, 0L, "tgs", this.e, 0);
                }
                if (p99Var.getImageReceiver().y() != null) {
                    p99Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(er5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, cmbVar, 0L, "tgs", ga9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                iw6.d0(s99Var.K);
                iw6.o1(imageReceiver, er5.b(tL_availableReaction.around_animation), ca9.a());
            }
            iq8 iq8Var = this.f;
            if (iq8Var != null) {
                iq8Var.setImageReceiver(p99Var3.getImageReceiver());
            }
        }
    }

    public final void f(ga9 ga9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ga9Var);
        this.x = contains;
        if (contains != z2) {
            p99 p99Var = this.b;
            p99 p99Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = p99Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                k63 k63Var = k63.h;
                duration.setInterpolator(k63Var).start();
                p99Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(k63Var).start();
            } else {
                p99Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                p99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                p99Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                p99Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        ga9 ga9Var = this.e;
        if (ga9Var != null) {
            String str = ga9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(qf6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        r99 r99Var;
        if (this.P) {
            s99 s99Var = this.Q;
            if (s99Var.R == null) {
                int action = motionEvent.getAction();
                m99 m99Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = s99Var.N0) != 3 && b != 4 && b != 5 && ((r99Var = s99Var.h0) == null || r99Var.l())) {
                        pl.f3(m99Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((s99Var.m0 == null || s99Var.o0 > 0.8f) && s99Var.h0 != null)) {
                    s99Var.s0 = true;
                    if (System.currentTimeMillis() - s99Var.t0 > 300) {
                        s99Var.t0 = System.currentTimeMillis();
                        s99Var.h0.k(this, this.e, s99Var.o0 > 0.8f, false);
                    }
                }
                if (!s99Var.s0 && s99Var.m0 != null) {
                    s99Var.p0 = 0.0f;
                    float f = s99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    s99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new g99(s99Var, f));
                    s99Var.R.addListener(new o18(s99Var, b2));
                    s99Var.R.setDuration(150L);
                    s99Var.R.setInterpolator(k63.f);
                    s99Var.R.start();
                }
                pl.r(m99Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
