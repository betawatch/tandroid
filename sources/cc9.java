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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cc9 extends FrameLayout {
    public int E;
    public boolean F;
    public e8b G;
    public final zb9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final zb9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ ec9 Q;
    public final bc9 a;
    public final bc9 b;
    public final bc9 c;
    public final ImageReceiver d;
    public sc9 e;
    public ts8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc9(ec9 ec9Var, Context context) {
        super(context);
        this.Q = ec9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new zb9(this, b2);
        this.J = 1.0f;
        this.L = new zb9(this, b);
        this.P = true;
        bc9 bc9Var = new bc9(this, context, b2);
        this.a = bc9Var;
        bc9 bc9Var2 = new bc9(this, context, b);
        this.b = bc9Var2;
        bc9Var.getImageReceiver().M(0);
        bc9Var.getImageReceiver().v0 = false;
        bc9 bc9Var3 = new bc9(this, context, (byte) 2);
        this.c = bc9Var3;
        addView(bc9Var, b1f.e(34, 34, 17));
        addView(bc9Var3, b1f.e(34, 34, 17));
        addView(bc9Var2, b1f.e(34, 34, 17));
        if (ec9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        bc9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        bc9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        bc9Var2.a.M(0);
        ImageReceiver imageReceiver = bc9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        bc9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        bc9 bc9Var = this.b;
        pm pmVar = bc9Var.e;
        ImageReceiver imageReceiver = pmVar != null ? pmVar.k : bc9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        ec9 ec9Var = this.Q;
        if (ec9Var.y0 != null || this.O || !ec9Var.H0) {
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
        am.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new e39(this, (byte) 10));
            this.K.setDuration(150L);
            this.K.setInterpolator(r63.h);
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
        am.g3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        ec9 ec9Var = this.Q;
        bc9 bc9Var = this.b;
        if (z) {
            am.r(this.H);
            bc9 bc9Var2 = this.a;
            if (bc9Var2.getImageReceiver().y() != null && !bc9Var2.getImageReceiver().y().u()) {
                bc9Var2.getImageReceiver().y().stop();
                if (ec9Var.k0) {
                    bc9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    bc9Var2.getImageReceiver().y().J(bc9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            bc9Var.setVisibility(4);
            bc9Var2.setVisibility(0);
            this.w = false;
            bc9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            bc9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            bc9Var.animate().cancel();
            if (ec9Var.O0) {
                bc9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                bc9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                bc9Var.setScaleY(0.0f);
                bc9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, sc9 sc9Var) {
        ec9 ec9Var = this.Q;
        ewb ewbVar = ec9Var.l0;
        byte b = ec9Var.N0;
        f(sc9Var, false);
        sc9 sc9Var2 = this.e;
        if (sc9Var2 != null && sc9Var2.equals(sc9Var)) {
            this.E = i;
            e(sc9Var);
            return;
        }
        boolean p = djc.h(ec9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && sc9Var.d && !p);
        this.I = z;
        bc9 bc9Var = this.b;
        if (z && this.f == null) {
            ts8 ts8Var = new ts8(1, null, getContext());
            this.f = ts8Var;
            ts8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(bc9Var.getImageReceiver());
            addView(this.f, b1f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        ts8 ts8Var2 = this.f;
        if (ts8Var2 != null) {
            ts8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = sc9Var;
        this.r = sc9Var.a || (sc9Var.f != null && ((ec9Var.n() || ec9Var.H0) && ae6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        sc9 sc9Var3 = this.e;
        boolean z2 = sc9Var3.a;
        bc9 bc9Var2 = this.c;
        bc9 bc9Var3 = this.a;
        if (z2 || sc9Var3.f != null) {
            e(sc9Var);
            bc9Var2.setAnimatedEmojiDrawable(null);
            if (bc9Var3.getImageReceiver().y() != null) {
                bc9Var3.getImageReceiver().y().J(0, false, false);
            }
            ts8 ts8Var3 = this.f;
            if (ts8Var3 != null) {
                ts8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            bc9Var2.getImageReceiver().f();
            bc9Var.getImageReceiver().f();
            pm pmVar = new pm(4, ec9Var.K, this.e.g);
            pm pmVar2 = new pm(3, ec9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                pmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                pmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = jwb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                hxb.x(this, pmVar, i2, ewbVar, mode2);
                hxb.x(this, pmVar2, i2, ewbVar, mode2);
            }
            bc9Var2.setAnimatedEmojiDrawable(pmVar);
            bc9Var.setAnimatedEmojiDrawable(pmVar2);
            ts8 ts8Var4 = this.f;
            if (ts8Var4 != null) {
                ts8Var4.setAnimatedEmojiDrawable(pmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            bc9Var3.setVisibility(0);
            bc9Var.setVisibility(8);
        } else {
            bc9Var3.setVisibility(8);
            bc9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = bc9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = bc9Var.getLayoutParams();
        int M = am.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = bc9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = bc9Var3.getLayoutParams();
        int M2 = am.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        gm gmVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - am.M(1.0f);
            sc9 sc9Var = this.e;
            ec9 ec9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (sc9Var == null || !sc9Var.a) ? ec9Var.I0 : ec9Var.J0);
        }
        pm pmVar = this.b.e;
        if (pmVar != null && (gmVar = pmVar.k) != null) {
            if (this.E == 0) {
                gmVar.r0(am.M(6.0f), 0, 0, am.M(6.0f));
            } else {
                gmVar.q0(this.x ? am.M(6.0f) : 0);
            }
        }
        sc9 sc9Var2 = this.e;
        if (sc9Var2 != null && sc9Var2.a && this.G != null && ae6.e(8200) && ae6.e(131072)) {
            RectF rectF = am.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            z99 y = this.a.getImageReceiver().y();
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
    public final void e(sc9 sc9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        bc9 bc9Var;
        pob pobVar;
        ?? r14;
        TLRPC.Document document;
        ec9 ec9Var = this.Q;
        byte b = ec9Var.N0;
        bc9 bc9Var2 = this.a;
        bc9 bc9Var3 = this.b;
        if (sc9Var != null && sc9Var.a) {
            bc9Var2.getImageReceiver().g0(new z99(R.raw.star_reaction, am.M(30.0f), am.M(30.0f)));
            bc9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new e8b(1, uma.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && sc9Var != null && sc9Var.f != null) {
            bc9Var2.getImageReceiver().g0(ay3.g(sc9Var.f));
            bc9Var3.getImageReceiver().g0(ay3.g(sc9Var.f));
            return;
        }
        sc9 sc9Var2 = this.e;
        if (sc9Var2.b) {
            li7 s1 = li7.s1(ec9Var.K);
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
            bc9Var3.getImageReceiver().Z(vs5.b(document), "60_60_firstframe", null, null, this.r ? null : ur3.f(document, jwb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (sc9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) rx6.d0(ec9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                pob f = ur3.f(tL_availableReaction2.activate_animation, jwb.m6, 0.2f, null);
                if (!ae6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    bc9Var = bc9Var2;
                    boolean z = false;
                    pobVar = f;
                    if (uma.o() <= 0 || b == 4) {
                        bc9Var3.getImageReceiver().Z(vs5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : pobVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        bc9Var.getImageReceiver().Z(vs5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, pobVar, 0L, "tgs", sc9Var, 0);
                        bc9Var3.getImageReceiver().Z(vs5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : pobVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    pobVar = f;
                    bc9Var = bc9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    bc9Var2.getImageReceiver().Z(vs5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, pobVar, 0L, "tgs", sc9Var, 0);
                    bc9Var3.getImageReceiver().Z(vs5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : pobVar, 0L, "tgs", this.e, 0);
                }
                if (bc9Var.getImageReceiver().y() != null) {
                    bc9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(vs5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, pobVar, 0L, "tgs", sc9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                rx6.d0(ec9Var.K);
                rx6.o1(imageReceiver, vs5.b(tL_availableReaction.around_animation), oc9.a());
            }
            ts8 ts8Var = this.f;
            if (ts8Var != null) {
                ts8Var.setImageReceiver(bc9Var3.getImageReceiver());
            }
        }
    }

    public final void f(sc9 sc9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(sc9Var);
        this.x = contains;
        if (contains != z2) {
            bc9 bc9Var = this.b;
            bc9 bc9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = bc9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                r63 r63Var = r63.h;
                duration.setInterpolator(r63Var).start();
                bc9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(r63Var).start();
            } else {
                bc9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                bc9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                bc9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                bc9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        sc9 sc9Var = this.e;
        if (sc9Var != null) {
            String str = sc9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(jh6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        dc9 dc9Var;
        if (this.P) {
            ec9 ec9Var = this.Q;
            if (ec9Var.R == null) {
                int action = motionEvent.getAction();
                zb9 zb9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = ec9Var.N0) != 3 && b != 4 && b != 5 && ((dc9Var = ec9Var.h0) == null || dc9Var.n())) {
                        am.g3(zb9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((ec9Var.m0 == null || ec9Var.o0 > 0.8f) && ec9Var.h0 != null)) {
                    ec9Var.s0 = true;
                    if (System.currentTimeMillis() - ec9Var.t0 > 300) {
                        ec9Var.t0 = System.currentTimeMillis();
                        ec9Var.h0.l(this, this.e, ec9Var.o0 > 0.8f, false);
                    }
                }
                if (!ec9Var.s0 && ec9Var.m0 != null) {
                    ec9Var.p0 = 0.0f;
                    float f = ec9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ec9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new tb9(ec9Var, f));
                    ec9Var.R.addListener(new x38(ec9Var, b2));
                    ec9Var.R.setDuration(150L);
                    ec9Var.R.setInterpolator(r63.f);
                    ec9Var.R.start();
                }
                am.r(zb9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
