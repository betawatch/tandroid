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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class o99 extends FrameLayout {
    public int E;
    public boolean F;
    public p5b G;
    public final l99 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final l99 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ q99 Q;
    public final n99 a;
    public final n99 b;
    public final n99 c;
    public final ImageReceiver d;
    public ea9 e;
    public hq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o99(q99 q99Var, Context context) {
        super(context);
        this.Q = q99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new l99(this, b2);
        this.J = 1.0f;
        this.L = new l99(this, b);
        this.P = true;
        n99 n99Var = new n99(this, context, b2);
        this.a = n99Var;
        n99 n99Var2 = new n99(this, context, b);
        this.b = n99Var2;
        n99Var.getImageReceiver().M(0);
        n99Var.getImageReceiver().v0 = false;
        n99 n99Var3 = new n99(this, context, (byte) 2);
        this.c = n99Var3;
        addView(n99Var, sye.e(34, 34, 17));
        addView(n99Var3, sye.e(34, 34, 17));
        addView(n99Var2, sye.e(34, 34, 17));
        if (q99Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        n99Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        n99Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        n99Var2.a.M(0);
        ImageReceiver imageReceiver = n99Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        n99Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        n99 n99Var = this.b;
        dm dmVar = n99Var.e;
        ImageReceiver imageReceiver = dmVar != null ? dmVar.k : n99Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        q99 q99Var = this.Q;
        if (q99Var.y0 != null || this.O || !q99Var.H0) {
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
            ofFloat.addUpdateListener(new o89(this, (byte) 4));
            this.K.setDuration(150L);
            this.K.setInterpolator(j63.h);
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
        ol.e3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        q99 q99Var = this.Q;
        n99 n99Var = this.b;
        if (z) {
            ol.r(this.H);
            n99 n99Var2 = this.a;
            if (n99Var2.getImageReceiver().y() != null && !n99Var2.getImageReceiver().y().u()) {
                n99Var2.getImageReceiver().y().stop();
                if (q99Var.k0) {
                    n99Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    n99Var2.getImageReceiver().y().J(n99Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            n99Var.setVisibility(4);
            n99Var2.setVisibility(0);
            this.w = false;
            n99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            n99Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            n99Var.animate().cancel();
            if (q99Var.O0) {
                n99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                n99Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                n99Var.setScaleY(0.0f);
                n99Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, ea9 ea9Var) {
        q99 q99Var = this.Q;
        rtb rtbVar = q99Var.l0;
        byte b = q99Var.N0;
        f(ea9Var, false);
        ea9 ea9Var2 = this.e;
        if (ea9Var2 != null && ea9Var2.equals(ea9Var)) {
            this.E = i;
            e(ea9Var);
            return;
        }
        boolean p = xgc.h(q99Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && ea9Var.d && !p);
        this.I = z;
        n99 n99Var = this.b;
        if (z && this.f == null) {
            hq8 hq8Var = new hq8(1, null, getContext());
            this.f = hq8Var;
            hq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(n99Var.getImageReceiver());
            addView(this.f, sye.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        hq8 hq8Var2 = this.f;
        if (hq8Var2 != null) {
            hq8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = ea9Var;
        this.r = ea9Var.a || (ea9Var.f != null && ((q99Var.n() || q99Var.H0) && fc6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        ea9 ea9Var3 = this.e;
        boolean z2 = ea9Var3.a;
        n99 n99Var2 = this.c;
        n99 n99Var3 = this.a;
        if (z2 || ea9Var3.f != null) {
            e(ea9Var);
            n99Var2.setAnimatedEmojiDrawable(null);
            if (n99Var3.getImageReceiver().y() != null) {
                n99Var3.getImageReceiver().y().J(0, false, false);
            }
            hq8 hq8Var3 = this.f;
            if (hq8Var3 != null) {
                hq8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            n99Var2.getImageReceiver().f();
            n99Var.getImageReceiver().f();
            dm dmVar = new dm(4, q99Var.K, this.e.g);
            dm dmVar2 = new dm(3, q99Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                dmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                dmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = wtb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                uub.x(this, dmVar, i2, rtbVar, mode2);
                uub.x(this, dmVar2, i2, rtbVar, mode2);
            }
            n99Var2.setAnimatedEmojiDrawable(dmVar);
            n99Var.setAnimatedEmojiDrawable(dmVar2);
            hq8 hq8Var4 = this.f;
            if (hq8Var4 != null) {
                hq8Var4.setAnimatedEmojiDrawable(dmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            n99Var3.setVisibility(0);
            n99Var.setVisibility(8);
        } else {
            n99Var3.setVisibility(8);
            n99Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = n99Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = n99Var.getLayoutParams();
        int M = ol.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = n99Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = n99Var3.getLayoutParams();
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
            ea9 ea9Var = this.e;
            q99 q99Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (ea9Var == null || !ea9Var.a) ? q99Var.I0 : q99Var.J0);
        }
        dm dmVar = this.b.e;
        if (dmVar != null && (ulVar = dmVar.k) != null) {
            if (this.E == 0) {
                ulVar.r0(ol.M(6.0f), 0, 0, ol.M(6.0f));
            } else {
                ulVar.q0(this.x ? ol.M(6.0f) : 0);
            }
        }
        ea9 ea9Var2 = this.e;
        if (ea9Var2 != null && ea9Var2.a && this.G != null && fc6.e(8200) && fc6.e(131072)) {
            RectF rectF = ol.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            k79 y = this.a.getImageReceiver().y();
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
    public final void e(ea9 ea9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        n99 n99Var;
        bmb bmbVar;
        ?? r14;
        TLRPC.Document document;
        q99 q99Var = this.Q;
        byte b = q99Var.N0;
        n99 n99Var2 = this.a;
        n99 n99Var3 = this.b;
        if (ea9Var != null && ea9Var.a) {
            n99Var2.getImageReceiver().g0(new k79(R.raw.star_reaction, ol.M(30.0f), ol.M(30.0f)));
            n99Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new p5b(1, lka.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && ea9Var != null && ea9Var.f != null) {
            n99Var2.getImageReceiver().g0(sx3.g(ea9Var.f));
            n99Var3.getImageReceiver().g0(sx3.g(ea9Var.f));
            return;
        }
        ea9 ea9Var2 = this.e;
        if (ea9Var2.b) {
            yg7 s1 = yg7.s1(q99Var.K);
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
            n99Var3.getImageReceiver().Z(cr5.b(document), "60_60_firstframe", null, null, this.r ? null : mr3.f(document, wtb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (ea9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) gw6.d0(q99Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                bmb f = mr3.f(tL_availableReaction2.activate_animation, wtb.m6, 0.2f, null);
                if (!fc6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    n99Var = n99Var2;
                    boolean z = false;
                    bmbVar = f;
                    if (lka.o() <= 0 || b == 4) {
                        n99Var3.getImageReceiver().Z(cr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : bmbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        n99Var.getImageReceiver().Z(cr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, bmbVar, 0L, "tgs", ea9Var, 0);
                        n99Var3.getImageReceiver().Z(cr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : bmbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    bmbVar = f;
                    n99Var = n99Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    n99Var2.getImageReceiver().Z(cr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, bmbVar, 0L, "tgs", ea9Var, 0);
                    n99Var3.getImageReceiver().Z(cr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : bmbVar, 0L, "tgs", this.e, 0);
                }
                if (n99Var.getImageReceiver().y() != null) {
                    n99Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(cr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, bmbVar, 0L, "tgs", ea9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                gw6.d0(q99Var.K);
                gw6.o1(imageReceiver, cr5.b(tL_availableReaction.around_animation), aa9.a());
            }
            hq8 hq8Var = this.f;
            if (hq8Var != null) {
                hq8Var.setImageReceiver(n99Var3.getImageReceiver());
            }
        }
    }

    public final void f(ea9 ea9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(ea9Var);
        this.x = contains;
        if (contains != z2) {
            n99 n99Var = this.b;
            n99 n99Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = n99Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                j63 j63Var = j63.h;
                duration.setInterpolator(j63Var).start();
                n99Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(j63Var).start();
            } else {
                n99Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                n99Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                n99Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                n99Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        ea9 ea9Var = this.e;
        if (ea9Var != null) {
            String str = ea9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(of6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        p99 p99Var;
        if (this.P) {
            q99 q99Var = this.Q;
            if (q99Var.R == null) {
                int action = motionEvent.getAction();
                l99 l99Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = q99Var.N0) != 3 && b != 4 && b != 5 && ((p99Var = q99Var.h0) == null || p99Var.l())) {
                        ol.e3(l99Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((q99Var.m0 == null || q99Var.o0 > 0.8f) && q99Var.h0 != null)) {
                    q99Var.s0 = true;
                    if (System.currentTimeMillis() - q99Var.t0 > 300) {
                        q99Var.t0 = System.currentTimeMillis();
                        q99Var.h0.k(this, this.e, q99Var.o0 > 0.8f, false);
                    }
                }
                if (!q99Var.s0 && q99Var.m0 != null) {
                    q99Var.p0 = 0.0f;
                    float f = q99Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    q99Var.R = ofFloat;
                    ofFloat.addUpdateListener(new f99(q99Var, f));
                    q99Var.R.addListener(new n18(q99Var, b2));
                    q99Var.R.setDuration(150L);
                    q99Var.R.setInterpolator(j63.f);
                    q99Var.R.start();
                }
                ol.r(l99Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
