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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lc9 extends FrameLayout {
    public int E;
    public boolean F;
    public j8b G;
    public final ic9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final ic9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ nc9 Q;
    public final kc9 a;
    public final kc9 b;
    public final kc9 c;
    public final ImageReceiver d;
    public bd9 e;
    public dt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc9(nc9 nc9Var, Context context) {
        super(context);
        this.Q = nc9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new ic9(this, b2);
        this.J = 1.0f;
        this.L = new ic9(this, b);
        this.P = true;
        kc9 kc9Var = new kc9(this, context, b2);
        this.a = kc9Var;
        kc9 kc9Var2 = new kc9(this, context, b);
        this.b = kc9Var2;
        kc9Var.getImageReceiver().M(0);
        kc9Var.getImageReceiver().v0 = false;
        kc9 kc9Var3 = new kc9(this, context, (byte) 2);
        this.c = kc9Var3;
        addView(kc9Var, k1f.e(34, 34, 17));
        addView(kc9Var3, k1f.e(34, 34, 17));
        addView(kc9Var2, k1f.e(34, 34, 17));
        if (nc9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        kc9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        kc9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        kc9Var2.a.M(0);
        ImageReceiver imageReceiver = kc9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        kc9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        kc9 kc9Var = this.b;
        qm qmVar = kc9Var.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : kc9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        nc9 nc9Var = this.Q;
        if (nc9Var.y0 != null || this.O || !nc9Var.H0) {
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
            ofFloat.addUpdateListener(new f09(this, (byte) 12));
            this.K.setDuration(150L);
            this.K.setInterpolator(t63.h);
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
        nc9 nc9Var = this.Q;
        kc9 kc9Var = this.b;
        if (z) {
            bm.r(this.H);
            kc9 kc9Var2 = this.a;
            if (kc9Var2.getImageReceiver().y() != null && !kc9Var2.getImageReceiver().y().u()) {
                kc9Var2.getImageReceiver().y().stop();
                if (nc9Var.k0) {
                    kc9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    kc9Var2.getImageReceiver().y().J(kc9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            kc9Var.setVisibility(4);
            kc9Var2.setVisibility(0);
            this.w = false;
            kc9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            kc9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            kc9Var.animate().cancel();
            if (nc9Var.O0) {
                kc9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                kc9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                kc9Var.setScaleY(0.0f);
                kc9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, bd9 bd9Var) {
        nc9 nc9Var = this.Q;
        iwb iwbVar = nc9Var.l0;
        byte b = nc9Var.N0;
        f(bd9Var, false);
        bd9 bd9Var2 = this.e;
        if (bd9Var2 != null && bd9Var2.equals(bd9Var)) {
            this.E = i;
            e(bd9Var);
            return;
        }
        boolean p = njc.h(nc9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && bd9Var.d && !p);
        this.I = z;
        kc9 kc9Var = this.b;
        if (z && this.f == null) {
            dt8 dt8Var = new dt8(1, null, getContext());
            this.f = dt8Var;
            dt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(kc9Var.getImageReceiver());
            addView(this.f, k1f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        dt8 dt8Var2 = this.f;
        if (dt8Var2 != null) {
            dt8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = bd9Var;
        this.r = bd9Var.a || (bd9Var.f != null && ((nc9Var.n() || nc9Var.H0) && be6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        bd9 bd9Var3 = this.e;
        boolean z2 = bd9Var3.a;
        kc9 kc9Var2 = this.c;
        kc9 kc9Var3 = this.a;
        if (z2 || bd9Var3.f != null) {
            e(bd9Var);
            kc9Var2.setAnimatedEmojiDrawable(null);
            if (kc9Var3.getImageReceiver().y() != null) {
                kc9Var3.getImageReceiver().y().J(0, false, false);
            }
            dt8 dt8Var3 = this.f;
            if (dt8Var3 != null) {
                dt8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            kc9Var2.getImageReceiver().f();
            kc9Var.getImageReceiver().f();
            qm qmVar = new qm(4, nc9Var.K, this.e.g);
            qm qmVar2 = new qm(3, nc9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = nwb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                lxb.x(this, qmVar, i2, iwbVar, mode2);
                lxb.x(this, qmVar2, i2, iwbVar, mode2);
            }
            kc9Var2.setAnimatedEmojiDrawable(qmVar);
            kc9Var.setAnimatedEmojiDrawable(qmVar2);
            dt8 dt8Var4 = this.f;
            if (dt8Var4 != null) {
                dt8Var4.setAnimatedEmojiDrawable(qmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            kc9Var3.setVisibility(0);
            kc9Var.setVisibility(8);
        } else {
            kc9Var3.setVisibility(8);
            kc9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = kc9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = kc9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = kc9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = kc9Var3.getLayoutParams();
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
            bd9 bd9Var = this.e;
            nc9 nc9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (bd9Var == null || !bd9Var.a) ? nc9Var.I0 : nc9Var.J0);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (this.E == 0) {
                hmVar.r0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                hmVar.q0(this.x ? bm.M(6.0f) : 0);
            }
        }
        bd9 bd9Var2 = this.e;
        if (bd9Var2 != null && bd9Var2.a && this.G != null && be6.e(8200) && be6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            ia9 y = this.a.getImageReceiver().y();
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
    public final void e(bd9 bd9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        kc9 kc9Var;
        tob tobVar;
        ?? r14;
        TLRPC.Document document;
        nc9 nc9Var = this.Q;
        byte b = nc9Var.N0;
        kc9 kc9Var2 = this.a;
        kc9 kc9Var3 = this.b;
        if (bd9Var != null && bd9Var.a) {
            kc9Var2.getImageReceiver().g0(new ia9(R.raw.star_reaction, bm.M(30.0f), bm.M(30.0f)));
            kc9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new j8b(1, bna.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && bd9Var != null && bd9Var.f != null) {
            kc9Var2.getImageReceiver().g0(dy3.g(bd9Var.f));
            kc9Var3.getImageReceiver().g0(dy3.g(bd9Var.f));
            return;
        }
        bd9 bd9Var2 = this.e;
        if (bd9Var2.b) {
            xi7 s1 = xi7.s1(nc9Var.K);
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
            kc9Var3.getImageReceiver().Z(ws5.b(document), "60_60_firstframe", null, null, this.r ? null : vr3.f(document, nwb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (bd9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) dy6.d0(nc9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                tob f = vr3.f(tL_availableReaction2.activate_animation, nwb.m6, 0.2f, null);
                if (!be6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    kc9Var = kc9Var2;
                    boolean z = false;
                    tobVar = f;
                    if (bna.o() <= 0 || b == 4) {
                        kc9Var3.getImageReceiver().Z(ws5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : tobVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        kc9Var.getImageReceiver().Z(ws5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, tobVar, 0L, "tgs", bd9Var, 0);
                        kc9Var3.getImageReceiver().Z(ws5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : tobVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    tobVar = f;
                    kc9Var = kc9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    kc9Var2.getImageReceiver().Z(ws5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, tobVar, 0L, "tgs", bd9Var, 0);
                    kc9Var3.getImageReceiver().Z(ws5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : tobVar, 0L, "tgs", this.e, 0);
                }
                if (kc9Var.getImageReceiver().y() != null) {
                    kc9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(ws5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, tobVar, 0L, "tgs", bd9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                dy6.d0(nc9Var.K);
                dy6.o1(imageReceiver, ws5.b(tL_availableReaction.around_animation), xc9.a());
            }
            dt8 dt8Var = this.f;
            if (dt8Var != null) {
                dt8Var.setImageReceiver(kc9Var3.getImageReceiver());
            }
        }
    }

    public final void f(bd9 bd9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(bd9Var);
        this.x = contains;
        if (contains != z2) {
            kc9 kc9Var = this.b;
            kc9 kc9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = kc9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                t63 t63Var = t63.h;
                duration.setInterpolator(t63Var).start();
                kc9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(t63Var).start();
            } else {
                kc9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                kc9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                kc9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                kc9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        bd9 bd9Var = this.e;
        if (bd9Var != null) {
            String str = bd9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(kh6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        mc9 mc9Var;
        if (this.P) {
            nc9 nc9Var = this.Q;
            if (nc9Var.R == null) {
                int action = motionEvent.getAction();
                ic9 ic9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = nc9Var.N0) != 3 && b != 4 && b != 5 && ((mc9Var = nc9Var.h0) == null || mc9Var.n())) {
                        bm.g3(ic9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((nc9Var.m0 == null || nc9Var.o0 > 0.8f) && nc9Var.h0 != null)) {
                    nc9Var.s0 = true;
                    if (System.currentTimeMillis() - nc9Var.t0 > 300) {
                        nc9Var.t0 = System.currentTimeMillis();
                        nc9Var.h0.m(this, this.e, nc9Var.o0 > 0.8f, false);
                    }
                }
                if (!nc9Var.s0 && nc9Var.m0 != null) {
                    nc9Var.p0 = 0.0f;
                    float f = nc9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nc9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new cc9(nc9Var, f));
                    nc9Var.R.addListener(new j48(nc9Var, b2));
                    nc9Var.R.setDuration(150L);
                    nc9Var.R.setInterpolator(t63.f);
                    nc9Var.R.start();
                }
                bm.r(ic9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
