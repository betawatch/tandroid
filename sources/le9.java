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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class le9 extends FrameLayout {
    public int H;
    public boolean I;
    public w9b J;
    public final ie9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final ie9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ ne9 T;
    public final ke9 a;
    public final ke9 b;
    public final ke9 c;
    public final ImageReceiver d;
    public af9 e;
    public iv8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le9(ne9 ne9Var, Context context) {
        super(context);
        this.T = ne9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new ie9(this, b2);
        this.M = 1.0f;
        this.O = new ie9(this, b);
        this.S = true;
        ke9 ke9Var = new ke9(this, context, b2);
        this.a = ke9Var;
        ke9 ke9Var2 = new ke9(this, context, b);
        this.b = ke9Var2;
        ke9Var.getImageReceiver().L(0);
        ke9Var.getImageReceiver().y0 = false;
        ke9 ke9Var3 = new ke9(this, context, (byte) 2);
        this.c = ke9Var3;
        addView(ke9Var, euh.e(34, 34, 17));
        addView(ke9Var3, euh.e(34, 34, 17));
        addView(ke9Var2, euh.e(34, 34, 17));
        if (ne9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        ke9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ke9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ke9Var2.a.L(0);
        ImageReceiver imageReceiver = ke9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        ke9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        ke9 ke9Var = this.b;
        cn cnVar = ke9Var.e;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : ke9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        ne9 ne9Var = this.T;
        if (ne9Var.B0 != null || this.R || !ne9Var.K0) {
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
        nm.r(this.K);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.M = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.N = ofFloat;
            ofFloat.addUpdateListener(new h09(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(i63.h);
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
        nm.i3(this.K, i);
    }

    public final void c() {
        boolean z = this.r;
        ne9 ne9Var = this.T;
        ke9 ke9Var = this.b;
        if (z) {
            nm.r(this.K);
            ke9 ke9Var2 = this.a;
            if (ke9Var2.getImageReceiver().x() != null && !ke9Var2.getImageReceiver().x().u()) {
                ke9Var2.getImageReceiver().x().stop();
                if (ne9Var.n0) {
                    ke9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    ke9Var2.getImageReceiver().x().J(ke9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            ke9Var.setVisibility(4);
            ke9Var2.setVisibility(0);
            this.w = false;
            ke9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            ke9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            ke9Var.animate().cancel();
            if (ne9Var.R0) {
                ke9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                ke9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                ke9Var.setScaleY(0.0f);
                ke9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, af9 af9Var) {
        ne9 ne9Var = this.T;
        ule uleVar = ne9Var.o0;
        byte b = ne9Var.Q0;
        f(af9Var, false);
        af9 af9Var2 = this.e;
        if (af9Var2 != null && af9Var2.equals(af9Var)) {
            this.H = i;
            e(af9Var);
            return;
        }
        boolean p = t9f.h(ne9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && af9Var.d && !p);
        this.L = z;
        ke9 ke9Var = this.b;
        if (z && this.f == null) {
            iv8 iv8Var = new iv8(1, null, getContext());
            this.f = iv8Var;
            iv8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(ke9Var.getImageReceiver());
            addView(this.f, euh.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        iv8 iv8Var2 = this.f;
        if (iv8Var2 != null) {
            iv8Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = af9Var;
        this.r = af9Var.a || (af9Var.f != null && ((ne9Var.n() || ne9Var.K0) && tuh.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        af9 af9Var3 = this.e;
        boolean z2 = af9Var3.a;
        ke9 ke9Var2 = this.c;
        ke9 ke9Var3 = this.a;
        if (z2 || af9Var3.f != null) {
            e(af9Var);
            ke9Var2.setAnimatedEmojiDrawable(null);
            if (ke9Var3.getImageReceiver().x() != null) {
                ke9Var3.getImageReceiver().x().J(0, false, false);
            }
            iv8 iv8Var3 = this.f;
            if (iv8Var3 != null) {
                iv8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            ke9Var2.getImageReceiver().f();
            ke9Var.getImageReceiver().f();
            cn cnVar = new cn(4, ne9Var.N, this.e.g);
            cn cnVar2 = new cn(3, ne9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                cnVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                cnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = yle.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                ane.x(this, cnVar, i2, uleVar, mode2);
                ane.x(this, cnVar2, i2, uleVar, mode2);
            }
            ke9Var2.setAnimatedEmojiDrawable(cnVar);
            ke9Var.setAnimatedEmojiDrawable(cnVar2);
            iv8 iv8Var4 = this.f;
            if (iv8Var4 != null) {
                iv8Var4.setAnimatedEmojiDrawable(cnVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            ke9Var3.setVisibility(0);
            ke9Var.setVisibility(8);
        } else {
            ke9Var3.setVisibility(8);
            ke9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = ke9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ke9Var.getLayoutParams();
        int M = nm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = ke9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = ke9Var3.getLayoutParams();
        int M2 = nm.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        tm tmVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - nm.M(1.0f);
            af9 af9Var = this.e;
            ne9 ne9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (af9Var == null || !af9Var.a) ? ne9Var.L0 : ne9Var.M0);
        }
        cn cnVar = this.b.e;
        if (cnVar != null && (tmVar = cnVar.k) != null) {
            if (this.H == 0) {
                tmVar.p0(nm.M(6.0f), 0, 0, nm.M(6.0f));
            } else {
                tmVar.o0(this.x ? nm.M(6.0f) : 0);
            }
        }
        af9 af9Var2 = this.e;
        if (af9Var2 != null && af9Var2.a && this.J != null && tuh.e(8200) && tuh.e(131072)) {
            RectF rectF = nm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            ic9 x = this.a.getImageReceiver().x();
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
    public final void e(af9 af9Var) {
        lsb lsbVar;
        ke9 ke9Var;
        tqb tqbVar;
        ?? r14;
        TLRPC.Document document;
        ne9 ne9Var = this.T;
        byte b = ne9Var.Q0;
        ke9 ke9Var2 = this.a;
        ke9 ke9Var3 = this.b;
        if (af9Var != null && af9Var.a) {
            ke9Var2.getImageReceiver().e0(new ic9(R.raw.star_reaction, nm.M(30.0f), nm.M(30.0f)));
            ke9Var3.getImageReceiver().e0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new w9b(1, apa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && af9Var != null && af9Var.f != null) {
            ke9Var2.getImageReceiver().e0(oz3.g(af9Var.f));
            ke9Var3.getImageReceiver().e0(oz3.g(af9Var.f));
            return;
        }
        af9 af9Var2 = this.e;
        if (af9Var2.b) {
            mk7 w1 = mk7.w1(ne9Var.N);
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
            ke9Var3.getImageReceiver().X(au5.b(document), "60_60_firstframe", null, null, this.r ? null : bt3.f(document, yle.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (af9Var2.f != null) {
            lsb lsbVar2 = (lsb) zz6.e0(ne9Var.N).r.get(this.e.f);
            if (lsbVar2 != null) {
                tqb f = bt3.f(lsbVar2.activate_animation, yle.g6, 0.2f, null);
                if (!tuh.e(8200) || b == 4) {
                    lsbVar = lsbVar2;
                    ke9Var = ke9Var2;
                    boolean z = false;
                    tqbVar = f;
                    if (apa.o() <= 0 || b == 4) {
                        ke9Var3.getImageReceiver().X(au5.b(lsbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : tqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        ke9Var.getImageReceiver().X(au5.b(lsbVar.appear_animation), "30_30_nolimit", null, null, tqbVar, 0L, "tgs", af9Var, 0);
                        ke9Var3.getImageReceiver().X(au5.b(lsbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : tqbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    tqbVar = f;
                    ke9Var = ke9Var2;
                    r14 = 0;
                    lsbVar = lsbVar2;
                    ke9Var2.getImageReceiver().X(au5.b(lsbVar2.appear_animation), "30_30_nolimit", null, null, tqbVar, 0L, "tgs", af9Var, 0);
                    ke9Var3.getImageReceiver().X(au5.b(lsbVar.select_animation), "60_60_pcache", null, null, this.r ? null : tqbVar, 0L, "tgs", this.e, 0);
                }
                if (ke9Var.getImageReceiver().x() != null) {
                    ke9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().X(au5.b(lsbVar.select_animation), "60_60_pcache", null, null, tqbVar, 0L, "tgs", af9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                zz6.e0(ne9Var.N);
                zz6.p1(imageReceiver, au5.b(lsbVar.around_animation), we9.a());
            }
            iv8 iv8Var = this.f;
            if (iv8Var != null) {
                iv8Var.setImageReceiver(ke9Var3.getImageReceiver());
            }
        }
    }

    public final void f(af9 af9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(af9Var);
        this.x = contains;
        if (contains != z2) {
            ke9 ke9Var = this.b;
            ke9 ke9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = ke9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                i63 i63Var = i63.h;
                duration.setInterpolator(i63Var).start();
                ke9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(i63Var).start();
            } else {
                ke9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                ke9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                ke9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                ke9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        af9 af9Var = this.e;
        if (af9Var != null) {
            String str = af9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(fj6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        me9 me9Var;
        if (this.S) {
            ne9 ne9Var = this.T;
            if (ne9Var.U == null) {
                int action = motionEvent.getAction();
                ie9 ie9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = ne9Var.Q0) != 3 && b != 4 && b != 5 && ((me9Var = ne9Var.k0) == null || me9Var.J())) {
                        nm.i3(ie9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((ne9Var.p0 == null || ne9Var.r0 > 0.8f) && ne9Var.k0 != null)) {
                    ne9Var.v0 = true;
                    if (System.currentTimeMillis() - ne9Var.w0 > 300) {
                        ne9Var.w0 = System.currentTimeMillis();
                        ne9Var.k0.B(this, this.e, ne9Var.r0 > 0.8f, false);
                    }
                }
                if (!ne9Var.v0 && ne9Var.p0 != null) {
                    ne9Var.s0 = 0.0f;
                    float f = ne9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ne9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new ce9(ne9Var, f));
                    ne9Var.U.addListener(new d78(ne9Var, b2));
                    ne9Var.U.setDuration(150L);
                    ne9Var.U.setInterpolator(i63.f);
                    ne9Var.U.start();
                }
                nm.r(ie9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
