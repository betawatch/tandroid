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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u79 extends FrameLayout {
    public int E;
    public boolean F;
    public s3b G;
    public final r79 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final r79 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ w79 Q;
    public final t79 a;
    public final t79 b;
    public final t79 c;
    public final ImageReceiver d;
    public k89 e;
    public no8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u79(w79 w79Var, Context context) {
        super(context);
        this.Q = w79Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new r79(this, b2);
        this.J = 1.0f;
        this.L = new r79(this, b);
        this.P = true;
        t79 t79Var = new t79(this, context, b2);
        this.a = t79Var;
        t79 t79Var2 = new t79(this, context, b);
        this.b = t79Var2;
        t79Var.getImageReceiver().M(0);
        t79Var.getImageReceiver().v0 = false;
        t79 t79Var3 = new t79(this, context, (byte) 2);
        this.c = t79Var3;
        addView(t79Var, rwe.e(34, 34, 17));
        addView(t79Var3, rwe.e(34, 34, 17));
        addView(t79Var2, rwe.e(34, 34, 17));
        if (w79Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        t79Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        t79Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        t79Var2.a.M(0);
        ImageReceiver imageReceiver = t79Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        t79Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        t79 t79Var = this.b;
        wl wlVar = t79Var.e;
        ImageReceiver imageReceiver = wlVar != null ? wlVar.k : t79Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        w79 w79Var = this.Q;
        if (w79Var.y0 != null || this.O || !w79Var.H0) {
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
        hl.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new q79(this, (byte) 0));
            this.K.setDuration(150L);
            this.K.setInterpolator(v43.h);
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
        hl.e3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        w79 w79Var = this.Q;
        t79 t79Var = this.b;
        if (z) {
            hl.r(this.H);
            t79 t79Var2 = this.a;
            if (t79Var2.getImageReceiver().y() != null && !t79Var2.getImageReceiver().y().t()) {
                t79Var2.getImageReceiver().y().stop();
                if (w79Var.k0) {
                    t79Var2.getImageReceiver().y().I(0, false, true);
                } else {
                    t79Var2.getImageReceiver().y().I(t79Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            t79Var.setVisibility(4);
            t79Var2.setVisibility(0);
            this.w = false;
            t79Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            t79Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            t79Var.animate().cancel();
            if (w79Var.O0) {
                t79Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                t79Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                t79Var.setScaleY(0.0f);
                t79Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, k89 k89Var) {
        w79 w79Var = this.Q;
        trb trbVar = w79Var.l0;
        byte b = w79Var.N0;
        f(k89Var, false);
        k89 k89Var2 = this.e;
        if (k89Var2 != null && k89Var2.equals(k89Var)) {
            this.E = i;
            e(k89Var);
            return;
        }
        boolean p = wec.h(w79Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && k89Var.d && !p);
        this.I = z;
        t79 t79Var = this.b;
        if (z && this.f == null) {
            no8 no8Var = new no8(1, null, getContext());
            this.f = no8Var;
            no8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(t79Var.getImageReceiver());
            addView(this.f, rwe.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        no8 no8Var2 = this.f;
        if (no8Var2 != null) {
            no8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = k89Var;
        this.r = k89Var.a || (k89Var.f != null && ((w79Var.n() || w79Var.H0) && oa6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        k89 k89Var3 = this.e;
        boolean z2 = k89Var3.a;
        t79 t79Var2 = this.c;
        t79 t79Var3 = this.a;
        if (z2 || k89Var3.f != null) {
            e(k89Var);
            t79Var2.setAnimatedEmojiDrawable(null);
            if (t79Var3.getImageReceiver().y() != null) {
                t79Var3.getImageReceiver().y().I(0, false, false);
            }
            no8 no8Var3 = this.f;
            if (no8Var3 != null) {
                no8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            t79Var2.getImageReceiver().f();
            t79Var.getImageReceiver().f();
            wl wlVar = new wl(4, w79Var.K, this.e.g);
            wl wlVar2 = new wl(3, w79Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                wlVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                wlVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = xrb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                vsb.x(this, wlVar, i2, trbVar, mode2);
                vsb.x(this, wlVar2, i2, trbVar, mode2);
            }
            t79Var2.setAnimatedEmojiDrawable(wlVar);
            t79Var.setAnimatedEmojiDrawable(wlVar2);
            no8 no8Var4 = this.f;
            if (no8Var4 != null) {
                no8Var4.setAnimatedEmojiDrawable(wlVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            t79Var3.setVisibility(0);
            t79Var.setVisibility(8);
        } else {
            t79Var3.setVisibility(8);
            t79Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = t79Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = t79Var.getLayoutParams();
        int M = hl.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = t79Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = t79Var3.getLayoutParams();
        int M2 = hl.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        nl nlVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - hl.M(1.0f);
            k89 k89Var = this.e;
            w79 w79Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (k89Var == null || !k89Var.a) ? w79Var.I0 : w79Var.J0);
        }
        wl wlVar = this.b.e;
        if (wlVar != null && (nlVar = wlVar.k) != null) {
            if (this.E == 0) {
                nlVar.r0(hl.M(6.0f), 0, 0, hl.M(6.0f));
            } else {
                nlVar.q0(this.x ? hl.M(6.0f) : 0);
            }
        }
        k89 k89Var2 = this.e;
        if (k89Var2 != null && k89Var2.a && this.G != null && oa6.e(8200) && oa6.e(131072)) {
            RectF rectF = hl.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            p59 y = this.a.getImageReceiver().y();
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
    public final void e(k89 k89Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        t79 t79Var;
        dkb dkbVar;
        ?? r14;
        TLRPC.Document document;
        w79 w79Var = this.Q;
        byte b = w79Var.N0;
        t79 t79Var2 = this.a;
        t79 t79Var3 = this.b;
        if (k89Var != null && k89Var.a) {
            t79Var2.getImageReceiver().g0(new p59(R.raw.star_reaction, hl.M(30.0f), hl.M(30.0f)));
            t79Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new s3b(1, qia.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && k89Var != null && k89Var.f != null) {
            t79Var2.getImageReceiver().g0(bw3.g(k89Var.f));
            t79Var3.getImageReceiver().g0(bw3.g(k89Var.f));
            return;
        }
        k89 k89Var2 = this.e;
        if (k89Var2.b) {
            ef7 s1 = ef7.s1(w79Var.K);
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
            t79Var3.getImageReceiver().Z(mp5.b(document), "60_60_firstframe", null, null, this.r ? null : yp3.f(document, xrb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (k89Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) qu6.d0(w79Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                dkb f = yp3.f(tL_availableReaction2.activate_animation, xrb.m6, 0.2f, null);
                if (!oa6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    t79Var = t79Var2;
                    boolean z = false;
                    dkbVar = f;
                    if (qia.o() <= 0 || b == 4) {
                        t79Var3.getImageReceiver().Z(mp5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : dkbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        t79Var.getImageReceiver().Z(mp5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, dkbVar, 0L, "tgs", k89Var, 0);
                        t79Var3.getImageReceiver().Z(mp5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : dkbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    dkbVar = f;
                    t79Var = t79Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    t79Var2.getImageReceiver().Z(mp5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, dkbVar, 0L, "tgs", k89Var, 0);
                    t79Var3.getImageReceiver().Z(mp5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : dkbVar, 0L, "tgs", this.e, 0);
                }
                if (t79Var.getImageReceiver().y() != null) {
                    t79Var.getImageReceiver().y().I(r14, r14, true);
                }
                this.c.getImageReceiver().Z(mp5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, dkbVar, 0L, "tgs", k89Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                qu6.d0(w79Var.K);
                qu6.o1(imageReceiver, mp5.b(tL_availableReaction.around_animation), g89.a());
            }
            no8 no8Var = this.f;
            if (no8Var != null) {
                no8Var.setImageReceiver(t79Var3.getImageReceiver());
            }
        }
    }

    public final void f(k89 k89Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(k89Var);
        this.x = contains;
        if (contains != z2) {
            t79 t79Var = this.b;
            t79 t79Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = t79Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                v43 v43Var = v43.h;
                duration.setInterpolator(v43Var).start();
                t79Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(v43Var).start();
            } else {
                t79Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                t79Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                t79Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                t79Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        k89 k89Var = this.e;
        if (k89Var != null) {
            String str = k89Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(xd6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        v79 v79Var;
        if (this.P) {
            w79 w79Var = this.Q;
            if (w79Var.R == null) {
                int action = motionEvent.getAction();
                r79 r79Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = w79Var.N0) != 3 && b != 4 && b != 5 && ((v79Var = w79Var.h0) == null || v79Var.b())) {
                        hl.e3(r79Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((w79Var.m0 == null || w79Var.o0 > 0.8f) && w79Var.h0 != null)) {
                    w79Var.s0 = true;
                    if (System.currentTimeMillis() - w79Var.t0 > 300) {
                        w79Var.t0 = System.currentTimeMillis();
                        w79Var.h0.a(this, this.e, w79Var.o0 > 0.8f, false);
                    }
                }
                if (!w79Var.s0 && w79Var.m0 != null) {
                    w79Var.p0 = 0.0f;
                    float f = w79Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    w79Var.R = ofFloat;
                    ofFloat.addUpdateListener(new k79(w79Var, f));
                    w79Var.R.addListener(new tz7(w79Var, b2));
                    w79Var.R.setDuration(150L);
                    w79Var.R.setInterpolator(v43.f);
                    w79Var.R.start();
                }
                hl.r(r79Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
