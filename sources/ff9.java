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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ff9 extends FrameLayout {
    public int E;
    public boolean F;
    public qbb G;
    public final cf9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final cf9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ hf9 Q;
    public final ef9 a;
    public final ef9 b;
    public final ef9 c;
    public final ImageReceiver d;
    public vf9 e;
    public qv8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff9(hf9 hf9Var, Context context) {
        super(context);
        this.Q = hf9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new cf9(this, b2);
        this.J = 1.0f;
        this.L = new cf9(this, b);
        this.P = true;
        ef9 ef9Var = new ef9(this, context, b2);
        this.a = ef9Var;
        ef9 ef9Var2 = new ef9(this, context, b);
        this.b = ef9Var2;
        ef9Var.getImageReceiver().L(0);
        ef9Var.getImageReceiver().v0 = false;
        ef9 ef9Var3 = new ef9(this, context, (byte) 2);
        this.c = ef9Var3;
        addView(ef9Var, o6f.e(34, 34, 17));
        addView(ef9Var3, o6f.e(34, 34, 17));
        addView(ef9Var2, o6f.e(34, 34, 17));
        if (hf9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        ef9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ef9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ef9Var2.a.L(0);
        ImageReceiver imageReceiver = ef9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        ef9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        ef9 ef9Var = this.b;
        qm qmVar = ef9Var.e;
        ImageReceiver imageReceiver = qmVar != null ? qmVar.k : ef9Var.a;
        if (imageReceiver == null || imageReceiver.x() == null) {
            return;
        }
        hf9 hf9Var = this.Q;
        if (hf9Var.y0 != null || this.O || !hf9Var.H0) {
            imageReceiver.x().start();
        } else if (imageReceiver.x().b0 <= 2) {
            imageReceiver.x().stop();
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
            ofFloat.addUpdateListener(new s39(this, (byte) 11));
            this.K.setDuration(150L);
            this.K.setInterpolator(a73.h);
            this.K.setStartDelay((long) (i * this.Q.c));
            this.K.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().x() == null || this.a.getImageReceiver().x().u() || this.n) {
            if (this.a.getImageReceiver().x() != null && this.n && !this.a.getImageReceiver().x().j0 && !this.a.getImageReceiver().x().u()) {
                this.a.getImageReceiver().x().J(this.a.getImageReceiver().x().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.F = false;
            this.a.getImageReceiver().x().stop();
            this.a.getImageReceiver().x().J(0, false, false);
            this.H.run();
            return;
        }
        this.F = true;
        this.a.getImageReceiver().x().stop();
        this.a.getImageReceiver().x().J(0, false, false);
        bm.h3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        hf9 hf9Var = this.Q;
        ef9 ef9Var = this.b;
        if (z) {
            bm.r(this.H);
            ef9 ef9Var2 = this.a;
            if (ef9Var2.getImageReceiver().x() != null && !ef9Var2.getImageReceiver().x().u()) {
                ef9Var2.getImageReceiver().x().stop();
                if (hf9Var.k0) {
                    ef9Var2.getImageReceiver().x().J(0, false, true);
                } else {
                    ef9Var2.getImageReceiver().x().J(ef9Var2.getImageReceiver().x().e[0] - 1, false, true);
                }
            }
            ef9Var.setVisibility(4);
            ef9Var2.setVisibility(0);
            this.w = false;
            ef9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            ef9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            ef9Var.animate().cancel();
            if (hf9Var.O0) {
                ef9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                ef9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                ef9Var.setScaleY(0.0f);
                ef9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, vf9 vf9Var) {
        hf9 hf9Var = this.Q;
        k0c k0cVar = hf9Var.l0;
        byte b = hf9Var.N0;
        f(vf9Var, false);
        vf9 vf9Var2 = this.e;
        if (vf9Var2 != null && vf9Var2.equals(vf9Var)) {
            this.E = i;
            e(vf9Var);
            return;
        }
        boolean p = znc.h(hf9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && vf9Var.d && !p);
        this.I = z;
        ef9 ef9Var = this.b;
        if (z && this.f == null) {
            qv8 qv8Var = new qv8(1, null, getContext());
            this.f = qv8Var;
            qv8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(ef9Var.getImageReceiver());
            addView(this.f, o6f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        qv8 qv8Var2 = this.f;
        if (qv8Var2 != null) {
            qv8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = vf9Var;
        this.r = vf9Var.a || (vf9Var.f != null && ((hf9Var.n() || hf9Var.H0) && nf6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        vf9 vf9Var3 = this.e;
        boolean z2 = vf9Var3.a;
        ef9 ef9Var2 = this.c;
        ef9 ef9Var3 = this.a;
        if (z2 || vf9Var3.f != null) {
            e(vf9Var);
            ef9Var2.setAnimatedEmojiDrawable(null);
            if (ef9Var3.getImageReceiver().x() != null) {
                ef9Var3.getImageReceiver().x().J(0, false, false);
            }
            qv8 qv8Var3 = this.f;
            if (qv8Var3 != null) {
                qv8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            ef9Var2.getImageReceiver().f();
            ef9Var.getImageReceiver().f();
            qm qmVar = new qm(4, hf9Var.K, this.e.g);
            qm qmVar2 = new qm(3, hf9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                qmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                qmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = p0c.p6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                r1c.x(this, qmVar, i2, k0cVar, mode2);
                r1c.x(this, qmVar2, i2, k0cVar, mode2);
            }
            ef9Var2.setAnimatedEmojiDrawable(qmVar);
            ef9Var.setAnimatedEmojiDrawable(qmVar2);
            qv8 qv8Var4 = this.f;
            if (qv8Var4 != null) {
                qv8Var4.setAnimatedEmojiDrawable(qmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            ef9Var3.setVisibility(0);
            ef9Var.setVisibility(8);
        } else {
            ef9Var3.setVisibility(8);
            ef9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = ef9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ef9Var.getLayoutParams();
        int M = bm.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = ef9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = ef9Var3.getLayoutParams();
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
            vf9 vf9Var = this.e;
            hf9 hf9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (vf9Var == null || !vf9Var.a) ? hf9Var.I0 : hf9Var.J0);
        }
        qm qmVar = this.b.e;
        if (qmVar != null && (hmVar = qmVar.k) != null) {
            if (this.E == 0) {
                hmVar.p0(bm.M(6.0f), 0, 0, bm.M(6.0f));
            } else {
                hmVar.o0(this.x ? bm.M(6.0f) : 0);
            }
        }
        vf9 vf9Var2 = this.e;
        if (vf9Var2 != null && vf9Var2.a && this.G != null && nf6.e(8200) && nf6.e(131072)) {
            RectF rectF = bm.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            cd9 x = this.a.getImageReceiver().x();
            this.G.j = (int) (r2.b.size() * ((x == null || (i = x.b0) <= 30) ? 0.0f : Utilities.l((i - 30) / 30.0f)));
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
    public final void e(vf9 vf9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        ef9 ef9Var;
        tsb tsbVar;
        ?? r14;
        TLRPC.Document document;
        hf9 hf9Var = this.Q;
        byte b = hf9Var.N0;
        ef9 ef9Var2 = this.a;
        ef9 ef9Var3 = this.b;
        if (vf9Var != null && vf9Var.a) {
            ef9Var2.getImageReceiver().e0(new cd9(R.raw.star_reaction, bm.M(30.0f), bm.M(30.0f)));
            ef9Var3.getImageReceiver().e0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new qbb(1, hqa.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && vf9Var != null && vf9Var.f != null) {
            ef9Var2.getImageReceiver().e0(sy3.g(vf9Var.f));
            ef9Var3.getImageReceiver().e0(sy3.g(vf9Var.f));
            return;
        }
        vf9 vf9Var2 = this.e;
        if (vf9Var2.b) {
            pk7 u1 = pk7.u1(hf9Var.K);
            long j = this.e.g;
            if (u1.b5 != null) {
                for (int i = 0; i < u1.b5.documents.size(); i++) {
                    if (u1.b5.documents.get(i).id == j) {
                        document = u1.b5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            ef9Var3.getImageReceiver().X(gu5.b(document), "60_60_firstframe", null, null, this.r ? null : os3.f(document, p0c.g6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (vf9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) uz6.e0(hf9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                tsb f = os3.f(tL_availableReaction2.activate_animation, p0c.g6, 0.2f, null);
                if (!nf6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    ef9Var = ef9Var2;
                    boolean z = false;
                    tsbVar = f;
                    if (hqa.o() <= 0 || b == 4) {
                        ef9Var3.getImageReceiver().X(gu5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : tsbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        ef9Var.getImageReceiver().X(gu5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, tsbVar, 0L, "tgs", vf9Var, 0);
                        ef9Var3.getImageReceiver().X(gu5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : tsbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    tsbVar = f;
                    ef9Var = ef9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    ef9Var2.getImageReceiver().X(gu5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, tsbVar, 0L, "tgs", vf9Var, 0);
                    ef9Var3.getImageReceiver().X(gu5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : tsbVar, 0L, "tgs", this.e, 0);
                }
                if (ef9Var.getImageReceiver().x() != null) {
                    ef9Var.getImageReceiver().x().J(r14, r14, true);
                }
                this.c.getImageReceiver().X(gu5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, tsbVar, 0L, "tgs", vf9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                uz6.e0(hf9Var.K);
                uz6.p1(imageReceiver, gu5.b(tL_availableReaction.around_animation), rf9.a());
            }
            qv8 qv8Var = this.f;
            if (qv8Var != null) {
                qv8Var.setImageReceiver(ef9Var3.getImageReceiver());
            }
        }
    }

    public final void f(vf9 vf9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(vf9Var);
        this.x = contains;
        if (contains != z2) {
            ef9 ef9Var = this.b;
            ef9 ef9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = ef9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                a73 a73Var = a73.h;
                duration.setInterpolator(a73Var).start();
                ef9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(a73Var).start();
            } else {
                ef9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                ef9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                ef9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                ef9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        vf9 vf9Var = this.e;
        if (vf9Var != null) {
            String str = vf9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(wi6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        gf9 gf9Var;
        if (this.P) {
            hf9 hf9Var = this.Q;
            if (hf9Var.R == null) {
                int action = motionEvent.getAction();
                cf9 cf9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = hf9Var.N0) != 3 && b != 4 && b != 5 && ((gf9Var = hf9Var.h0) == null || gf9Var.c())) {
                        bm.h3(cf9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((hf9Var.m0 == null || hf9Var.o0 > 0.8f) && hf9Var.h0 != null)) {
                    hf9Var.s0 = true;
                    if (System.currentTimeMillis() - hf9Var.t0 > 300) {
                        hf9Var.t0 = System.currentTimeMillis();
                        hf9Var.h0.b(this, this.e, hf9Var.o0 > 0.8f, false);
                    }
                }
                if (!hf9Var.s0 && hf9Var.m0 != null) {
                    hf9Var.p0 = 0.0f;
                    float f = hf9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hf9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new we9(hf9Var, f));
                    hf9Var.R.addListener(new x68(hf9Var, b2));
                    hf9Var.R.setDuration(150L);
                    hf9Var.R.setInterpolator(a73.f);
                    hf9Var.R.start();
                }
                bm.r(cf9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
