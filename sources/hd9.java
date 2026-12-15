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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hd9 extends FrameLayout {
    public int E;
    public boolean F;
    public u9b G;
    public final ed9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final ed9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ jd9 Q;
    public final gd9 a;
    public final gd9 b;
    public final gd9 c;
    public final ImageReceiver d;
    public xd9 e;
    public wt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd9(jd9 jd9Var, Context context) {
        super(context);
        this.Q = jd9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new ed9(this, b2);
        this.J = 1.0f;
        this.L = new ed9(this, b);
        this.P = true;
        gd9 gd9Var = new gd9(this, context, b2);
        this.a = gd9Var;
        gd9 gd9Var2 = new gd9(this, context, b);
        this.b = gd9Var2;
        gd9Var.getImageReceiver().M(0);
        gd9Var.getImageReceiver().v0 = false;
        gd9 gd9Var3 = new gd9(this, context, (byte) 2);
        this.c = gd9Var3;
        addView(gd9Var, h3f.e(34, 34, 17));
        addView(gd9Var3, h3f.e(34, 34, 17));
        addView(gd9Var2, h3f.e(34, 34, 17));
        if (jd9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        gd9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        gd9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        gd9Var2.a.M(0);
        ImageReceiver imageReceiver = gd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        gd9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        gd9 gd9Var = this.b;
        qm qmVar = gd9Var.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : gd9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        jd9 jd9Var = this.Q;
        if (jd9Var.y0 != null || this.O || !jd9Var.H0) {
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
        bm.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new e29(this, (byte) 11));
            this.K.setDuration(150L);
            this.K.setInterpolator(f73.h);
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
        bm.g3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        jd9 jd9Var = this.Q;
        gd9 gd9Var = this.b;
        if (z) {
            bm.r(this.H);
            gd9 gd9Var2 = this.a;
            if (gd9Var2.getImageReceiver().y() != null && !gd9Var2.getImageReceiver().y().u()) {
                gd9Var2.getImageReceiver().y().stop();
                if (jd9Var.k0) {
                    gd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    gd9Var2.getImageReceiver().y().J(gd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            gd9Var.setVisibility(4);
            gd9Var2.setVisibility(0);
            this.w = false;
            gd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            gd9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            gd9Var.animate().cancel();
            if (jd9Var.O0) {
                gd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                gd9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                gd9Var.setScaleY(0.0f);
                gd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, xd9 xd9Var) {
        jd9 jd9Var = this.Q;
        yxb yxbVar = jd9Var.l0;
        byte b = jd9Var.N0;
        f(xd9Var, false);
        xd9 xd9Var2 = this.e;
        if (xd9Var2 != null && xd9Var2.equals(xd9Var)) {
            this.E = i;
            e(xd9Var);
            return;
        }
        boolean p = dlc.h(jd9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && xd9Var.d && !p);
        this.I = z;
        gd9 gd9Var = this.b;
        if (z && this.f == null) {
            wt8 wt8Var = new wt8(1, null, getContext());
            this.f = wt8Var;
            wt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(gd9Var.getImageReceiver());
            addView(this.f, h3f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        wt8 wt8Var2 = this.f;
        if (wt8Var2 != null) {
            wt8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = xd9Var;
        this.r = xd9Var.a || (xd9Var.f != null && ((jd9Var.n() || jd9Var.H0) && ye6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        xd9 xd9Var3 = this.e;
        boolean z2 = xd9Var3.a;
        gd9 gd9Var2 = this.c;
        gd9 gd9Var3 = this.a;
        if (z2 || xd9Var3.f != null) {
            e(xd9Var);
            gd9Var2.setAnimatedEmojiDrawable(null);
            if (gd9Var3.getImageReceiver().y() != null) {
                gd9Var3.getImageReceiver().y().J(0, false, false);
            }
            wt8 wt8Var3 = this.f;
            if (wt8Var3 != null) {
                wt8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            gd9Var2.getImageReceiver().f();
            gd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, jd9Var.K, this.e.g);
            qm qmVar2 = new qm(3, jd9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = cyb.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                ezb.x(this, qmVar, i2, yxbVar, mode2);
                ezb.x(this, qmVar2, i2, yxbVar, mode2);
            }
            gd9Var2.setAnimatedEmojiDrawable(qmVar);
            gd9Var.setAnimatedEmojiDrawable(qmVar2);
            wt8 wt8Var4 = this.f;
            if (wt8Var4 != null) {
                wt8Var4.setAnimatedEmojiDrawable(qmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            gd9Var3.setVisibility(0);
            gd9Var.setVisibility(8);
        } else {
            gd9Var3.setVisibility(8);
            gd9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = gd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = gd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = gd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = gd9Var3.getLayoutParams();
        int M2 = bm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        hm hmVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - bm.M(1.0f);
            xd9 xd9Var = this.e;
            jd9 jd9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (xd9Var == null || !xd9Var.a) ? jd9Var.I0 : jd9Var.J0);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (this.E == 0) {
                hmVar.r0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                hmVar.q0(this.x ? bm.M(6.0f) : 0);
            }
        }
        xd9 xd9Var2 = this.e;
        if (xd9Var2 != null && xd9Var2.a && this.G != null && ye6.e(8200) && ye6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            db9 y = this.a.getImageReceiver().y();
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
    public final void e(xd9 xd9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        gd9 gd9Var;
        hqb hqbVar;
        ?? r14;
        TLRPC.Document document;
        jd9 jd9Var = this.Q;
        byte b = jd9Var.N0;
        gd9 gd9Var2 = this.a;
        gd9 gd9Var3 = this.b;
        if (xd9Var != null && xd9Var.a) {
            gd9Var2.getImageReceiver().g0(new db9(R.raw.star_reaction, bm.M(30.0f), bm.M(30.0f)));
            gd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new u9b(1, goa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && xd9Var != null && xd9Var.f != null) {
            gd9Var2.getImageReceiver().g0(qy3.g(xd9Var.f));
            gd9Var3.getImageReceiver().g0(qy3.g(xd9Var.f));
            return;
        }
        xd9 xd9Var2 = this.e;
        if (xd9Var2.b) {
            lj7 s1 = lj7.s1(jd9Var.K);
            long j = this.e.g;
            if (s1.b5 != null) {
                for (int i = 0; i < s1.b5.documents.size(); i++) {
                    if (s1.b5.documents.get(i).id == j) {
                        document = s1.b5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            gd9Var3.getImageReceiver().Z(st5.b(document), "60_60_firstframe", null, null, this.r ? null : ks3.f(document, cyb.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (xd9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) py6.d0(jd9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                hqb f = ks3.f(tL_availableReaction2.activate_animation, cyb.g6, 0.2f, null);
                if (!ye6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    gd9Var = gd9Var2;
                    boolean z = false;
                    hqbVar = f;
                    if (goa.o() <= 0 || b == 4) {
                        gd9Var3.getImageReceiver().Z(st5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : hqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        gd9Var.getImageReceiver().Z(st5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, hqbVar, 0L, "tgs", xd9Var, 0);
                        gd9Var3.getImageReceiver().Z(st5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : hqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    hqbVar = f;
                    gd9Var = gd9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    gd9Var2.getImageReceiver().Z(st5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, hqbVar, 0L, "tgs", xd9Var, 0);
                    gd9Var3.getImageReceiver().Z(st5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : hqbVar, 0L, "tgs", this.e, 0);
                }
                if (gd9Var.getImageReceiver().y() != null) {
                    gd9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(st5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, hqbVar, 0L, "tgs", xd9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                py6.d0(jd9Var.K);
                py6.o1(imageReceiver, st5.b(tL_availableReaction.around_animation), td9.a());
            }
            wt8 wt8Var = this.f;
            if (wt8Var != null) {
                wt8Var.setImageReceiver(gd9Var3.getImageReceiver());
            }
        }
    }

    public final void f(xd9 xd9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(xd9Var);
        this.x = contains;
        if (contains != z2) {
            gd9 gd9Var = this.b;
            gd9 gd9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = gd9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
                gd9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(f73Var).start();
            } else {
                gd9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                gd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                gd9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                gd9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        xd9 xd9Var = this.e;
        if (xd9Var != null) {
            String str = xd9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(hi6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        id9 id9Var;
        if (this.P) {
            jd9 jd9Var = this.Q;
            if (jd9Var.R == null) {
                int action = motionEvent.getAction();
                ed9 ed9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = jd9Var.N0) != 3 && b != 4 && b != 5 && ((id9Var = jd9Var.h0) == null || id9Var.n())) {
                        bm.g3(ed9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((jd9Var.m0 == null || jd9Var.o0 > 0.8f) && jd9Var.h0 != null)) {
                    jd9Var.s0 = true;
                    if (System.currentTimeMillis() - jd9Var.t0 > 300) {
                        jd9Var.t0 = System.currentTimeMillis();
                        jd9Var.h0.m(this, this.e, jd9Var.o0 > 0.8f, false);
                    }
                }
                if (!jd9Var.s0 && jd9Var.m0 != null) {
                    jd9Var.p0 = 0.0f;
                    float f = jd9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jd9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new yc9(jd9Var, f));
                    jd9Var.R.addListener(new d58(jd9Var, b2));
                    jd9Var.R.setDuration(150L);
                    jd9Var.R.setInterpolator(f73.f);
                    jd9Var.R.start();
                }
                bm.r(ed9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
