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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ed9 extends FrameLayout {
    public int E;
    public boolean F;
    public r9b G;
    public final bd9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final bd9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ gd9 Q;
    public final dd9 a;
    public final dd9 b;
    public final dd9 c;
    public final ImageReceiver d;
    public ud9 e;
    public tt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed9(gd9 gd9Var, Context context) {
        super(context);
        this.Q = gd9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new bd9(this, b2);
        this.J = 1.0f;
        this.L = new bd9(this, b);
        this.P = true;
        dd9 dd9Var = new dd9(this, context, b2);
        this.a = dd9Var;
        dd9 dd9Var2 = new dd9(this, context, b);
        this.b = dd9Var2;
        dd9Var.getImageReceiver().M(0);
        dd9Var.getImageReceiver().v0 = false;
        dd9 dd9Var3 = new dd9(this, context, (byte) 2);
        this.c = dd9Var3;
        addView(dd9Var, x2f.e(34, 34, 17));
        addView(dd9Var3, x2f.e(34, 34, 17));
        addView(dd9Var2, x2f.e(34, 34, 17));
        if (gd9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        dd9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        dd9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        dd9Var2.a.M(0);
        ImageReceiver imageReceiver = dd9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        dd9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        dd9 dd9Var = this.b;
        qm qmVar = dd9Var.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : dd9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        gd9 gd9Var = this.Q;
        if (gd9Var.y0 != null || this.O || !gd9Var.H0) {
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
            ofFloat.addUpdateListener(new b29(this, (byte) 11));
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
        gd9 gd9Var = this.Q;
        dd9 dd9Var = this.b;
        if (z) {
            bm.r(this.H);
            dd9 dd9Var2 = this.a;
            if (dd9Var2.getImageReceiver().y() != null && !dd9Var2.getImageReceiver().y().u()) {
                dd9Var2.getImageReceiver().y().stop();
                if (gd9Var.k0) {
                    dd9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    dd9Var2.getImageReceiver().y().J(dd9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            dd9Var.setVisibility(4);
            dd9Var2.setVisibility(0);
            this.w = false;
            dd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            dd9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            dd9Var.animate().cancel();
            if (gd9Var.O0) {
                dd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                dd9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                dd9Var.setScaleY(0.0f);
                dd9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ud9 ud9Var) {
        gd9 gd9Var = this.Q;
        rxb rxbVar = gd9Var.l0;
        byte b = gd9Var.N0;
        f(ud9Var, false);
        ud9 ud9Var2 = this.e;
        if (ud9Var2 != null && ud9Var2.equals(ud9Var)) {
            this.E = i;
            e(ud9Var);
            return;
        }
        boolean p = wkc.h(gd9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && ud9Var.d && !p);
        this.I = z;
        dd9 dd9Var = this.b;
        if (z && this.f == null) {
            tt8 tt8Var = new tt8(1, null, getContext());
            this.f = tt8Var;
            tt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(dd9Var.getImageReceiver());
            addView(this.f, x2f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        tt8 tt8Var2 = this.f;
        if (tt8Var2 != null) {
            tt8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = ud9Var;
        this.r = ud9Var.a || (ud9Var.f != null && ((gd9Var.n() || gd9Var.H0) && we6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ud9 ud9Var3 = this.e;
        boolean z2 = ud9Var3.a;
        dd9 dd9Var2 = this.c;
        dd9 dd9Var3 = this.a;
        if (z2 || ud9Var3.f != null) {
            e(ud9Var);
            dd9Var2.setAnimatedEmojiDrawable(null);
            if (dd9Var3.getImageReceiver().y() != null) {
                dd9Var3.getImageReceiver().y().J(0, false, false);
            }
            tt8 tt8Var3 = this.f;
            if (tt8Var3 != null) {
                tt8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            dd9Var2.getImageReceiver().f();
            dd9Var.getImageReceiver().f();
            qm qmVar = new qm(4, gd9Var.K, this.e.g);
            qm qmVar2 = new qm(3, gd9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = vxb.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                xyb.x(this, qmVar, i2, rxbVar, mode2);
                xyb.x(this, qmVar2, i2, rxbVar, mode2);
            }
            dd9Var2.setAnimatedEmojiDrawable(qmVar);
            dd9Var.setAnimatedEmojiDrawable(qmVar2);
            tt8 tt8Var4 = this.f;
            if (tt8Var4 != null) {
                tt8Var4.setAnimatedEmojiDrawable(qmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            dd9Var3.setVisibility(0);
            dd9Var.setVisibility(8);
        } else {
            dd9Var3.setVisibility(8);
            dd9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = dd9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = dd9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = dd9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = dd9Var3.getLayoutParams();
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
            ud9 ud9Var = this.e;
            gd9 gd9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (ud9Var == null || !ud9Var.a) ? gd9Var.I0 : gd9Var.J0);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (this.E == 0) {
                hmVar.r0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                hmVar.q0(this.x ? bm.M(6.0f) : 0);
            }
        }
        ud9 ud9Var2 = this.e;
        if (ud9Var2 != null && ud9Var2.a && this.G != null && we6.e(8200) && we6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            ab9 y = this.a.getImageReceiver().y();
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
    public final void e(ud9 ud9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        dd9 dd9Var;
        aqb aqbVar;
        ?? r14;
        TLRPC.Document document;
        gd9 gd9Var = this.Q;
        byte b = gd9Var.N0;
        dd9 dd9Var2 = this.a;
        dd9 dd9Var3 = this.b;
        if (ud9Var != null && ud9Var.a) {
            dd9Var2.getImageReceiver().g0(new ab9(R.raw.star_reaction, bm.M(30.0f), bm.M(30.0f)));
            dd9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new r9b(1, doa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && ud9Var != null && ud9Var.f != null) {
            dd9Var2.getImageReceiver().g0(oy3.g(ud9Var.f));
            dd9Var3.getImageReceiver().g0(oy3.g(ud9Var.f));
            return;
        }
        ud9 ud9Var2 = this.e;
        if (ud9Var2.b) {
            ij7 s1 = ij7.s1(gd9Var.K);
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
            dd9Var3.getImageReceiver().Z(qt5.b(document), "60_60_firstframe", null, null, this.r ? null : is3.f(document, vxb.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (ud9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) my6.d0(gd9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                aqb f = is3.f(tL_availableReaction2.activate_animation, vxb.g6, 0.2f, null);
                if (!we6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    dd9Var = dd9Var2;
                    boolean z = false;
                    aqbVar = f;
                    if (doa.o() <= 0 || b == 4) {
                        dd9Var3.getImageReceiver().Z(qt5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : aqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        dd9Var.getImageReceiver().Z(qt5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, aqbVar, 0L, "tgs", ud9Var, 0);
                        dd9Var3.getImageReceiver().Z(qt5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : aqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    aqbVar = f;
                    dd9Var = dd9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    dd9Var2.getImageReceiver().Z(qt5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, aqbVar, 0L, "tgs", ud9Var, 0);
                    dd9Var3.getImageReceiver().Z(qt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : aqbVar, 0L, "tgs", this.e, 0);
                }
                if (dd9Var.getImageReceiver().y() != null) {
                    dd9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(qt5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, aqbVar, 0L, "tgs", ud9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                my6.d0(gd9Var.K);
                my6.o1(imageReceiver, qt5.b(tL_availableReaction.around_animation), qd9.a());
            }
            tt8 tt8Var = this.f;
            if (tt8Var != null) {
                tt8Var.setImageReceiver(dd9Var3.getImageReceiver());
            }
        }
    }

    public final void f(ud9 ud9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ud9Var);
        this.x = contains;
        if (contains != z2) {
            dd9 dd9Var = this.b;
            dd9 dd9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = dd9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                f73 f73Var = f73.h;
                duration.setInterpolator(f73Var).start();
                dd9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(f73Var).start();
            } else {
                dd9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                dd9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                dd9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                dd9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        ud9 ud9Var = this.e;
        if (ud9Var != null) {
            String str = ud9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(fi6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        fd9 fd9Var;
        if (this.P) {
            gd9 gd9Var = this.Q;
            if (gd9Var.R == null) {
                int action = motionEvent.getAction();
                bd9 bd9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = gd9Var.N0) != 3 && b != 4 && b != 5 && ((fd9Var = gd9Var.h0) == null || fd9Var.n())) {
                        bm.g3(bd9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((gd9Var.m0 == null || gd9Var.o0 > 0.8f) && gd9Var.h0 != null)) {
                    gd9Var.s0 = true;
                    if (System.currentTimeMillis() - gd9Var.t0 > 300) {
                        gd9Var.t0 = System.currentTimeMillis();
                        gd9Var.h0.m(this, this.e, gd9Var.o0 > 0.8f, false);
                    }
                }
                if (!gd9Var.s0 && gd9Var.m0 != null) {
                    gd9Var.p0 = 0.0f;
                    float f = gd9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gd9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new vc9(gd9Var, f));
                    gd9Var.R.addListener(new a58(gd9Var, b2));
                    gd9Var.R.setDuration(150L);
                    gd9Var.R.setInterpolator(f73.f);
                    gd9Var.R.start();
                }
                bm.r(bd9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
