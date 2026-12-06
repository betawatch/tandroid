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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gb9 extends FrameLayout {
    public int E;
    public boolean F;
    public n7b G;
    public final db9 H;
    public boolean I;
    public float J;
    public ValueAnimator K;
    public final db9 L;
    public float M;
    public float N;
    public boolean O;
    public boolean P;
    public final /* synthetic */ ib9 Q;
    public final fb9 a;
    public final fb9 b;
    public final fb9 c;
    public final ImageReceiver d;
    public wb9 e;
    public yr8 f;
    public float h;
    public boolean n;
    public boolean r;
    public boolean s;
    public boolean w;
    public boolean x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb9(ib9 ib9Var, Context context) {
        super(context);
        this.Q = ib9Var;
        this.d = new ImageReceiver(null);
        this.h = 1.0f;
        byte b = 1;
        this.y = true;
        byte b2 = 0;
        this.H = new db9(this, b2);
        this.J = 1.0f;
        this.L = new db9(this, b);
        this.P = true;
        fb9 fb9Var = new fb9(this, context, b2);
        this.a = fb9Var;
        fb9 fb9Var2 = new fb9(this, context, b);
        this.b = fb9Var2;
        fb9Var.getImageReceiver().M(0);
        fb9Var.getImageReceiver().v0 = false;
        fb9 fb9Var3 = new fb9(this, context, (byte) 2);
        this.c = fb9Var3;
        addView(fb9Var, n0f.e(34, 34, 17));
        addView(fb9Var3, n0f.e(34, 34, 17));
        addView(fb9Var2, n0f.e(34, 34, 17));
        if (ib9Var.N0 == 4) {
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.setDuration(100L);
            layoutTransition.enableTransitionType(4);
            setLayoutTransition(layoutTransition);
        }
        fb9Var.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        fb9Var2.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
        fb9Var2.a.M(0);
        ImageReceiver imageReceiver = fb9Var2.a;
        imageReceiver.u0 = false;
        imageReceiver.v0 = false;
        fb9Var3.setLayerNum(ConnectionsManager.DEFAULT_DATACENTER_ID);
    }

    public final void a() {
        fb9 fb9Var = this.b;
        jm jmVar = fb9Var.e;
        ImageReceiver imageReceiver = jmVar != null ? jmVar.k : fb9Var.a;
        if (imageReceiver == null || imageReceiver.y() == null) {
            return;
        }
        ib9 ib9Var = this.Q;
        if (ib9Var.y0 != null || this.O || !ib9Var.H0) {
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
        ul.r(this.H);
        if (!this.r) {
            if (this.n) {
                return;
            }
            this.J = 0.0f;
            this.b.setScaleX(0.0f);
            this.b.setScaleY(0.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new n49(this, (byte) 8));
            this.K.setDuration(150L);
            this.K.setInterpolator(n63.h);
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
        ul.f3(this.H, i);
    }

    public final void c() {
        boolean z = this.r;
        ib9 ib9Var = this.Q;
        fb9 fb9Var = this.b;
        if (z) {
            ul.r(this.H);
            fb9 fb9Var2 = this.a;
            if (fb9Var2.getImageReceiver().y() != null && !fb9Var2.getImageReceiver().y().u()) {
                fb9Var2.getImageReceiver().y().stop();
                if (ib9Var.k0) {
                    fb9Var2.getImageReceiver().y().J(0, false, true);
                } else {
                    fb9Var2.getImageReceiver().y().J(fb9Var2.getImageReceiver().y().e[0] - 1, false, true);
                }
            }
            fb9Var.setVisibility(4);
            fb9Var2.setVisibility(0);
            this.w = false;
            fb9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
            fb9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
        } else {
            fb9Var.animate().cancel();
            if (ib9Var.O0) {
                fb9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                fb9Var.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
            } else {
                fb9Var.setScaleY(0.0f);
                fb9Var.setScaleX(0.0f);
            }
        }
        this.n = false;
    }

    public final void d(int i, wb9 wb9Var) {
        ib9 ib9Var = this.Q;
        nvb nvbVar = ib9Var.l0;
        byte b = ib9Var.N0;
        f(wb9Var, false);
        wb9 wb9Var2 = this.e;
        if (wb9Var2 != null && wb9Var2.equals(wb9Var)) {
            this.E = i;
            e(wb9Var);
            return;
        }
        boolean p = uic.h(ib9Var.K).p();
        boolean z = (b == 3 && !p) || (b == 5 && wb9Var.d && !p);
        this.I = z;
        fb9 fb9Var = this.b;
        if (z && this.f == null) {
            yr8 yr8Var = new yr8(1, null, getContext());
            this.f = yr8Var;
            yr8Var.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f.setImageReceiver(fb9Var.getImageReceiver());
            addView(this.f, n0f.d(18, 18.0f, 17, 8.0f, 8.0f, 0.0f, 0.0f));
        }
        yr8 yr8Var2 = this.f;
        if (yr8Var2 != null) {
            yr8Var2.setVisibility(this.I ? 0 : 8);
        }
        c();
        this.e = wb9Var;
        this.r = wb9Var.a || (wb9Var.f != null && ((ib9Var.n() || ib9Var.H0) && wc6.e(8200)));
        if (b == 4 || this.e.b) {
            this.r = false;
        }
        wb9 wb9Var3 = this.e;
        boolean z2 = wb9Var3.a;
        fb9 fb9Var2 = this.c;
        fb9 fb9Var3 = this.a;
        if (z2 || wb9Var3.f != null) {
            e(wb9Var);
            fb9Var2.setAnimatedEmojiDrawable(null);
            if (fb9Var3.getImageReceiver().y() != null) {
                fb9Var3.getImageReceiver().y().J(0, false, false);
            }
            yr8 yr8Var3 = this.f;
            if (yr8Var3 != null) {
                yr8Var3.setAnimatedEmojiDrawable(null);
            }
        } else {
            fb9Var2.getImageReceiver().f();
            fb9Var.getImageReceiver().f();
            jm jmVar = new jm(4, ib9Var.K, this.e.g);
            jm jmVar2 = new jm(3, ib9Var.K, this.e.g);
            if (b == 1 || b == 2 || b == 4) {
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                jmVar.setColorFilter(new PorterDuffColorFilter(-1, mode));
                jmVar2.setColorFilter(new PorterDuffColorFilter(-1, mode));
            } else {
                int i2 = svb.v6;
                PorterDuff.Mode mode2 = PorterDuff.Mode.SRC_IN;
                qwb.x(this, jmVar, i2, nvbVar, mode2);
                qwb.x(this, jmVar2, i2, nvbVar, mode2);
            }
            fb9Var2.setAnimatedEmojiDrawable(jmVar);
            fb9Var.setAnimatedEmojiDrawable(jmVar2);
            yr8 yr8Var4 = this.f;
            if (yr8Var4 != null) {
                yr8Var4.setAnimatedEmojiDrawable(jmVar2);
            }
        }
        setFocusable(true);
        boolean z3 = this.r;
        this.s = z3;
        if (z3) {
            this.w = false;
            fb9Var3.setVisibility(0);
            fb9Var.setVisibility(8);
        } else {
            fb9Var3.setVisibility(8);
            fb9Var.setVisibility(0);
            this.w = true;
        }
        ViewGroup.LayoutParams layoutParams = fb9Var.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = fb9Var.getLayoutParams();
        int M = ul.M(34.0f);
        layoutParams2.height = M;
        layoutParams.width = M;
        ViewGroup.LayoutParams layoutParams3 = fb9Var3.getLayoutParams();
        ViewGroup.LayoutParams layoutParams4 = fb9Var3.getLayoutParams();
        int M2 = ul.M(34.0f);
        layoutParams4.height = M2;
        layoutParams3.width = M2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i;
        am amVar;
        if (this.x && this.y) {
            float measuredWidth = getMeasuredWidth() >> 1;
            float measuredHeight = getMeasuredHeight() >> 1;
            float measuredWidth2 = (getMeasuredWidth() >> 1) - ul.M(1.0f);
            wb9 wb9Var = this.e;
            ib9 ib9Var = this.Q;
            canvas.drawCircle(measuredWidth, measuredHeight, measuredWidth2, (wb9Var == null || !wb9Var.a) ? ib9Var.I0 : ib9Var.J0);
        }
        jm jmVar = this.b.e;
        if (jmVar != null && (amVar = jmVar.k) != null) {
            if (this.E == 0) {
                amVar.r0(ul.M(6.0f), 0, 0, ul.M(6.0f));
            } else {
                amVar.q0(this.x ? ul.M(6.0f) : 0);
            }
        }
        wb9 wb9Var2 = this.e;
        if (wb9Var2 != null && wb9Var2.a && this.G != null && wc6.e(8200) && wc6.e(131072)) {
            RectF rectF = ul.P;
            float height = ((int) (getHeight() * 0.7f)) / 2.0f;
            rectF.set((getWidth() / 2.0f) - height, (getHeight() / 2.0f) - height, (getWidth() / 2.0f) + height, (getHeight() / 2.0f) + height);
            d99 y = this.a.getImageReceiver().y();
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
    public final void e(wb9 wb9Var) {
        TLRPC.TL_availableReaction tL_availableReaction;
        fb9 fb9Var;
        xnb xnbVar;
        ?? r14;
        TLRPC.Document document;
        ib9 ib9Var = this.Q;
        byte b = ib9Var.N0;
        fb9 fb9Var2 = this.a;
        fb9 fb9Var3 = this.b;
        if (wb9Var != null && wb9Var.a) {
            fb9Var2.getImageReceiver().g0(new d99(R.raw.star_reaction, ul.M(30.0f), ul.M(30.0f)));
            fb9Var3.getImageReceiver().g0(getContext().getResources().getDrawable(R.drawable.star_reaction));
            if (this.G == null) {
                this.G = new n7b(1, fma.o() == 2 ? 45 : 18);
                return;
            }
            return;
        }
        if (b == 4 && wb9Var != null && wb9Var.f != null) {
            fb9Var2.getImageReceiver().g0(yx3.g(wb9Var.f));
            fb9Var3.getImageReceiver().g0(yx3.g(wb9Var.f));
            return;
        }
        wb9 wb9Var2 = this.e;
        if (wb9Var2.b) {
            qh7 s1 = qh7.s1(ib9Var.K);
            long j = this.e.g;
            if (s1.b5 != null) {
                for (int i = 0; i < s1.b5.documents.size(); i++) {
                    if (s1.b5.documents.get(i).id == j) {
                        document = s1.b5.documents.get(i);
                        break;
                    }
                }
            }
            document = null;
            fb9Var3.getImageReceiver().Z(sr5.b(document), "60_60_firstframe", null, null, this.r ? null : sr3.f(document, svb.m6, 0.2f, null), 0L, "tgs", this.e, 0);
            return;
        }
        if (wb9Var2.f != null) {
            TLRPC.TL_availableReaction tL_availableReaction2 = (TLRPC.TL_availableReaction) yw6.d0(ib9Var.K).r.get(this.e.f);
            if (tL_availableReaction2 != null) {
                xnb f = sr3.f(tL_availableReaction2.activate_animation, svb.m6, 0.2f, null);
                if (!wc6.e(8200) || b == 4) {
                    tL_availableReaction = tL_availableReaction2;
                    fb9Var = fb9Var2;
                    boolean z = false;
                    xnbVar = f;
                    if (fma.o() <= 0 || b == 4) {
                        fb9Var3.getImageReceiver().Z(sr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : xnbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    } else {
                        fb9Var.getImageReceiver().Z(sr5.b(tL_availableReaction.appear_animation), "30_30_nolimit", null, null, xnbVar, 0L, "tgs", wb9Var, 0);
                        fb9Var3.getImageReceiver().Z(sr5.b(tL_availableReaction.select_animation), "60_60_firstframe", null, null, this.r ? null : xnbVar, 0L, "tgs", this.e, 0);
                        r14 = z;
                    }
                } else {
                    xnbVar = f;
                    fb9Var = fb9Var2;
                    r14 = 0;
                    tL_availableReaction = tL_availableReaction2;
                    fb9Var2.getImageReceiver().Z(sr5.b(tL_availableReaction2.appear_animation), "30_30_nolimit", null, null, xnbVar, 0L, "tgs", wb9Var, 0);
                    fb9Var3.getImageReceiver().Z(sr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, this.r ? null : xnbVar, 0L, "tgs", this.e, 0);
                }
                if (fb9Var.getImageReceiver().y() != null) {
                    fb9Var.getImageReceiver().y().J(r14, r14, true);
                }
                this.c.getImageReceiver().Z(sr5.b(tL_availableReaction.select_animation), "60_60_pcache", null, null, xnbVar, 0L, "tgs", wb9Var, 0);
                ImageReceiver imageReceiver = this.d;
                imageReceiver.v0 = r14;
                yw6.d0(ib9Var.K);
                yw6.o1(imageReceiver, sr5.b(tL_availableReaction.around_animation), sb9.a());
            }
            yr8 yr8Var = this.f;
            if (yr8Var != null) {
                yr8Var.setImageReceiver(fb9Var3.getImageReceiver());
            }
        }
    }

    public final void f(wb9 wb9Var, boolean z) {
        boolean z2 = this.x;
        boolean contains = this.Q.e0.contains(wb9Var);
        this.x = contains;
        if (contains != z2) {
            fb9 fb9Var = this.b;
            fb9 fb9Var2 = this.a;
            if (z) {
                ViewPropertyAnimator duration = fb9Var.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L);
                n63 n63Var = n63.h;
                duration.setInterpolator(n63Var).start();
                fb9Var2.animate().scaleX(this.J * (this.x ? 0.76f : 1.0f)).scaleY(this.J * (this.x ? 0.76f : 1.0f)).setDuration(240L).setInterpolator(n63Var).start();
            } else {
                fb9Var.setScaleX(this.J * (contains ? 0.76f : 1.0f));
                fb9Var.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
                fb9Var2.setScaleX(this.J * (this.x ? 0.76f : 1.0f));
                fb9Var2.setScaleY(this.J * (this.x ? 0.76f : 1.0f));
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
        wb9 wb9Var = this.e;
        if (wb9Var != null) {
            String str = wb9Var.f;
            if (str != null) {
                accessibilityNodeInfo.setText(str);
                accessibilityNodeInfo.setEnabled(true);
            } else {
                accessibilityNodeInfo.setText(fg6.M0(2131754886, null));
                accessibilityNodeInfo.setEnabled(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        byte b;
        hb9 hb9Var;
        if (this.P) {
            ib9 ib9Var = this.Q;
            if (ib9Var.R == null) {
                int action = motionEvent.getAction();
                db9 db9Var = this.L;
                if (action == 0) {
                    this.O = true;
                    this.M = motionEvent.getX();
                    this.N = motionEvent.getY();
                    if (this.h == 1.0f && !this.I && (b = ib9Var.N0) != 3 && b != 4 && b != 5 && ((hb9Var = ib9Var.h0) == null || hb9Var.r())) {
                        ul.f3(db9Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
                float scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2.0f;
                byte b2 = 2;
                if ((motionEvent.getAction() != 2 || (Math.abs(this.M - motionEvent.getX()) <= scaledTouchSlop && Math.abs(this.N - motionEvent.getY()) <= scaledTouchSlop)) && motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return true;
                }
                if (motionEvent.getAction() == 1 && this.O && ((ib9Var.m0 == null || ib9Var.o0 > 0.8f) && ib9Var.h0 != null)) {
                    ib9Var.s0 = true;
                    if (System.currentTimeMillis() - ib9Var.t0 > 300) {
                        ib9Var.t0 = System.currentTimeMillis();
                        ib9Var.h0.p(this, this.e, ib9Var.o0 > 0.8f, false);
                    }
                }
                if (!ib9Var.s0 && ib9Var.m0 != null) {
                    ib9Var.p0 = 0.0f;
                    float f = ib9Var.o0;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ib9Var.R = ofFloat;
                    ofFloat.addUpdateListener(new xa9(ib9Var, f));
                    ib9Var.R.addListener(new c38(ib9Var, b2));
                    ib9Var.R.setDuration(150L);
                    ib9Var.R.setInterpolator(n63.f);
                    ib9Var.R.start();
                }
                ul.r(db9Var);
                this.O = false;
                return true;
            }
        }
        return false;
    }
}
