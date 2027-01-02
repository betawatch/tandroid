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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m59 extends FrameLayout {
    public int H;
    public boolean I;
    public zxa J;
    public final j59 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final j59 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ o59 T;
    public final l59 a;
    public final l59 b;
    public final l59 c;
    public final ImageReceiver d;
    public a69 e;
    public ln8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m59(o59 o59Var, Context context) {
        super(context);
        this.T = o59Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new j59(this, b2);
        this.M = 1.0f;
        this.O = new j59(this, b);
        this.S = true;
        l59 l59Var = new l59(this, context, b2);
        this.a = l59Var;
        l59 l59Var2 = new l59(this, context, b);
        this.b = l59Var2;
        l59Var.getImageReceiver().L(0);
        l59Var.getImageReceiver().y0 = false;
        l59 l59Var3 = new l59(this, context, (byte) 2);
        this.c = l59Var3;
        addView(l59Var, f2i.e(34, 34, 17));
        addView(l59Var3, f2i.e(34, 34, 17));
        addView(l59Var2, f2i.e(34, 34, 17));
        if (o59Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        l59Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        l59Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        l59Var2.a.L(0);
        ImageReceiver imageReceiver = l59Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        l59Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        l59 l59Var = this.b;
        en enVar = l59Var.e;
        ImageReceiver imageReceiver = enVar != null ? enVar.k : l59Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        o59 o59Var = this.T;
        if (o59Var.B0 != null || this.R || !o59Var.K0) {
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
            ofFloat.addUpdateListener(new ds8(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(q33.h);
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
        o59 o59Var = this.T;
        l59 l59Var = this.b;
        if (z) {
            pm.r(this.K);
            l59 l59Var2 = this.a;
            if (l59Var2.getImageReceiver().x() != null && !l59Var2.getImageReceiver().x().u()) {
                l59Var2.getImageReceiver().x().stop();
                if (o59Var.n0) {
                    l59Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    l59Var2.getImageReceiver().x().J(l59Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            l59Var.setVisibility(4);
            l59Var2.setVisibility(0);
            this.w = false;
            l59Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            l59Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            l59Var.animate().cancel();
            if (o59Var.R0) {
                l59Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                l59Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                l59Var.setScaleY(0.0f);
                l59Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, a69 a69Var) {
        o59 o59Var = this.T;
        ave aveVar = o59Var.o0;
        byte b = o59Var.Q0;
        f(a69Var, false);
        a69 a69Var2 = this.e;
        if (a69Var2 != null && a69Var2.equals(a69Var)) {
            this.H = i;
            e(a69Var);
            return;
        }
        boolean p = yhf.h(o59Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && a69Var.d && !p);
        this.L = z;
        l59 l59Var = this.b;
        if (z && this.f == null) {
            ln8 ln8Var = new ln8(1, null, getContext());
            this.f = ln8Var;
            ln8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(l59Var.getImageReceiver());
            addView(this.f, f2i.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        ln8 ln8Var2 = this.f;
        if (ln8Var2 != null) {
            ln8Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = a69Var;
        this.r = a69Var.a || (a69Var.f != null && ((o59Var.n() || o59Var.K0) && a3i.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        a69 a69Var3 = this.e;
        boolean z2 = a69Var3.a;
        l59 l59Var2 = this.c;
        l59 l59Var3 = this.a;
        if (z2 || a69Var3.f != null) {
            e(a69Var);
            l59Var2.setAnimatedEmojiDrawable(null);
            if (l59Var3.getImageReceiver().x() != null) {
                l59Var3.getImageReceiver().x().J(0, false, false);
            }
            ln8 ln8Var3 = this.f;
            if (ln8Var3 != null) {
                ln8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            l59Var2.getImageReceiver().f();
            l59Var.getImageReceiver().f();
            en enVar = new en(4, o59Var.N, this.e.g);
            en enVar2 = new en(3, o59Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                enVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                enVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = eve.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                fwe.x(this, enVar, i2, aveVar, mode2);
                fwe.x(this, enVar2, i2, aveVar, mode2);
            }
            l59Var2.setAnimatedEmojiDrawable(enVar);
            l59Var.setAnimatedEmojiDrawable(enVar2);
            ln8 ln8Var4 = this.f;
            if (ln8Var4 != null) {
                ln8Var4.setAnimatedEmojiDrawable(enVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            l59Var3.setVisibility(0);
            l59Var.setVisibility(8);
        } else {
            l59Var3.setVisibility(8);
            l59Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = l59Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = l59Var.getLayoutParams();
        int M = pm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = l59Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = l59Var3.getLayoutParams();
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
            a69 a69Var = this.e;
            o59 o59Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (a69Var == null || !a69Var.a) ? o59Var.L0 : o59Var.M0);
        }
        en enVar = this.b.e;
        if (enVar != null && (vmVar = enVar.k) != null) {
            if (this.H == 0) {
                vmVar.p0(pm.M(6.0f), 0, 0, pm.M(6.0f));
            } else {
                vmVar.o0(this.x ? pm.M(6.0f) : 0);
            }
        }
        a69 a69Var2 = this.e;
        if (a69Var2 != null && a69Var2.a && this.J != null && a3i.e(8200) && a3i.e(131072)) {
            RectF rectF = pm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            n39 x = this.a.getImageReceiver().x();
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
    public final void e(a69 a69Var) {
        tfb tfbVar;
        l59 l59Var;
        aeb aebVar;
        ?? r14;
        dsb dsbVar;
        o59 o59Var = this.T;
        byte b = o59Var.Q0;
        l59 l59Var2 = this.a;
        l59 l59Var3 = this.b;
        if (a69Var != null && a69Var.a) {
            l59Var2.getImageReceiver().e0(new n39(R.raw.star_reaction, pm.M(30.0f), pm.M(30.0f)));
            l59Var3.getImageReceiver().e0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new zxa(1, yda.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && a69Var != null && a69Var.f != null) {
            l59Var2.getImageReceiver().e0(lw3.g(a69Var.f));
            l59Var3.getImageReceiver().e0(lw3.g(a69Var.f));
            return;
        }
        a69 a69Var2 = this.e;
        if (a69Var2.b) {
            rd7 w1 = rd7.w1(o59Var.N);
            long j = this.e.g;
            if (w1.f5 != null) {
                for (int i = 0; i < w1.f5.documents.size(); i++) {
                    if (w1.f5.documents.get(i).id == j) {
                        dsbVar = w1.f5.documents.get(i);
                        break;
                    }
                }
            }
            dsbVar = null;
            l59Var3.getImageReceiver().X(vo5.b(dsbVar), "60_60_firstframe", null, null, this.r ? null : iuh.e(dsbVar, eve.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (a69Var2.f != null) {
            tfb tfbVar2 = (tfb) ut6.e0(o59Var.N).r.get(this.e.f);
            if (tfbVar2 != null) {
                aeb e = iuh.e(tfbVar2.activate_animation, eve.g6, 0.2f, null);
                if (!a3i.e(8200) || b == 4) {
                    tfbVar = tfbVar2;
                    l59Var = l59Var2;
                    boolean z = false;
                    aebVar = e;
                    if (yda.o() <= 0 || b == 4) {
                        l59Var3.getImageReceiver().X(vo5.b(tfbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : aebVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        l59Var.getImageReceiver().X(vo5.b(tfbVar.appear_animation), "30_30_nolimit", null, null, aebVar, 0L, "tgs", a69Var, 0);
                        l59Var3.getImageReceiver().X(vo5.b(tfbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : aebVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    aebVar = e;
                    l59Var = l59Var2;
                    r14 = 0;
                    tfbVar = tfbVar2;
                    l59Var2.getImageReceiver().X(vo5.b(tfbVar2.appear_animation), "30_30_nolimit", null, null, aebVar, 0L, "tgs", a69Var, 0);
                    l59Var3.getImageReceiver().X(vo5.b(tfbVar.select_animation), "60_60_pcache", null, null, this.r ? null : aebVar, 0L, "tgs", this.e, 0);
                }
                if (l59Var.getImageReceiver().x() != null) {
                    l59Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().X(vo5.b(tfbVar.select_animation), "60_60_pcache", null, null, aebVar, 0L, "tgs", a69Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                ut6.e0(o59Var.N);
                ut6.p1(imageReceiver, vo5.b(tfbVar.around_animation), w59.a());
            }
            ln8 ln8Var = this.f;
            if (ln8Var != null) {
                ln8Var.setImageReceiver(l59Var3.getImageReceiver());
            }
        }
    }

    public final void f(a69 a69Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(a69Var);
        this.x = contains;
        if (contains != z2) {
            l59 l59Var = this.b;
            l59 l59Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = l59Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                q33 q33Var = q33.h;
                duration.setInterpolator(q33Var).start();
                l59Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(q33Var).start();
            } else {
                l59Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                l59Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                l59Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                l59Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        a69 a69Var = this.e;
        if (a69Var != null) {
            String str = a69Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(md6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        n59 n59Var;
        if (this.S) {
            o59 o59Var = this.T;
            if (o59Var.U == null) {
                int action = motionEvent.getAction();
                j59 j59Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = o59Var.Q0) != 3 && b != 4 && b != 5 && ((n59Var = o59Var.k0) == null || n59Var.a0())) {
                        pm.i3(j59Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((o59Var.p0 == null || o59Var.r0 > 0.8f) && o59Var.k0 != null)) {
                    o59Var.v0 = true;
                    if (System.currentTimeMillis() - o59Var.w0 > 300) {
                        o59Var.w0 = System.currentTimeMillis();
                        o59Var.k0.R(this, this.e, o59Var.r0 > 0.8f, false);
                    }
                }
                if (!o59Var.v0 && o59Var.p0 != null) {
                    o59Var.s0 = 0.0f;
                    float f = o59Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    o59Var.U = ofFloat;
                    ofFloat.addUpdateListener(new d59(o59Var, f));
                    o59Var.U.addListener(new e08(o59Var, b2));
                    o59Var.U.setDuration(150L);
                    o59Var.U.setInterpolator(q33.f);
                    o59Var.U.start();
                }
                pm.r(j59Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
