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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fk9 extends FrameLayout {
    public int H;
    public boolean I;
    public qhb J;
    public final ck9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final ck9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ hk9 T;
    public final ek9 a;
    public final ek9 b;
    public final ek9 c;
    public final ImageReceiver d;
    public vk9 e;
    public r09 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk9(hk9 hk9Var, Context context) {
        super(context);
        this.T = hk9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new ck9(this, b2);
        this.M = 1.0f;
        this.O = new ck9(this, b);
        this.S = true;
        ek9 ek9Var = new ek9(this, context, b2);
        this.a = ek9Var;
        ek9 ek9Var2 = new ek9(this, context, b);
        this.b = ek9Var2;
        ek9Var.getImageReceiver().L(0);
        ek9Var.getImageReceiver().y0 = false;
        ek9 ek9Var3 = new ek9(this, context, (byte) 2);
        this.c = ek9Var3;
        addView(ek9Var, zdf.e(34, 34, 17));
        addView(ek9Var3, zdf.e(34, 34, 17));
        addView(ek9Var2, zdf.e(34, 34, 17));
        if (hk9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        ek9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ek9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ek9Var2.a.L(0);
        ImageReceiver imageReceiver = ek9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        ek9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        ek9 ek9Var = this.b;
        rm rmVar = ek9Var.e;
        ImageReceiver imageReceiver = rmVar != null ? rmVar.k : ek9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        hk9 hk9Var = this.T;
        if (hk9Var.B0 != null || this.R || !hk9Var.K0) {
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
        cm.r(this.K);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new v79(this, (byte) 12));
            this.N.setDuration(150L);
            this.N.setInterpolator(i83.h);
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
        cm.g3(this.K, i);
    }

    public final void c() {
        boolean z = this.r;
        hk9 hk9Var = this.T;
        ek9 ek9Var = this.b;
        if (z) {
            cm.r(this.K);
            ek9 ek9Var2 = this.a;
            if (ek9Var2.getImageReceiver().x() != null && !ek9Var2.getImageReceiver().x().u()) {
                ek9Var2.getImageReceiver().x().stop();
                if (hk9Var.n0) {
                    ek9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    ek9Var2.getImageReceiver().x().J(ek9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            ek9Var.setVisibility(4);
            ek9Var2.setVisibility(0);
            this.w = false;
            ek9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            ek9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            ek9Var.animate().cancel();
            if (hk9Var.R0) {
                ek9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                ek9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                ek9Var.setScaleY(0.0f);
                ek9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, vk9 vk9Var) {
        hk9 hk9Var = this.T;
        f6c f6cVar = hk9Var.o0;
        byte b = hk9Var.Q0;
        f(vk9Var, false);
        vk9 vk9Var2 = this.e;
        if (vk9Var2 != null && vk9Var2.equals(vk9Var)) {
            this.H = i;
            e(vk9Var);
            return;
        }
        boolean p = ztc.h(hk9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && vk9Var.d && !p);
        this.L = z;
        ek9 ek9Var = this.b;
        if (z && this.f == null) {
            r09 r09Var = new r09(1, null, getContext());
            this.f = r09Var;
            r09Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(ek9Var.getImageReceiver());
            addView(this.f, zdf.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        r09 r09Var2 = this.f;
        if (r09Var2 != null) {
            r09Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = vk9Var;
        this.r = vk9Var.a || (vk9Var.f != null && ((hk9Var.n() || hk9Var.K0) && fk6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        vk9 vk9Var3 = this.e;
        boolean z2 = vk9Var3.a;
        ek9 ek9Var2 = this.c;
        ek9 ek9Var3 = this.a;
        if (z2 || vk9Var3.f != null) {
            e(vk9Var);
            ek9Var2.setAnimatedEmojiDrawable(null);
            if (ek9Var3.getImageReceiver().x() != null) {
                ek9Var3.getImageReceiver().x().J(0, false, false);
            }
            r09 r09Var3 = this.f;
            if (r09Var3 != null) {
                r09Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            ek9Var2.getImageReceiver().f();
            ek9Var.getImageReceiver().f();
            rm rmVar = new rm(4, hk9Var.N, this.e.g);
            rm rmVar2 = new rm(3, hk9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                rmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                rmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = j6c.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                m7c.x(this, rmVar, i2, f6cVar, mode2);
                m7c.x(this, rmVar2, i2, f6cVar, mode2);
            }
            ek9Var2.setAnimatedEmojiDrawable(rmVar);
            ek9Var.setAnimatedEmojiDrawable(rmVar2);
            r09 r09Var4 = this.f;
            if (r09Var4 != null) {
                r09Var4.setAnimatedEmojiDrawable(rmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            ek9Var3.setVisibility(0);
            ek9Var.setVisibility(8);
        } else {
            ek9Var3.setVisibility(8);
            ek9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = ek9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ek9Var.getLayoutParams();
        int M = cm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = ek9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = ek9Var3.getLayoutParams();
        int M2 = cm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        im imVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - cm.M(1.0f);
            vk9 vk9Var = this.e;
            hk9 hk9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (vk9Var == null || !vk9Var.a) ? hk9Var.L0 : hk9Var.M0);
        }
        rm rmVar = this.b.e;
        if (rmVar != null && (imVar = rmVar.k) != null) {
            if (this.H == 0) {
                imVar.q0(cm.M(6.0f), 0, 0, cm.M(6.0f));
            } else {
                imVar.p0(this.x ? cm.M(6.0f) : 0);
            }
        }
        vk9 vk9Var2 = this.e;
        if (vk9Var2 != null && vk9Var2.a && this.J != null && fk6.e(8200) && fk6.e(131072)) {
            RectF rectF = cm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            bi9 x = this.a.getImageReceiver().x();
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
    public final void e(vk9 vk9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        ek9 ek9Var;
        oyb oybVar;
        ?? r14;
        TLRPC.Document document;
        hk9 hk9Var = this.T;
        byte b = hk9Var.Q0;
        ek9 ek9Var2 = this.a;
        ek9 ek9Var3 = this.b;
        if (vk9Var != null && vk9Var.a) {
            ek9Var2.getImageReceiver().f0(new bi9(R.raw.star_reaction, cm.M(30.0f), cm.M(30.0f)));
            ek9Var3.getImageReceiver().f0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new qhb(1, hwa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && vk9Var != null && vk9Var.f != null) {
            ek9Var2.getImageReceiver().f0(m14.g(vk9Var.f));
            ek9Var3.getImageReceiver().f0(m14.g(vk9Var.f));
            return;
        }
        vk9 vk9Var2 = this.e;
        if (vk9Var2.b) {
            ep7 s1 = ep7.s1(hk9Var.N);
            long j = this.e.g;
            if (s1.e5 != null) {
                for (int i = 0; i < s1.e5.documents.size(); i++) {
                    if (s1.e5.documents.get(i).id == j) {
                        document = s1.e5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            ek9Var3.getImageReceiver().Y(qy5.b(document), "60_60_firstframe", null, null, this.r ? null : av3.f(document, j6c.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (vk9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) l47.d0(hk9Var.N).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                oyb f = av3.f(tL_availableReaction2.activate_animation, j6c.g6, 0.2f, null);
                if (!fk6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    ek9Var = ek9Var2;
                    boolean z = false;
                    oybVar = f;
                    if (hwa.o() <= 0 || b == 4) {
                        ek9Var3.getImageReceiver().Y(qy5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : oybVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        ek9Var.getImageReceiver().Y(qy5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, oybVar, 0L, "tgs", vk9Var, 0);
                        ek9Var3.getImageReceiver().Y(qy5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : oybVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    oybVar = f;
                    ek9Var = ek9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    ek9Var2.getImageReceiver().Y(qy5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, oybVar, 0L, "tgs", vk9Var, 0);
                    ek9Var3.getImageReceiver().Y(qy5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : oybVar, 0L, "tgs", this.e, 0);
                }
                if (ek9Var.getImageReceiver().x() != null) {
                    ek9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().Y(qy5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, oybVar, 0L, "tgs", vk9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                l47.d0(hk9Var.N);
                l47.o1(imageReceiver, qy5.b(tL_availableReaction.around_animation), rk9.a());
            }
            r09 r09Var = this.f;
            if (r09Var != null) {
                r09Var.setImageReceiver(ek9Var3.getImageReceiver());
            }
        }
    }

    public final void f(vk9 vk9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(vk9Var);
        this.x = contains;
        if (contains != z2) {
            ek9 ek9Var = this.b;
            ek9 ek9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = ek9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                i83 i83Var = i83.h;
                duration.setInterpolator(i83Var).start();
                ek9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(i83Var).start();
            } else {
                ek9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                ek9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                ek9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                ek9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        vk9 vk9Var = this.e;
        if (vk9Var != null) {
            String str = vk9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(on6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        gk9 gk9Var;
        if (this.S) {
            hk9 hk9Var = this.T;
            if (hk9Var.U == null) {
                int action = motionEvent.getAction();
                ck9 ck9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = hk9Var.Q0) != 3 && b != 4 && b != 5 && ((gk9Var = hk9Var.k0) == null || gk9Var.A())) {
                        cm.g3(ck9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((hk9Var.p0 == null || hk9Var.r0 > 0.8f) && hk9Var.k0 != null)) {
                    hk9Var.v0 = true;
                    if (System.currentTimeMillis() - hk9Var.w0 > 300) {
                        hk9Var.w0 = System.currentTimeMillis();
                        hk9Var.k0.z(this, this.e, hk9Var.r0 > 0.8f, false);
                    }
                }
                if (!hk9Var.v0 && hk9Var.p0 != null) {
                    hk9Var.s0 = 0.0f;
                    float f = hk9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hk9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new wj9(hk9Var, f));
                    hk9Var.U.addListener(new ub8(hk9Var, b2));
                    hk9Var.U.setDuration(150L);
                    hk9Var.U.setInterpolator(i83.f);
                    hk9Var.U.start();
                }
                cm.r(ck9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
