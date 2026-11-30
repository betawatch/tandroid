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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class o69 extends FrameLayout {
    public int E;
    public boolean F;
    public m2b G;
    public final l69 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final l69 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ q69 Q;
    public final n69 a;
    public final n69 b;
    public final n69 c;
    public final ImageReceiver d;
    public e79 e;
    public fn8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o69(q69 q69Var, Context context) {
        super(context);
        this.Q = q69Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new l69(this, b2);
        this.J = 1.0f;
        this.L = new l69(this, b);
        this.P = true;
        n69 n69Var = new n69(this, context, b2);
        this.a = n69Var;
        n69 n69Var2 = new n69(this, context, b);
        this.b = n69Var2;
        n69Var.getImageReceiver().M(0);
        n69Var.getImageReceiver().v0 = false;
        n69 n69Var3 = new n69(this, context, (byte) 2);
        this.c = n69Var3;
        addView(n69Var, que.e(34, 34, 17));
        addView(n69Var3, que.e(34, 34, 17));
        addView(n69Var2, que.e(34, 34, 17));
        if (q69Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        n69Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        n69Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        n69Var2.a.M(0);
        ImageReceiver imageReceiver = n69Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        n69Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        n69 n69Var = this.b;
        vl vlVar = n69Var.e;
        ImageReceiver imageReceiver = vlVar != null ? vlVar.k : n69Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        q69 q69Var = this.Q;
        if (q69Var.y0 != null || this.O || !q69Var.H0) {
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
        gl.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new k69(this, (byte) 0));
            this.K.setDuration(150L);
            this.K.setInterpolator(t43.h);
            this.K.setStartDelay((long) (i * this.Q.c));
            this.K.start();
            this.n = true;
            return;
        }
        if (this.a.getImageReceiver().y() == null || this.a.getImageReceiver().y().t() || this.n) {
            if (this.a.getImageReceiver().y() != null && this.n && !this.a.getImageReceiver().y().l0 && !this.a.getImageReceiver().y().t()) {
                this.a.getImageReceiver().y().I(this.a.getImageReceiver().y().e[0] - 1, false, false);
            }
            this.b.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            this.b.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            return;
        }
        this.n = true;
        if (i == 0) {
            this.F = false;
            this.a.getImageReceiver().y().stop();
            this.a.getImageReceiver().y().I(0, false, false);
            this.H.run();
            return;
        }
        this.F = true;
        this.a.getImageReceiver().y().stop();
        this.a.getImageReceiver().y().I(0, false, false);
        gl.e3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        q69 q69Var = this.Q;
        n69 n69Var = this.b;
        if (z) {
            gl.r(this.H);
            n69 n69Var2 = this.a;
            if (n69Var2.getImageReceiver().y() != null && !n69Var2.getImageReceiver().y().t()) {
                n69Var2.getImageReceiver().y().stop();
                if (q69Var.k0) {
                    n69Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    n69Var2.getImageReceiver().y().I(n69Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            n69Var.setVisibility(4);
            n69Var2.setVisibility(0);
            this.w = false;
            n69Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            n69Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            n69Var.animate().cancel();
            if (q69Var.O0) {
                n69Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                n69Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                n69Var.setScaleY(0.0f);
                n69Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, e79 e79Var) {
        q69 q69Var = this.Q;
        kqb kqbVar = q69Var.l0;
        byte b = q69Var.N0;
        f(e79Var, false);
        e79 e79Var2 = this.e;
        if (e79Var2 != null && e79Var2.equals(e79Var)) {
            this.E = i;
            e(e79Var);
            return;
        }
        boolean p = pdc.h(q69Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && e79Var.d && !p);
        this.I = z;
        n69 n69Var = this.b;
        if (z && this.f == null) {
            fn8 fn8Var = new fn8(1, null, getContext());
            this.f = fn8Var;
            fn8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(n69Var.getImageReceiver());
            addView(this.f, que.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        fn8 fn8Var2 = this.f;
        if (fn8Var2 != null) {
            fn8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = e79Var;
        this.r = e79Var.a || (e79Var.f != null && ((q69Var.n() || q69Var.H0) && l96.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        e79 e79Var3 = this.e;
        boolean z2 = e79Var3.a;
        n69 n69Var2 = this.c;
        n69 n69Var3 = this.a;
        if (z2 || e79Var3.f != null) {
            e(e79Var);
            n69Var2.setAnimatedEmojiDrawable(null);
            if (n69Var3.getImageReceiver().y() != null) {
                n69Var3.getImageReceiver().y().I(0, false, false);
            }
            fn8 fn8Var3 = this.f;
            if (fn8Var3 != null) {
                fn8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            n69Var2.getImageReceiver().f();
            n69Var.getImageReceiver().f();
            vl vlVar = new vl(4, q69Var.K, this.e.g);
            vl vlVar2 = new vl(3, q69Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                vlVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                vlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = pqb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                nrb.x(this, vlVar, i2, kqbVar, mode2);
                nrb.x(this, vlVar2, i2, kqbVar, mode2);
            }
            n69Var2.setAnimatedEmojiDrawable(vlVar);
            n69Var.setAnimatedEmojiDrawable(vlVar2);
            fn8 fn8Var4 = this.f;
            if (fn8Var4 != null) {
                fn8Var4.setAnimatedEmojiDrawable(vlVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            n69Var3.setVisibility(0);
            n69Var.setVisibility(8);
        } else {
            n69Var3.setVisibility(8);
            n69Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = n69Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = n69Var.getLayoutParams();
        int M = gl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = n69Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = n69Var3.getLayoutParams();
        int M2 = gl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        ml mlVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - gl.M(1.0f);
            e79 e79Var = this.e;
            q69 q69Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (e79Var == null || !e79Var.a) ? q69Var.I0 : q69Var.J0);
        }
        vl vlVar = this.b.e;
        if (vlVar != null && (mlVar = vlVar.k) != null) {
            if (this.E == 0) {
                mlVar.r0(gl.M(6.0f), 0, 0, gl.M(6.0f));
            } else {
                mlVar.q0(this.x ? gl.M(6.0f) : 0);
            }
        }
        e79 e79Var2 = this.e;
        if (e79Var2 != null && e79Var2.a && this.G != null && l96.e(8200) && l96.e(131072)) {
            RectF rectF = gl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            j49 y = this.a.getImageReceiver().y();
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
    public final void e(e79 e79Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        n69 n69Var;
        wib wibVar;
        ?? r14;
        TLRPC.Document document;
        q69 q69Var = this.Q;
        byte b = q69Var.N0;
        n69 n69Var2 = this.a;
        n69 n69Var3 = this.b;
        if (e79Var != null && e79Var.a) {
            n69Var2.getImageReceiver().g0(new j49(R.raw.star_reaction, gl.M(30.0f), gl.M(30.0f)));
            n69Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new m2b(1, kha.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && e79Var != null && e79Var.f != null) {
            n69Var2.getImageReceiver().g0(yv3.g(e79Var.f));
            n69Var3.getImageReceiver().g0(yv3.g(e79Var.f));
            return;
        }
        e79 e79Var2 = this.e;
        if (e79Var2.b) {
            ce7 s1 = ce7.s1(q69Var.K);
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
            n69Var3.getImageReceiver().Z(io5.b(document), "60_60_firstframe", null, null, this.r ? null : vp3.f(document, pqb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (e79Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) ot6.d0(q69Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                wib f = vp3.f(tL_availableReaction2.activate_animation, pqb.m6, 0.2f, null);
                if (!l96.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    n69Var = n69Var2;
                    boolean z = false;
                    wibVar = f;
                    if (kha.o() <= 0 || b == 4) {
                        n69Var3.getImageReceiver().Z(io5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : wibVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        n69Var.getImageReceiver().Z(io5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, wibVar, 0L, "tgs", e79Var, 0);
                        n69Var3.getImageReceiver().Z(io5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : wibVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    wibVar = f;
                    n69Var = n69Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    n69Var2.getImageReceiver().Z(io5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, wibVar, 0L, "tgs", e79Var, 0);
                    n69Var3.getImageReceiver().Z(io5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : wibVar, 0L, "tgs", this.e, 0);
                }
                if (n69Var.getImageReceiver().y() != null) {
                    n69Var.getImageReceiver().y().I(r14, r14, true);
                }
                this.c.getImageReceiver().Z(io5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, wibVar, 0L, "tgs", e79Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                ot6.d0(q69Var.K);
                ot6.o1(imageReceiver, io5.b(tL_availableReaction.around_animation), a79.a());
            }
            fn8 fn8Var = this.f;
            if (fn8Var != null) {
                fn8Var.setImageReceiver(n69Var3.getImageReceiver());
            }
        }
    }

    public final void f(e79 e79Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(e79Var);
        this.x = contains;
        if (contains != z2) {
            n69 n69Var = this.b;
            n69 n69Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = n69Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                n69Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(t43Var).start();
            } else {
                n69Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                n69Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                n69Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                n69Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        e79 e79Var = this.e;
        if (e79Var != null) {
            String str = e79Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(sc6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        p69 p69Var;
        if (this.P) {
            q69 q69Var = this.Q;
            if (q69Var.R == null) {
                int action = motionEvent.getAction();
                l69 l69Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = q69Var.N0) != 3 && b != 4 && b != 5 && ((p69Var = q69Var.h0) == null || p69Var.b())) {
                        gl.e3(l69Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((q69Var.m0 == null || q69Var.o0 > 0.8f) && q69Var.h0 != null)) {
                    q69Var.s0 = true;
                    if (System.currentTimeMillis() - q69Var.t0 > 300) {
                        q69Var.t0 = System.currentTimeMillis();
                        q69Var.h0.a(this, this.e, q69Var.o0 > 0.8f, false);
                    }
                }
                if (!q69Var.s0 && q69Var.m0 != null) {
                    q69Var.p0 = 0.0f;
                    float f = q69Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    q69Var.R = ofFloat;
                    ofFloat.addUpdateListener(new e69(q69Var, f));
                    q69Var.R.addListener(new my7(q69Var, b2));
                    q69Var.R.setDuration(150L);
                    q69Var.R.setInterpolator(t43.f);
                    q69Var.R.start();
                }
                gl.r(l69Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
