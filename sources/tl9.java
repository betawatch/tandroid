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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tl9 extends FrameLayout {
    public int H;
    public boolean I;
    public hjb J;
    public final ql9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final ql9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ vl9 T;
    public final sl9 a;
    public final sl9 b;
    public final sl9 c;
    public final ImageReceiver d;
    public jm9 e;
    public b29 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tl9(vl9 vl9Var, Context context) {
        super(context);
        this.T = vl9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new ql9(this, b2);
        this.M = 1.0f;
        this.O = new ql9(this, b);
        this.S = true;
        sl9 sl9Var = new sl9(this, context, b2);
        this.a = sl9Var;
        sl9 sl9Var2 = new sl9(this, context, b);
        this.b = sl9Var2;
        sl9Var.getImageReceiver().L(0);
        sl9Var.getImageReceiver().y0 = false;
        sl9 sl9Var3 = new sl9(this, context, (byte) 2);
        this.c = sl9Var3;
        addView(sl9Var, tzg.e(34, 34, 17));
        addView(sl9Var3, tzg.e(34, 34, 17));
        addView(sl9Var2, tzg.e(34, 34, 17));
        if (vl9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        sl9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        sl9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        sl9Var2.a.L(0);
        ImageReceiver imageReceiver = sl9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        sl9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        sl9 sl9Var = this.b;
        pn pnVar = sl9Var.e;
        ImageReceiver imageReceiver = pnVar != null ? pnVar.k : sl9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        vl9 vl9Var = this.T;
        if (vl9Var.B0 != null || this.R || !vl9Var.K0) {
            imageReceiver.x().start();
        } else if (imageReceiver.x().e0 <= 2) {
            imageReceiver.x().stop();
        }
    }

    public final void b(int i) {
        if (!this.T.n0) {
            c();
            this.n = true;
            if (this.r) {
                return;
            }
            this.b.setVisibility(0);
            this.b.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            return;
        }
        an.r(this.K);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new d79(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(d93.h);
            this.N.setStartDelay((long) (i * this.T.c));
            this.N.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().x() == null || this.a.getImageReceiver().x().u() || this.n) {
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().m0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.I = false;
            this.a.getImageReceiver().x().stop();
            this.a.getImageReceiver().x().J(0, false, false);
            this.K.run();
            return;
        }
        this.I = true;
        this.a.getImageReceiver().x().stop();
        this.a.getImageReceiver().x().J(0, false, false);
        an.i3(this.K, i);
    }

    public final void c() {
        boolean z = this.r;
        vl9 vl9Var = this.T;
        sl9 sl9Var = this.b;
        if (z) {
            an.r(this.K);
            sl9 sl9Var2 = this.a;
            if (sl9Var2.getImageReceiver().x() != null && !sl9Var2.getImageReceiver().x().u()) {
                sl9Var2.getImageReceiver().x().stop();
                if (vl9Var.n0) {
                    sl9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    sl9Var2.getImageReceiver().x().J(sl9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            sl9Var.setVisibility(4);
            sl9Var2.setVisibility(0);
            this.w = false;
            sl9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            sl9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            sl9Var.animate().cancel();
            if (vl9Var.R0) {
                sl9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                sl9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                sl9Var.setScaleY(0.0f);
                sl9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, jm9 jm9Var) {
        vl9 vl9Var = this.T;
        krd krdVar = vl9Var.o0;
        byte b = vl9Var.Q0;
        f(jm9Var, false);
        jm9 jm9Var2 = this.e;
        if (jm9Var2 != null && jm9Var2.equals(jm9Var)) {
            this.H = i;
            e(jm9Var);
            return;
        }
        boolean p = mfe.h(vl9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && jm9Var.d && !p);
        this.L = z;
        sl9 sl9Var = this.b;
        if (z && this.f == null) {
            b29 b29Var = new b29(1, null, getContext());
            this.f = b29Var;
            b29Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(sl9Var.getImageReceiver());
            addView(this.f, tzg.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        b29 b29Var2 = this.f;
        if (b29Var2 != null) {
            b29Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = jm9Var;
        this.r = jm9Var.a || (jm9Var.f != null && ((vl9Var.n() || vl9Var.K0) && il6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        jm9 jm9Var3 = this.e;
        boolean z2 = jm9Var3.a;
        sl9 sl9Var2 = this.c;
        sl9 sl9Var3 = this.a;
        if (z2 || jm9Var3.f != null) {
            e(jm9Var);
            sl9Var2.setAnimatedEmojiDrawable(null);
            if (sl9Var3.getImageReceiver().x() != null) {
                sl9Var3.getImageReceiver().x().J(0, false, false);
            }
            b29 b29Var3 = this.f;
            if (b29Var3 != null) {
                b29Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            sl9Var2.getImageReceiver().f();
            sl9Var.getImageReceiver().f();
            pn pnVar = new pn(4, vl9Var.N, this.e.g);
            pn pnVar2 = new pn(3, vl9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                pnVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                pnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = ord.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qsd.x(this, pnVar, i2, krdVar, mode2);
                qsd.x(this, pnVar2, i2, krdVar, mode2);
            }
            sl9Var2.setAnimatedEmojiDrawable(pnVar);
            sl9Var.setAnimatedEmojiDrawable(pnVar2);
            b29 b29Var4 = this.f;
            if (b29Var4 != null) {
                b29Var4.setAnimatedEmojiDrawable(pnVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            sl9Var3.setVisibility(0);
            sl9Var.setVisibility(8);
        } else {
            sl9Var3.setVisibility(8);
            sl9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = sl9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = sl9Var.getLayoutParams();
        int M = an.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = sl9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = sl9Var3.getLayoutParams();
        int M2 = an.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        gn gnVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - an.M(1.0f);
            jm9 jm9Var = this.e;
            vl9 vl9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (jm9Var == null || !jm9Var.a) ? vl9Var.L0 : vl9Var.M0);
        }
        pn pnVar = this.b.e;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            if (this.H == 0) {
                gnVar.q0(an.M(6.0f), 0, 0, an.M(6.0f));
            } else {
                gnVar.p0(this.x ? an.M(6.0f) : 0);
            }
        }
        jm9 jm9Var2 = this.e;
        if (jm9Var2 != null && jm9Var2.a && this.J != null && il6.e(8200) && il6.e(131072)) {
            RectF rectF = an.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            qj9 x = this.a.getImageReceiver().x();
            this.J.j = (int) (r2.b.size() * ((x == null || (i = x.e0) <= 30) ? 0.0f : Utilities.l((i - 30) / 30.0f)));
            this.J.g(rectF);
            this.J.d();
            this.J.a(canvas, -673522);
            invalidate();
        }
        super.dispatchDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    public final void e(jm9 jm9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        sl9 sl9Var;
        j0c j0cVar;
        ?? r14;
        TLRPC.Document document;
        vl9 vl9Var = this.T;
        byte b = vl9Var.Q0;
        sl9 sl9Var2 = this.a;
        sl9 sl9Var3 = this.b;
        if (jm9Var != null && jm9Var.a) {
            sl9Var2.getImageReceiver().f0(new qj9(R.raw.star_reaction, an.M(30.0f), an.M(30.0f)));
            sl9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new hjb(1, pxa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && jm9Var != null && jm9Var.f != null) {
            sl9Var2.getImageReceiver().f0(p24.g(jm9Var.f));
            sl9Var3.getImageReceiver().f0(p24.g(jm9Var.f));
            return;
        }
        jm9 jm9Var2 = this.e;
        if (jm9Var2.b) {
            kq7 w1 = kq7.w1(vl9Var.N);
            long j = this.e.g;
            if (w1.f5 != null) {
                for (int i = 0; i < w1.f5.documents.size(); i++) {
                    if (w1.f5.documents.get(i).id == j) {
                        document = w1.f5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            sl9Var3.getImageReceiver().Y(oz5.b(document), "60_60_firstframe", null, null, this.r ? null : bw3.f(document, ord.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (jm9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) q57.e0(vl9Var.N).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                j0c f = bw3.f(tL_availableReaction2.activate_animation, ord.g6, 0.2f, null);
                if (!il6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    sl9Var = sl9Var2;
                    boolean z = false;
                    j0cVar = f;
                    if (pxa.o() <= 0 || b == 4) {
                        sl9Var3.getImageReceiver().Y(oz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : j0cVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        sl9Var.getImageReceiver().Y(oz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, j0cVar, 0L, "tgs", jm9Var, 0);
                        sl9Var3.getImageReceiver().Y(oz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : j0cVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    j0cVar = f;
                    sl9Var = sl9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    sl9Var2.getImageReceiver().Y(oz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, j0cVar, 0L, "tgs", jm9Var, 0);
                    sl9Var3.getImageReceiver().Y(oz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : j0cVar, 0L, "tgs", this.e, 0);
                }
                if (sl9Var.getImageReceiver().x() != null) {
                    sl9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().Y(oz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, j0cVar, 0L, "tgs", jm9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                q57.e0(vl9Var.N);
                q57.p1(imageReceiver, oz5.b(tL_availableReaction.around_animation), fm9.a());
            }
            b29 b29Var = this.f;
            if (b29Var != null) {
                b29Var.setImageReceiver(sl9Var3.getImageReceiver());
            }
        }
    }

    public final void f(jm9 jm9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(jm9Var);
        this.x = contains;
        if (contains != z2) {
            sl9 sl9Var = this.b;
            sl9 sl9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = sl9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                d93 d93Var = d93.h;
                duration.setInterpolator(d93Var).start();
                sl9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(d93Var).start();
            } else {
                sl9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                sl9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                sl9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                sl9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            }
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        this.d.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.J();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        jm9 jm9Var = this.e;
        if (jm9Var != null) {
            String str = jm9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(qo6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        ul9 ul9Var;
        if (this.S) {
            vl9 vl9Var = this.T;
            if (vl9Var.U == null) {
                int action = motionEvent.getAction();
                ql9 ql9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = vl9Var.Q0) != 3 && b != 4 && b != 5 && ((ul9Var = vl9Var.k0) == null || ul9Var.v())) {
                        an.i3(ql9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((vl9Var.p0 == null || vl9Var.r0 > 0.8f) && vl9Var.k0 != null)) {
                    vl9Var.v0 = true;
                    if (System.currentTimeMillis() - vl9Var.w0 > 300) {
                        vl9Var.w0 = System.currentTimeMillis();
                        vl9Var.k0.o(this, this.e, vl9Var.r0 > 0.8f, false);
                    }
                }
                if (!vl9Var.v0 && vl9Var.p0 != null) {
                    vl9Var.s0 = 0.0f;
                    float f = vl9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    vl9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new kl9(vl9Var, f));
                    vl9Var.U.addListener(new fd8(vl9Var, b2));
                    vl9Var.U.setDuration(150L);
                    vl9Var.U.setInterpolator(d93.f);
                    vl9Var.U.start();
                }
                an.r(ql9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
