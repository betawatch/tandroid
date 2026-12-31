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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a99 extends FrameLayout {
    public int H;
    public boolean I;
    public y2b J;
    public final x89 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final x89 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ c99 T;
    public final z89 a;
    public final z89 b;
    public final z89 c;
    public final ImageReceiver d;
    public p99 e;
    public lq8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a99(c99 c99Var, Context context) {
        super(context);
        this.T = c99Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new x89(this, b2);
        this.M = 1.0f;
        this.O = new x89(this, b);
        this.S = true;
        z89 z89Var = new z89(this, context, b2);
        this.a = z89Var;
        z89 z89Var2 = new z89(this, context, b);
        this.b = z89Var2;
        z89Var.getImageReceiver().L(0);
        z89Var.getImageReceiver().y0 = false;
        z89 z89Var3 = new z89(this, context, (byte) 2);
        this.c = z89Var3;
        addView(z89Var, g2i.e(34, 34, 17));
        addView(z89Var3, g2i.e(34, 34, 17));
        addView(z89Var2, g2i.e(34, 34, 17));
        if (c99Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        z89Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        z89Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        z89Var2.a.L(0);
        ImageReceiver imageReceiver = z89Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        z89Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        z89 z89Var = this.b;
        en enVar = z89Var.e;
        ImageReceiver imageReceiver = enVar != null ? enVar.k : z89Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        c99 c99Var = this.T;
        if (c99Var.B0 != null || this.R || !c99Var.K0) {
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
        pm.r(this.K);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new gv8(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(t43.h);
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
        pm.i3(this.K, i);
    }

    public final void c() {
        boolean z = this.r;
        c99 c99Var = this.T;
        z89 z89Var = this.b;
        if (z) {
            pm.r(this.K);
            z89 z89Var2 = this.a;
            if (z89Var2.getImageReceiver().x() != null && !z89Var2.getImageReceiver().x().u()) {
                z89Var2.getImageReceiver().x().stop();
                if (c99Var.n0) {
                    z89Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    z89Var2.getImageReceiver().x().J(z89Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            z89Var.setVisibility(4);
            z89Var2.setVisibility(0);
            this.w = false;
            z89Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            z89Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            z89Var.animate().cancel();
            if (c99Var.R0) {
                z89Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                z89Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                z89Var.setScaleY(0.0f);
                z89Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, p99 p99Var) {
        c99 c99Var = this.T;
        wue wueVar = c99Var.o0;
        byte b = c99Var.Q0;
        f(p99Var, false);
        p99 p99Var2 = this.e;
        if (p99Var2 != null && p99Var2.equals(p99Var)) {
            this.H = i;
            e(p99Var);
            return;
        }
        boolean p = zhf.h(c99Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && p99Var.d && !p);
        this.L = z;
        z89 z89Var = this.b;
        if (z && this.f == null) {
            lq8 lq8Var = new lq8(1, null, getContext());
            this.f = lq8Var;
            lq8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(z89Var.getImageReceiver());
            addView(this.f, g2i.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        lq8 lq8Var2 = this.f;
        if (lq8Var2 != null) {
            lq8Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = p99Var;
        this.r = p99Var.a || (p99Var.f != null && ((c99Var.n() || c99Var.K0) && a3i.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        p99 p99Var3 = this.e;
        boolean z2 = p99Var3.a;
        z89 z89Var2 = this.c;
        z89 z89Var3 = this.a;
        if (z2 || p99Var3.f != null) {
            e(p99Var);
            z89Var2.setAnimatedEmojiDrawable(null);
            if (z89Var3.getImageReceiver().x() != null) {
                z89Var3.getImageReceiver().x().J(0, false, false);
            }
            lq8 lq8Var3 = this.f;
            if (lq8Var3 != null) {
                lq8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            z89Var2.getImageReceiver().f();
            z89Var.getImageReceiver().f();
            en enVar = new en(4, c99Var.N, this.e.g);
            en enVar2 = new en(3, c99Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                enVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                enVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = ave.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                bwe.x(this, enVar, i2, wueVar, mode2);
                bwe.x(this, enVar2, i2, wueVar, mode2);
            }
            z89Var2.setAnimatedEmojiDrawable(enVar);
            z89Var.setAnimatedEmojiDrawable(enVar2);
            lq8 lq8Var4 = this.f;
            if (lq8Var4 != null) {
                lq8Var4.setAnimatedEmojiDrawable(enVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            z89Var3.setVisibility(0);
            z89Var.setVisibility(8);
        } else {
            z89Var3.setVisibility(8);
            z89Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = z89Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = z89Var.getLayoutParams();
        int M = pm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = z89Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = z89Var3.getLayoutParams();
        int M2 = pm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        vm vmVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - pm.M(1.0f);
            p99 p99Var = this.e;
            c99 c99Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (p99Var == null || !p99Var.a) ? c99Var.L0 : c99Var.M0);
        }
        en enVar = this.b.e;
        if (enVar != null && (vmVar = enVar.k) != null) {
            if (this.H == 0) {
                vmVar.p0(pm.M(6.0f), 0, 0, pm.M(6.0f));
            } else {
                vmVar.o0(this.x ? pm.M(6.0f) : 0);
            }
        }
        p99 p99Var2 = this.e;
        if (p99Var2 != null && p99Var2.a && this.J != null && a3i.e(8200) && a3i.e(131072)) {
            RectF rectF = pm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            a79 x = this.a.getImageReceiver().x();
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
    public final void e(p99 p99Var) {
        blb blbVar;
        z89 z89Var;
        ijb ijbVar;
        ?? r14;
        TLRPC.Document document;
        c99 c99Var = this.T;
        byte b = c99Var.Q0;
        z89 z89Var2 = this.a;
        z89 z89Var3 = this.b;
        if (p99Var != null && p99Var.a) {
            z89Var2.getImageReceiver().e0(new a79(R.raw.star_reaction, pm.M(30.0f), pm.M(30.0f)));
            z89Var3.getImageReceiver().e0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new y2b(1, oia.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && p99Var != null && p99Var.f != null) {
            z89Var2.getImageReceiver().e0(wx3.g(p99Var.f));
            z89Var3.getImageReceiver().e0(wx3.g(p99Var.f));
            return;
        }
        p99 p99Var2 = this.e;
        if (p99Var2.b) {
            gg7 w1 = gg7.w1(c99Var.N);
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
            z89Var3.getImageReceiver().X(tq5.c(document), "60_60_firstframe", null, null, this.r ? null : lr3.f(document, ave.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (p99Var2.f != null) {
            blb blbVar2 = (blb) cw6.e0(c99Var.N).r.get(this.e.f);
            if (blbVar2 != null) {
                ijb f = lr3.f(blbVar2.activate_animation, ave.g6, 0.2f, null);
                if (!a3i.e(8200) || b == 4) {
                    blbVar = blbVar2;
                    z89Var = z89Var2;
                    boolean z = false;
                    ijbVar = f;
                    if (oia.o() <= 0 || b == 4) {
                        z89Var3.getImageReceiver().X(tq5.c(blbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : ijbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        z89Var.getImageReceiver().X(tq5.c(blbVar.appear_animation), "30_30_nolimit", null, null, ijbVar, 0L, "tgs", p99Var, 0);
                        z89Var3.getImageReceiver().X(tq5.c(blbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : ijbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    ijbVar = f;
                    z89Var = z89Var2;
                    r14 = 0;
                    blbVar = blbVar2;
                    z89Var2.getImageReceiver().X(tq5.c(blbVar2.appear_animation), "30_30_nolimit", null, null, ijbVar, 0L, "tgs", p99Var, 0);
                    z89Var3.getImageReceiver().X(tq5.c(blbVar.select_animation), "60_60_pcache", null, null, this.r ? null : ijbVar, 0L, "tgs", this.e, 0);
                }
                if (z89Var.getImageReceiver().x() != null) {
                    z89Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().X(tq5.c(blbVar.select_animation), "60_60_pcache", null, null, ijbVar, 0L, "tgs", p99Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                cw6.e0(c99Var.N);
                cw6.p1(imageReceiver, tq5.c(blbVar.around_animation), l99.a());
            }
            lq8 lq8Var = this.f;
            if (lq8Var != null) {
                lq8Var.setImageReceiver(z89Var3.getImageReceiver());
            }
        }
    }

    public final void f(p99 p99Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(p99Var);
        this.x = contains;
        if (contains != z2) {
            z89 z89Var = this.b;
            z89 z89Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = z89Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                z89Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(t43Var).start();
            } else {
                z89Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                z89Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                z89Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                z89Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        p99 p99Var = this.e;
        if (p99Var != null) {
            String str = p99Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(rf6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        b99 b99Var;
        if (this.S) {
            c99 c99Var = this.T;
            if (c99Var.U == null) {
                int action = motionEvent.getAction();
                x89 x89Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = c99Var.Q0) != 3 && b != 4 && b != 5 && ((b99Var = c99Var.k0) == null || b99Var.p0())) {
                        pm.i3(x89Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((c99Var.p0 == null || c99Var.r0 > 0.8f) && c99Var.k0 != null)) {
                    c99Var.v0 = true;
                    if (System.currentTimeMillis() - c99Var.w0 > 300) {
                        c99Var.w0 = System.currentTimeMillis();
                        c99Var.k0.o0(this, this.e, c99Var.r0 > 0.8f, false);
                    }
                }
                if (!c99Var.v0 && c99Var.p0 != null) {
                    c99Var.s0 = 0.0f;
                    float f = c99Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    c99Var.U = ofFloat;
                    ofFloat.addUpdateListener(new r89(c99Var, f));
                    c99Var.U.addListener(new t28(c99Var, b2));
                    c99Var.U.setDuration(150L);
                    c99Var.U.setInterpolator(t43.f);
                    c99Var.U.start();
                }
                pm.r(x89Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
