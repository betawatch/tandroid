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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tc9 extends FrameLayout {
    public int H;
    public boolean I;
    public d8b J;
    public final qc9 K;
    public boolean L;
    public float M;
    public ValueAnimator N;
    public final qc9 O;
    public float P;
    public float Q;
    public boolean R;
    public boolean S;
    public final /* synthetic */ vc9 T;
    public final sc9 a;
    public final sc9 b;
    public final sc9 c;
    public final ImageReceiver d;
    public id9 e;
    public qt8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc9(vc9 vc9Var, Context context) {
        super(context);
        this.T = vc9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.K = new qc9(this, b2);
        this.M = 1.0f;
        this.O = new qc9(this, b);
        this.S = true;
        sc9 sc9Var = new sc9(this, context, b2);
        this.a = sc9Var;
        sc9 sc9Var2 = new sc9(this, context, b);
        this.b = sc9Var2;
        sc9Var.getImageReceiver().L(0);
        sc9Var.getImageReceiver().y0 = false;
        sc9 sc9Var3 = new sc9(this, context, (byte) 2);
        this.c = sc9Var3;
        addView(sc9Var, nqh.e(34, 34, 17));
        addView(sc9Var3, nqh.e(34, 34, 17));
        addView(sc9Var2, nqh.e(34, 34, 17));
        if (vc9Var.Q0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        sc9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        sc9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        sc9Var2.a.L(0);
        ImageReceiver imageReceiver = sc9Var2.a;
        imageReceiver.x0 = false;
        imageReceiver.y0 = false;
        sc9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        sc9 sc9Var = this.b;
        cn cnVar = sc9Var.e;
        ImageReceiver imageReceiver = cnVar != null ? cnVar.k : sc9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        vc9 vc9Var = this.T;
        if (vc9Var.B0 != null || this.R || !vc9Var.K0) {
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
            ofFloat.addUpdateListener(new py8(this, (byte) 14));
            this.N.setDuration(150L);
            this.N.setInterpolator(h63.h);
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
        vc9 vc9Var = this.T;
        sc9 sc9Var = this.b;
        if (z) {
            nm.r(this.K);
            sc9 sc9Var2 = this.a;
            if (sc9Var2.getImageReceiver().x() != null && !sc9Var2.getImageReceiver().x().u()) {
                sc9Var2.getImageReceiver().x().stop();
                if (vc9Var.n0) {
                    sc9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    sc9Var2.getImageReceiver().x().J(sc9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            sc9Var.setVisibility(4);
            sc9Var2.setVisibility(0);
            this.w = false;
            sc9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
            sc9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
        } else {
            sc9Var.animate().cancel();
            if (vc9Var.R0) {
                sc9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                sc9Var.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
            } else {
                sc9Var.setScaleY(0.0f);
                sc9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, id9 id9Var) {
        vc9 vc9Var = this.T;
        wie wieVar = vc9Var.o0;
        byte b = vc9Var.Q0;
        f(id9Var, false);
        id9 id9Var2 = this.e;
        if (id9Var2 != null && id9Var2.equals(id9Var)) {
            this.H = i;
            e(id9Var);
            return;
        }
        boolean p = b6f.h(vc9Var.N).p();
        boolean z = (b == 3 && !p) || (b == 5 && id9Var.d && !p);
        this.L = z;
        sc9 sc9Var = this.b;
        if (z && this.f == null) {
            qt8 qt8Var = new qt8(1, null, getContext());
            this.f = qt8Var;
            qt8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(sc9Var.getImageReceiver());
            addView(this.f, nqh.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        qt8 qt8Var2 = this.f;
        if (qt8Var2 != null) {
            qt8Var2.setVisibility(this.L ? 0 : 8);
        }
        c();
        this.e = id9Var;
        this.r = id9Var.a || (id9Var.f != null && ((vc9Var.n() || vc9Var.K0) && crh.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        id9 id9Var3 = this.e;
        boolean z2 = id9Var3.a;
        sc9 sc9Var2 = this.c;
        sc9 sc9Var3 = this.a;
        if (z2 || id9Var3.f != null) {
            e(id9Var);
            sc9Var2.setAnimatedEmojiDrawable(null);
            if (sc9Var3.getImageReceiver().x() != null) {
                sc9Var3.getImageReceiver().x().J(0, false, false);
            }
            qt8 qt8Var3 = this.f;
            if (qt8Var3 != null) {
                qt8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            sc9Var2.getImageReceiver().f();
            sc9Var.getImageReceiver().f();
            cn cnVar = new cn(4, vc9Var.N, this.e.g);
            cn cnVar2 = new cn(3, vc9Var.N, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                cnVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                cnVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = aje.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                cke.x(this, cnVar, i2, wieVar, mode2);
                cke.x(this, cnVar2, i2, wieVar, mode2);
            }
            sc9Var2.setAnimatedEmojiDrawable(cnVar);
            sc9Var.setAnimatedEmojiDrawable(cnVar2);
            qt8 qt8Var4 = this.f;
            if (qt8Var4 != null) {
                qt8Var4.setAnimatedEmojiDrawable(cnVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            sc9Var3.setVisibility(0);
            sc9Var.setVisibility(8);
        } else {
            sc9Var3.setVisibility(8);
            sc9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = sc9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = sc9Var.getLayoutParams();
        int M = nm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = sc9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = sc9Var3.getLayoutParams();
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
            id9 id9Var = this.e;
            vc9 vc9Var = this.T;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (id9Var == null || !id9Var.a) ? vc9Var.L0 : vc9Var.M0);
        }
        cn cnVar = this.b.e;
        if (cnVar != null && (tmVar = cnVar.k) != null) {
            if (this.H == 0) {
                tmVar.p0(nm.M(6.0f), 0, 0, nm.M(6.0f));
            } else {
                tmVar.o0(this.x ? nm.M(6.0f) : 0);
            }
        }
        id9 id9Var2 = this.e;
        if (id9Var2 != null && id9Var2.a && this.J != null && crh.e(8200) && crh.e(131072)) {
            RectF rectF = nm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            pa9 x = this.a.getImageReceiver().x();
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
    public final void e(id9 id9Var) {
        dqb dqbVar;
        sc9 sc9Var;
        lob lobVar;
        ?? r14;
        TLRPC.Document document;
        vc9 vc9Var = this.T;
        byte b = vc9Var.Q0;
        sc9 sc9Var2 = this.a;
        sc9 sc9Var3 = this.b;
        if (id9Var != null && id9Var.a) {
            sc9Var2.getImageReceiver().e0(new pa9(R.raw.star_reaction, nm.M(30.0f), nm.M(30.0f)));
            sc9Var3.getImageReceiver().e0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.J == null) {
                this.J = new d8b(1, fna.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && id9Var != null && id9Var.f != null) {
            sc9Var2.getImageReceiver().e0(nz3.g(id9Var.f));
            sc9Var3.getImageReceiver().e0(nz3.g(id9Var.f));
            return;
        }
        id9 id9Var2 = this.e;
        if (id9Var2.b) {
            gj7 w1 = gj7.w1(vc9Var.N);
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
            sc9Var3.getImageReceiver().X(yt5.b(document), "60_60_firstframe", null, null, this.r ? null : at3.f(document, aje.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (id9Var2.f != null) {
            dqb dqbVar2 = (dqb) sy6.e0(vc9Var.N).r.get(this.e.f);
            if (dqbVar2 != null) {
                lob f = at3.f(dqbVar2.activate_animation, aje.g6, 0.2f, null);
                if (!crh.e(8200) || b == 4) {
                    dqbVar = dqbVar2;
                    sc9Var = sc9Var2;
                    boolean z = false;
                    lobVar = f;
                    if (fna.o() <= 0 || b == 4) {
                        sc9Var3.getImageReceiver().X(yt5.b(dqbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : lobVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        sc9Var.getImageReceiver().X(yt5.b(dqbVar.appear_animation), "30_30_nolimit", null, null, lobVar, 0L, "tgs", id9Var, 0);
                        sc9Var3.getImageReceiver().X(yt5.b(dqbVar.select_animation), "60_60_firstframe", null, null, this.r ? null : lobVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    lobVar = f;
                    sc9Var = sc9Var2;
                    r14 = 0;
                    dqbVar = dqbVar2;
                    sc9Var2.getImageReceiver().X(yt5.b(dqbVar2.appear_animation), "30_30_nolimit", null, null, lobVar, 0L, "tgs", id9Var, 0);
                    sc9Var3.getImageReceiver().X(yt5.b(dqbVar.select_animation), "60_60_pcache", null, null, this.r ? null : lobVar, 0L, "tgs", this.e, 0);
                }
                if (sc9Var.getImageReceiver().x() != null) {
                    sc9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().X(yt5.b(dqbVar.select_animation), "60_60_pcache", null, null, lobVar, 0L, "tgs", id9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.y0 = r14;
                sy6.e0(vc9Var.N);
                sy6.p1(imageReceiver, yt5.b(dqbVar.around_animation), ed9.a());
            }
            qt8 qt8Var = this.f;
            if (qt8Var != null) {
                qt8Var.setImageReceiver(sc9Var3.getImageReceiver());
            }
        }
    }

    public final void f(id9 id9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.T.h0.contains(id9Var);
        this.x = contains;
        if (contains != z2) {
            sc9 sc9Var = this.b;
            sc9 sc9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = sc9Var.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                h63 h63Var = h63.h;
                duration.setInterpolator(h63Var).start();
                sc9Var2.animate().scaleX(this.M * (this.x ? 0.76f : 1.0f)).scaleY(this.M * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(h63Var).start();
            } else {
                sc9Var.setScaleX(this.M * (contains ? 0.76f : 1.0f));
                sc9Var.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
                sc9Var2.setScaleX(this.M * (this.x ? 0.76f : 1.0f));
                sc9Var2.setScaleY(this.M * (this.x ? 0.76f : 1.0f));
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
        id9 id9Var = this.e;
        if (id9Var != null) {
            String str = id9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(ki6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        uc9 uc9Var;
        if (this.S) {
            vc9 vc9Var = this.T;
            if (vc9Var.U == null) {
                int action = motionEvent.getAction();
                qc9 qc9Var = this.O;
                if (action == 0) {
                    this.R = true;
                    this.P = motionEvent.getX();
                    this.Q = motionEvent.getY();
                    if (this.h == 1.0f && !this.L && (b = vc9Var.Q0) != 3 && b != 4 && b != 5 && ((uc9Var = vc9Var.k0) == null || uc9Var.J())) {
                        nm.i3(qc9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.P - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.Q - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.R && ((vc9Var.p0 == null || vc9Var.r0 > 0.8f) && vc9Var.k0 != null)) {
                    vc9Var.v0 = true;
                    if (System.currentTimeMillis() - vc9Var.w0 > 300) {
                        vc9Var.w0 = System.currentTimeMillis();
                        vc9Var.k0.B(this, this.e, vc9Var.r0 > 0.8f, false);
                    }
                }
                if (!vc9Var.v0 && vc9Var.p0 != null) {
                    vc9Var.s0 = 0.0f;
                    float f = vc9Var.r0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    vc9Var.U = ofFloat;
                    ofFloat.addUpdateListener(new kc9(vc9Var, f));
                    vc9Var.U.addListener(new l58(vc9Var, b2));
                    vc9Var.U.setDuration(150L);
                    vc9Var.U.setInterpolator(h63.f);
                    vc9Var.U.start();
                }
                nm.r(qc9Var);
                this.R = false;
                return true;
            }
        }
        return false;
    }
}
