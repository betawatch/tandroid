// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class asf {
    public final v22 a;
    public final ViewGroup b;
    public final View c;
    public final hpf d;
    public final cof e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final yrf h;
    public final hpf i;
    public final prf j = new prf();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public oxe p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final xrf u;

    /* JADX WARN: Type inference failed for: r1v3, types: [xrf] */
    public asf(ViewGroup viewGroup, View view, hpf hpfVar, cof cofVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, v22 v22Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        final byte b = 0;
        this.u = new Runnable(this) { // from class: xrf
            public final /* synthetic */ asf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oxe oxeVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b2 = b;
                asf asfVar = this.b;
                switch (b2) {
                    case 0:
                        hpf hpfVar2 = asfVar.d;
                        ViewGroup viewGroup2 = asfVar.b;
                        AnimatorSet animatorSet2 = asfVar.m;
                        hpf hpfVar3 = asfVar.i;
                        RectF rectF = asfVar.o;
                        RectF rectF2 = asfVar.n;
                        if (!asfVar.s && !asfVar.r) {
                            asfVar.e();
                            asfVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            cof cofVar2 = asfVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = asfVar.f;
                            t4f t4fVar = cofVar2.C0[0];
                            oxe oxeVar2 = null;
                            if (t4fVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < t4fVar.getChildCount()) {
                                        View childAt = t4fVar.getChildAt(i);
                                        if ((childAt instanceof oxe) && (wallettransaction2 = (oxeVar = (oxe) childAt).c0) != null && mxe.j(wallettransaction2, wallettransaction3)) {
                                            oxeVar2 = oxeVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (oxeVar2 != null && oxeVar2.getWidth() > 0) {
                                oxe oxeVar3 = asfVar.p;
                                if (oxeVar3 != oxeVar2) {
                                    if (oxeVar3 != null) {
                                        oxeVar3.f(false);
                                    }
                                    asfVar.p = oxeVar2;
                                    oxeVar2.f(true);
                                }
                                hpf pendingDiamond = asfVar.p.getPendingDiamond();
                                if (asfVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !asfVar.p.isLayoutRequested()) {
                                    rectF.set(asfVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        asfVar.r = true;
                                        hpfVar3.c(hpfVar2);
                                        hpfVar3.setAlpha(1.0f);
                                        hpfVar2.setAlpha(0.0f);
                                        asfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - asfVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                asfVar.h.postOnAnimation(asfVar.u);
                                break;
                            } else {
                                asfVar.r = true;
                                hpfVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        asfVar.q = true;
                        break;
                }
            }
        };
        this.a = v22Var;
        this.b = viewGroup;
        this.c = view;
        this.d = hpfVar;
        this.l = hpfVar.getAlpha();
        this.e = cofVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(hpfVar, viewGroup);
        this.n = a;
        yrf yrfVar = new yrf(this, viewGroup.getContext());
        this.h = yrfVar;
        yrfVar.setClipChildren(false);
        yrfVar.setClipToPadding(false);
        final byte b2 = 1;
        yrfVar.setClickable(true);
        hpf hpfVar2 = new hpf(60, viewGroup.getContext(), true);
        this.i = hpfVar2;
        hpfVar2.setContinuousRotation(540.0f);
        hpfVar2.c(hpfVar);
        hpfVar2.setAlpha(0.0f);
        yrfVar.addView(hpfVar2, nqh.e(60, 60, 51));
        viewGroup.addView(yrfVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        hpfVar2.l(new Runnable(this) { // from class: xrf
            public final /* synthetic */ asf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                oxe oxeVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b22 = b2;
                asf asfVar = this.b;
                switch (b22) {
                    case 0:
                        hpf hpfVar22 = asfVar.d;
                        ViewGroup viewGroup2 = asfVar.b;
                        AnimatorSet animatorSet2 = asfVar.m;
                        hpf hpfVar3 = asfVar.i;
                        RectF rectF = asfVar.o;
                        RectF rectF2 = asfVar.n;
                        if (!asfVar.s && !asfVar.r) {
                            asfVar.e();
                            asfVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            cof cofVar2 = asfVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = asfVar.f;
                            t4f t4fVar = cofVar2.C0[0];
                            oxe oxeVar2 = null;
                            if (t4fVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < t4fVar.getChildCount()) {
                                        View childAt = t4fVar.getChildAt(i);
                                        if ((childAt instanceof oxe) && (wallettransaction2 = (oxeVar = (oxe) childAt).c0) != null && mxe.j(wallettransaction2, wallettransaction3)) {
                                            oxeVar2 = oxeVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (oxeVar2 != null && oxeVar2.getWidth() > 0) {
                                oxe oxeVar3 = asfVar.p;
                                if (oxeVar3 != oxeVar2) {
                                    if (oxeVar3 != null) {
                                        oxeVar3.f(false);
                                    }
                                    asfVar.p = oxeVar2;
                                    oxeVar2.f(true);
                                }
                                hpf pendingDiamond = asfVar.p.getPendingDiamond();
                                if (asfVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !asfVar.p.isLayoutRequested()) {
                                    rectF.set(asfVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        asfVar.r = true;
                                        hpfVar3.c(hpfVar22);
                                        hpfVar3.setAlpha(1.0f);
                                        hpfVar22.setAlpha(0.0f);
                                        asfVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - asfVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                asfVar.h.postOnAnimation(asfVar.u);
                                break;
                            } else {
                                asfVar.r = true;
                                hpfVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        asfVar.q = true;
                        break;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new spf(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new zrf(this, v22Var, hpfVar));
        cofVar.h1();
        cofVar.q1(false);
        xa xaVar = cofVar.a;
        if (xaVar != null) {
            xaVar.I0();
            cofVar.a.i3.g1(0, 0);
            t4f t4fVar = cofVar.C0[0];
            if (t4fVar != null) {
                o4f o4fVar = t4fVar.j3;
                t4fVar.I0();
                o4fVar.O(false);
                for (int i = 0; i < o4fVar.H.size(); i++) {
                    d3f G = o4fVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = mxe.b;
                            if ((wallettransaction2 instanceof lxe ? ((lxe) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                t4fVar.i3.g1(i, 0);
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        this.h.post(this.u);
    }

    public static RectF a(View view, ViewGroup viewGroup) {
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        while (view != viewGroup) {
            view.getMatrix().mapRect(rectF);
            rectF.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
            rectF.offset(-view.getScrollX(), -view.getScrollY());
        }
        return rectF;
    }

    public static void f(View view, View view2, ViewGroup viewGroup, RectF rectF) {
        if (!view.isAttachedToWindow() || view.getWidth() <= 0 || view.getHeight() <= 0) {
            return;
        }
        RectF rectF2 = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        while (view != viewGroup) {
            view.getMatrix().mapRect(rectF2);
            if (view == view2) {
                rectF2.offset(0.0f, -view2.getTranslationY());
            }
            rectF2.offset(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            view = (View) parent;
            rectF2.offset(-view.getScrollX(), -view.getScrollY());
        }
        rectF.set(rectF2);
    }

    public final void b() {
        TL_wallet.walletTransaction wallettransaction;
        if (this.s) {
            return;
        }
        this.s = true;
        xrf xrfVar = this.u;
        yrf yrfVar = this.h;
        yrfVar.removeCallbacks(xrfVar);
        hpf hpfVar = this.i;
        hpfVar.l(null);
        oxe oxeVar = this.p;
        if (oxeVar != null && (wallettransaction = oxeVar.c0) != null && mxe.j(wallettransaction, this.f)) {
            hpf pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(hpfVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - nm.M(150.0f))) * 2.0f) / 0.6f) / nm.p;
                oxe oxeVar2 = this.p;
                oxeVar2.d();
                xxa xxaVar = new xxa(new op4(0.0f));
                oxeVar2.P = xxaVar;
                yxa yxaVar = new yxa(0.0f);
                yxaVar.a(0.65f);
                yxaVar.b(200.0f);
                xxaVar.m = yxaVar;
                oxeVar2.P.f(0.001f);
                oxeVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                oxeVar2.P.b(new j30(oxeVar2, (byte) 18));
                oxeVar2.P.h();
            }
        }
        hpfVar.setPaused(true);
        yrfVar.removeView(hpfVar);
        yrfVar.setClickable(false);
        this.d.setAlpha(this.l);
        v22 v22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (v22Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            v22Var.V0(1.0f);
            if (this.j.d()) {
                cof cofVar = this.e;
                if (cofVar.getParentLayout() != null) {
                    ViewGroup view = cofVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        viewGroup.getLocationOnScreen(new int[2]);
                        view.getLocationOnScreen(new int[2]);
                        viewGroup.removeView(yrfVar);
                        yrfVar.setTranslationX(r6[0] - r4[0]);
                        yrfVar.setTranslationY(r6[1] - r4[1]);
                        view.addView(yrfVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        nm.i3(new qkf(this, viewGroup, (byte) 22), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = nm.M(60.0f);
        yrf yrfVar = this.h;
        float f4 = M / 2.0f;
        hpf hpfVar = this.i;
        hpfVar.setTranslationX((f - yrfVar.getLeft()) - f4);
        hpfVar.setTranslationY((f2 - yrfVar.getTop()) - f4);
        float f5 = f3 / M;
        hpfVar.setScaleX(f5);
        hpfVar.setScaleY(f5);
    }

    public final RectF d(hpf hpfVar) {
        v22 v22Var = this.a;
        ViewGroup viewGroup = this.b;
        if (v22Var == null) {
            return a(hpfVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) hpfVar.getRootView();
        RectF a = a(hpfVar, viewGroup2);
        int[] iArr = new int[2];
        viewGroup2.getLocationOnScreen(iArr);
        a.offset(iArr[0], iArr[1]);
        viewGroup.getLocationOnScreen(iArr);
        a.offset(-iArr[0], -iArr[1]);
        return a;
    }

    public final void e() {
        RectF rectF = this.n;
        ViewGroup viewGroup = this.b;
        v22 v22Var = this.a;
        hpf hpfVar = this.d;
        if (v22Var == null) {
            f(hpfVar, this.c, viewGroup, rectF);
        } else if (hpfVar.isAttachedToWindow() && hpfVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(hpfVar, viewGroup));
            rectF.offset(0.0f, -v22Var.H1);
        }
    }
}
