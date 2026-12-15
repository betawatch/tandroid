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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kd9 extends FrameLayout {
    public int E;
    public boolean F;
    public x9b G;
    public final hd9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final hd9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ md9 Q;
    public final jd9 a;
    public final jd9 b;
    public final jd9 c;
    public final ImageReceiver d;
    public ae9 e;
    public zt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd9(md9 md9Var, Context context) {
        super(context);
        this.Q = md9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new hd9(this, b2);
        this.J = 1.0f;
        this.L = new hd9(this, b);
        this.P = true;
        jd9 jd9Var = new jd9(this, context, b2);
        this.a = jd9Var;
        jd9 jd9Var2 = new jd9(this, context, b);
        this.b = jd9Var2;
        jd9Var.getImageReceiver().M(0);
        jd9Var.getImageReceiver().v0 = false;
        jd9 jd9Var3 = new jd9(this, context, (byte) 2);
        this.c = jd9Var3;
        addView(jd9Var, l3f.e(34, 34, 17));
        addView(jd9Var3, l3f.e(34, 34, 17));
        addView(jd9Var2, l3f.e(34, 34, 17));
        if (md9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        jd9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        jd9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        jd9Var2.a.M(0);
        ImageReceiver imageReceiver = jd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        jd9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        jd9 jd9Var = this.b;
        qm qmVar = jd9Var.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : jd9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        md9 md9Var = this.Q;
        if (md9Var.y0 != null || this.O || !md9Var.H0) {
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
            ofFloat.addUpdateListener(new h29(this, (byte) 11));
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
        md9 md9Var = this.Q;
        jd9 jd9Var = this.b;
        if (z) {
            bm.r(this.H);
            jd9 jd9Var2 = this.a;
            if (jd9Var2.getImageReceiver().y() != null && !jd9Var2.getImageReceiver().y().u()) {
                jd9Var2.getImageReceiver().y().stop();
                if (md9Var.k0) {
                    jd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    jd9Var2.getImageReceiver().y().J(jd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            jd9Var.setVisibility(4);
            jd9Var2.setVisibility(0);
            this.w = false;
            jd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            jd9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            jd9Var.animate().cancel();
            if (md9Var.O0) {
                jd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                jd9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                jd9Var.setScaleY(0.0f);
                jd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ae9 ae9Var) {
        md9 md9Var = this.Q;
        cyb cybVar = md9Var.l0;
        byte b = md9Var.N0;
        f(ae9Var, false);
        ae9 ae9Var2 = this.e;
        if (ae9Var2 != null && ae9Var2.equals(ae9Var)) {
            this.E = i;
            e(ae9Var);
            return;
        }
        boolean p = ilc.h(md9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && ae9Var.d && !p);
        this.I = z;
        jd9 jd9Var = this.b;
        if (z && this.f == null) {
            zt8 zt8Var = new zt8(1, null, getContext());
            this.f = zt8Var;
            zt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(jd9Var.getImageReceiver());
            addView(this.f, l3f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        zt8 zt8Var2 = this.f;
        if (zt8Var2 != null) {
            zt8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = ae9Var;
        this.r = ae9Var.a || (ae9Var.f != null && ((md9Var.n() || md9Var.H0) && bf6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ae9 ae9Var3 = this.e;
        boolean z2 = ae9Var3.a;
        jd9 jd9Var2 = this.c;
        jd9 jd9Var3 = this.a;
        if (z2 || ae9Var3.f != null) {
            e(ae9Var);
            jd9Var2.setAnimatedEmojiDrawable(null);
            if (jd9Var3.getImageReceiver().y() != null) {
                jd9Var3.getImageReceiver().y().J(0, false, false);
            }
            zt8 zt8Var3 = this.f;
            if (zt8Var3 != null) {
                zt8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            jd9Var2.getImageReceiver().f();
            jd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, md9Var.K, this.e.g);
            qm qmVar2 = new qm(3, md9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = gyb.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                izb.x(this, qmVar, i2, cybVar, mode2);
                izb.x(this, qmVar2, i2, cybVar, mode2);
            }
            jd9Var2.setAnimatedEmojiDrawable(qmVar);
            jd9Var.setAnimatedEmojiDrawable(qmVar2);
            zt8 zt8Var4 = this.f;
            if (zt8Var4 != null) {
                zt8Var4.setAnimatedEmojiDrawable(qmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            jd9Var3.setVisibility(0);
            jd9Var.setVisibility(8);
        } else {
            jd9Var3.setVisibility(8);
            jd9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = jd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = jd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = jd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = jd9Var3.getLayoutParams();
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
            ae9 ae9Var = this.e;
            md9 md9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (ae9Var == null || !ae9Var.a) ? md9Var.I0 : md9Var.J0);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (this.E == 0) {
                hmVar.r0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                hmVar.q0(this.x ? bm.M(6.0f) : 0);
            }
        }
        ae9 ae9Var2 = this.e;
        if (ae9Var2 != null && ae9Var2.a && this.G != null && bf6.e(8200) && bf6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            gb9 y = this.a.getImageReceiver().y();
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
    public final void e(ae9 ae9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        jd9 jd9Var;
        nqb nqbVar;
        ?? r14;
        TLRPC.Document document;
        md9 md9Var = this.Q;
        byte b = md9Var.N0;
        jd9 jd9Var2 = this.a;
        jd9 jd9Var3 = this.b;
        if (ae9Var != null && ae9Var.a) {
            jd9Var2.getImageReceiver().g0(new gb9(R.raw.star_reaction, bm.M(30.0f), bm.M(30.0f)));
            jd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new x9b(1, joa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && ae9Var != null && ae9Var.f != null) {
            jd9Var2.getImageReceiver().g0(ry3.g(ae9Var.f));
            jd9Var3.getImageReceiver().g0(ry3.g(ae9Var.f));
            return;
        }
        ae9 ae9Var2 = this.e;
        if (ae9Var2.b) {
            oj7 s1 = oj7.s1(md9Var.K);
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
            jd9Var3.getImageReceiver().Z(vt5.b(document), "60_60_firstframe", null, null, this.r ? null : ls3.f(document, gyb.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (ae9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) sy6.d0(md9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                nqb f = ls3.f(tL_availableReaction2.activate_animation, gyb.g6, 0.2f, null);
                if (!bf6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    jd9Var = jd9Var2;
                    boolean z = false;
                    nqbVar = f;
                    if (joa.o() <= 0 || b == 4) {
                        jd9Var3.getImageReceiver().Z(vt5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : nqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        jd9Var.getImageReceiver().Z(vt5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, nqbVar, 0L, "tgs", ae9Var, 0);
                        jd9Var3.getImageReceiver().Z(vt5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : nqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    nqbVar = f;
                    jd9Var = jd9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    jd9Var2.getImageReceiver().Z(vt5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, nqbVar, 0L, "tgs", ae9Var, 0);
                    jd9Var3.getImageReceiver().Z(vt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : nqbVar, 0L, "tgs", this.e, 0);
                }
                if (jd9Var.getImageReceiver().y() != null) {
                    jd9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(vt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, nqbVar, 0L, "tgs", ae9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                sy6.d0(md9Var.K);
                sy6.o1(imageReceiver, vt5.b(tL_availableReaction.around_animation), wd9.a());
            }
            zt8 zt8Var = this.f;
            if (zt8Var != null) {
                zt8Var.setImageReceiver(jd9Var3.getImageReceiver());
            }
        }
    }

    public final void f(ae9 ae9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ae9Var);
        this.x = contains;
        if (contains != z2) {
            jd9 jd9Var = this.b;
            jd9 jd9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = jd9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
                jd9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(f73Var).start();
            } else {
                jd9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                jd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                jd9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                jd9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        ae9 ae9Var = this.e;
        if (ae9Var != null) {
            String str = ae9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(ki6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        ld9 ld9Var;
        if (this.P) {
            md9 md9Var = this.Q;
            if (md9Var.R == null) {
                int action = motionEvent.getAction();
                hd9 hd9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = md9Var.N0) != 3 && b != 4 && b != 5 && ((ld9Var = md9Var.h0) == null || ld9Var.n())) {
                        bm.g3(hd9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((md9Var.m0 == null || md9Var.o0 > 0.8f) && md9Var.h0 != null)) {
                    md9Var.s0 = true;
                    if (System.currentTimeMillis() - md9Var.t0 > 300) {
                        md9Var.t0 = System.currentTimeMillis();
                        md9Var.h0.m(this, this.e, md9Var.o0 > 0.8f, false);
                    }
                }
                if (!md9Var.s0 && md9Var.m0 != null) {
                    md9Var.p0 = 0.0f;
                    float f = md9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    md9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new bd9(md9Var, f));
                    md9Var.R.addListener(new g58(md9Var, b2));
                    md9Var.R.setDuration(150L);
                    md9Var.R.setInterpolator(f73.f);
                    md9Var.R.start();
                }
                bm.r(hd9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
