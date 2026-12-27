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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class uk9 extends FrameLayout {
    public int H;
    public boolean I;
    public iib J;
    public final rk9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final rk9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ wk9 T;
    public final tk9 a;
    public final tk9 b;
    public final tk9 c;
    public final ImageReceiver d;
    public kl9 e;
    public b19 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk9(wk9 wk9Var, Context context) {
        super(context);
        this.T = wk9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new rk9(this, b2);
        this.M = 1.0f;
        this.O = new rk9(this, b);
        this.S = true;
        tk9 tk9Var = new tk9(this, context, b2);
        this.a = tk9Var;
        tk9 tk9Var2 = new tk9(this, context, b);
        this.b = tk9Var2;
        tk9Var.getImageReceiver().L(0);
        tk9Var.getImageReceiver().y0 = false;
        tk9 tk9Var3 = new tk9(this, context, (byte) 2);
        this.c = tk9Var3;
        addView(tk9Var, hyg.e(34, 34, 17));
        addView(tk9Var3, hyg.e(34, 34, 17));
        addView(tk9Var2, hyg.e(34, 34, 17));
        if (wk9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        tk9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        tk9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        tk9Var2.a.L(0);
        ImageReceiver imageReceiver = tk9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        tk9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        tk9 tk9Var = this.b;
        pn pnVar = tk9Var.e;
        ImageReceiver imageReceiver = pnVar != null ? pnVar.k : tk9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        wk9 wk9Var = this.T;
        if (wk9Var.B0 != null || this.R || !wk9Var.K0) {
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
            ofFloat.addUpdateListener(new e69(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(c93.h);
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
        wk9 wk9Var = this.T;
        tk9 tk9Var = this.b;
        if (z) {
            an.r(this.K);
            tk9 tk9Var2 = this.a;
            if (tk9Var2.getImageReceiver().x() != null && !tk9Var2.getImageReceiver().x().u()) {
                tk9Var2.getImageReceiver().x().stop();
                if (wk9Var.n0) {
                    tk9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    tk9Var2.getImageReceiver().x().J(tk9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            tk9Var.setVisibility(4);
            tk9Var2.setVisibility(0);
            this.w = false;
            tk9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            tk9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            tk9Var.animate().cancel();
            if (wk9Var.R0) {
                tk9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                tk9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                tk9Var.setScaleY(0.0f);
                tk9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, kl9 kl9Var) {
        wk9 wk9Var = this.T;
        bqd bqdVar = wk9Var.o0;
        byte b = wk9Var.Q0;
        f(kl9Var, false);
        kl9 kl9Var2 = this.e;
        if (kl9Var2 != null && kl9Var2.equals(kl9Var)) {
            this.H = i;
            e(kl9Var);
            return;
        }
        boolean p = aee.h(wk9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && kl9Var.d && !p);
        this.L = z;
        tk9 tk9Var = this.b;
        if (z && this.f == null) {
            b19 b19Var = new b19(1, null, getContext());
            this.f = b19Var;
            b19Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(tk9Var.getImageReceiver());
            addView(this.f, hyg.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        b19 b19Var2 = this.f;
        if (b19Var2 != null) {
            b19Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = kl9Var;
        this.r = kl9Var.a || (kl9Var.f != null && ((wk9Var.n() || wk9Var.K0) && gl6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        kl9 kl9Var3 = this.e;
        boolean z2 = kl9Var3.a;
        tk9 tk9Var2 = this.c;
        tk9 tk9Var3 = this.a;
        if (z2 || kl9Var3.f != null) {
            e(kl9Var);
            tk9Var2.setAnimatedEmojiDrawable(null);
            if (tk9Var3.getImageReceiver().x() != null) {
                tk9Var3.getImageReceiver().x().J(0, false, false);
            }
            b19 b19Var3 = this.f;
            if (b19Var3 != null) {
                b19Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            tk9Var2.getImageReceiver().f();
            tk9Var.getImageReceiver().f();
            pn pnVar = new pn(4, wk9Var.N, this.e.g);
            pn pnVar2 = new pn(3, wk9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                pnVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                pnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = fqd.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                hrd.x(this, pnVar, i2, bqdVar, mode2);
                hrd.x(this, pnVar2, i2, bqdVar, mode2);
            }
            tk9Var2.setAnimatedEmojiDrawable(pnVar);
            tk9Var.setAnimatedEmojiDrawable(pnVar2);
            b19 b19Var4 = this.f;
            if (b19Var4 != null) {
                b19Var4.setAnimatedEmojiDrawable(pnVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            tk9Var3.setVisibility(0);
            tk9Var.setVisibility(8);
        } else {
            tk9Var3.setVisibility(8);
            tk9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = tk9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = tk9Var.getLayoutParams();
        int M = an.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = tk9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = tk9Var3.getLayoutParams();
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
            kl9 kl9Var = this.e;
            wk9 wk9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (kl9Var == null || !kl9Var.a) ? wk9Var.L0 : wk9Var.M0);
        }
        pn pnVar = this.b.e;
        if (pnVar != null && (gnVar = pnVar.k) != null) {
            if (this.H == 0) {
                gnVar.q0(an.M(6.0f), 0, 0, an.M(6.0f));
            } else {
                gnVar.p0(this.x ? an.M(6.0f) : 0);
            }
        }
        kl9 kl9Var2 = this.e;
        if (kl9Var2 != null && kl9Var2.a && this.J != null && gl6.e(8200) && gl6.e(131072)) {
            RectF rectF = an.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            qi9 x = this.a.getImageReceiver().x();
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
    public final void e(kl9 kl9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        tk9 tk9Var;
        czb czbVar;
        ?? r14;
        TLRPC.Document document;
        wk9 wk9Var = this.T;
        byte b = wk9Var.Q0;
        tk9 tk9Var2 = this.a;
        tk9 tk9Var3 = this.b;
        if (kl9Var != null && kl9Var.a) {
            tk9Var2.getImageReceiver().f0(new qi9(R.raw.star_reaction, an.M(30.0f), an.M(30.0f)));
            tk9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new iib(1, pwa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && kl9Var != null && kl9Var.f != null) {
            tk9Var2.getImageReceiver().f0(o24.g(kl9Var.f));
            tk9Var3.getImageReceiver().f0(o24.g(kl9Var.f));
            return;
        }
        kl9 kl9Var2 = this.e;
        if (kl9Var2.b) {
            wp7 w1 = wp7.w1(wk9Var.N);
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
            tk9Var3.getImageReceiver().Y(mz5.b(document), "60_60_firstframe", null, null, this.r ? null : aw3.f(document, fqd.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (kl9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) c57.e0(wk9Var.N).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                czb f = aw3.f(tL_availableReaction2.activate_animation, fqd.g6, 0.2f, null);
                if (!gl6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    tk9Var = tk9Var2;
                    boolean z = false;
                    czbVar = f;
                    if (pwa.o() <= 0 || b == 4) {
                        tk9Var3.getImageReceiver().Y(mz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : czbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        tk9Var.getImageReceiver().Y(mz5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, czbVar, 0L, "tgs", kl9Var, 0);
                        tk9Var3.getImageReceiver().Y(mz5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : czbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    czbVar = f;
                    tk9Var = tk9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    tk9Var2.getImageReceiver().Y(mz5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, czbVar, 0L, "tgs", kl9Var, 0);
                    tk9Var3.getImageReceiver().Y(mz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : czbVar, 0L, "tgs", this.e, 0);
                }
                if (tk9Var.getImageReceiver().x() != null) {
                    tk9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().Y(mz5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, czbVar, 0L, "tgs", kl9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                c57.e0(wk9Var.N);
                c57.p1(imageReceiver, mz5.b(tL_availableReaction.around_animation), gl9.a());
            }
            b19 b19Var = this.f;
            if (b19Var != null) {
                b19Var.setImageReceiver(tk9Var3.getImageReceiver());
            }
        }
    }

    public final void f(kl9 kl9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(kl9Var);
        this.x = contains;
        if (contains != z2) {
            tk9 tk9Var = this.b;
            tk9 tk9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = tk9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                c93 c93Var = c93.h;
                duration.setInterpolator(c93Var).start();
                tk9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(c93Var).start();
            } else {
                tk9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                tk9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                tk9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                tk9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        kl9 kl9Var = this.e;
        if (kl9Var != null) {
            String str = kl9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(oo6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        vk9 vk9Var;
        if (this.S) {
            wk9 wk9Var = this.T;
            if (wk9Var.U == null) {
                int action = motionEvent.getAction();
                rk9 rk9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = wk9Var.Q0) != 3 && b != 4 && b != 5 && ((vk9Var = wk9Var.k0) == null || vk9Var.v())) {
                        an.i3(rk9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((wk9Var.p0 == null || wk9Var.r0 > 0.8f) && wk9Var.k0 != null)) {
                    wk9Var.v0 = true;
                    if (System.currentTimeMillis() - wk9Var.w0 > 300) {
                        wk9Var.w0 = System.currentTimeMillis();
                        wk9Var.k0.o(this, this.e, wk9Var.r0 > 0.8f, false);
                    }
                }
                if (!wk9Var.v0 && wk9Var.p0 != null) {
                    wk9Var.s0 = 0.0f;
                    float f = wk9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    wk9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new lk9(wk9Var, f));
                    wk9Var.U.addListener(new fc8(wk9Var, b2));
                    wk9Var.U.setDuration(150L);
                    wk9Var.U.setInterpolator(c93.f);
                    wk9Var.U.start();
                }
                an.r(rk9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
