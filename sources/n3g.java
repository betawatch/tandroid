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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class n3g {
    public final f12 a;
    public final ViewGroup b;
    public final View c;
    public final x0g d;
    public final szf e;
    public final TL_wallet.walletTransaction f;
    public final Runnable g;
    public final l3g h;
    public final x0g i;
    public final d3g j = new d3g();
    public final PathInterpolator k = new PathInterpolator(0.3f, 0.0f, 0.8f, 0.15f);
    public final float l;
    public final AnimatorSet m;
    public final RectF n;
    public final RectF o;
    public c9f p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final long t;
    public final k3g u;

    /* JADX WARN: Type inference failed for: r1v3, types: [k3g] */
    public n3g(ViewGroup viewGroup, View view, x0g x0gVar, szf szfVar, TL_wallet.walletTransaction wallettransaction, Runnable runnable, f12 f12Var) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.m = animatorSet;
        this.o = new RectF();
        this.t = SystemClock.uptimeMillis();
        final byte b = 0;
        this.u = new Runnable(this) { // from class: k3g
            public final /* synthetic */ n3g b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c9f c9fVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b2 = b;
                n3g n3gVar = this.b;
                switch (b2) {
                    case 0:
                        x0g x0gVar2 = n3gVar.d;
                        ViewGroup viewGroup2 = n3gVar.b;
                        AnimatorSet animatorSet2 = n3gVar.m;
                        x0g x0gVar3 = n3gVar.i;
                        RectF rectF = n3gVar.o;
                        RectF rectF2 = n3gVar.n;
                        if (!n3gVar.s && !n3gVar.r) {
                            n3gVar.e();
                            n3gVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            szf szfVar2 = n3gVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = n3gVar.f;
                            ogf ogfVar = szfVar2.C0[0];
                            c9f c9fVar2 = null;
                            if (ogfVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < ogfVar.getChildCount()) {
                                        View childAt = ogfVar.getChildAt(i);
                                        if ((childAt instanceof c9f) && (wallettransaction2 = (c9fVar = (c9f) childAt).c0) != null && a9f.j(wallettransaction2, wallettransaction3)) {
                                            c9fVar2 = c9fVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (c9fVar2 != null && c9fVar2.getWidth() > 0) {
                                c9f c9fVar3 = n3gVar.p;
                                if (c9fVar3 != c9fVar2) {
                                    if (c9fVar3 != null) {
                                        c9fVar3.f(false);
                                    }
                                    n3gVar.p = c9fVar2;
                                    c9fVar2.f(true);
                                }
                                x0g pendingDiamond = n3gVar.p.getPendingDiamond();
                                if (n3gVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !n3gVar.p.isLayoutRequested()) {
                                    rectF.set(n3gVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        n3gVar.r = true;
                                        x0gVar3.c(x0gVar2);
                                        x0gVar3.setAlpha(1.0f);
                                        x0gVar2.setAlpha(0.0f);
                                        n3gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - n3gVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                n3gVar.h.postOnAnimation(n3gVar.u);
                                break;
                            } else {
                                n3gVar.r = true;
                                x0gVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        n3gVar.q = true;
                        break;
                }
            }
        };
        this.a = f12Var;
        this.b = viewGroup;
        this.c = view;
        this.d = x0gVar;
        this.l = x0gVar.getAlpha();
        this.e = szfVar;
        this.f = wallettransaction;
        this.g = runnable;
        RectF a = a(x0gVar, viewGroup);
        this.n = a;
        l3g l3gVar = new l3g(this, viewGroup.getContext());
        this.h = l3gVar;
        l3gVar.setClipChildren(false);
        l3gVar.setClipToPadding(false);
        final byte b2 = 1;
        l3gVar.setClickable(true);
        x0g x0gVar2 = new x0g(60, viewGroup.getContext(), true);
        this.i = x0gVar2;
        x0gVar2.setContinuousRotation(540.0f);
        x0gVar2.c(x0gVar);
        x0gVar2.setAlpha(0.0f);
        l3gVar.addView(x0gVar2, f2i.e(60, 60, 51));
        viewGroup.addView(l3gVar, new ViewGroup.LayoutParams(-1, -1));
        c(a.centerX(), a.centerY(), a.width());
        x0gVar2.l(new Runnable(this) { // from class: k3g
            public final /* synthetic */ n3g b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c9f c9fVar;
                TL_wallet.walletTransaction wallettransaction2;
                byte b22 = b2;
                n3g n3gVar = this.b;
                switch (b22) {
                    case 0:
                        x0g x0gVar22 = n3gVar.d;
                        ViewGroup viewGroup2 = n3gVar.b;
                        AnimatorSet animatorSet2 = n3gVar.m;
                        x0g x0gVar3 = n3gVar.i;
                        RectF rectF = n3gVar.o;
                        RectF rectF2 = n3gVar.n;
                        if (!n3gVar.s && !n3gVar.r) {
                            n3gVar.e();
                            n3gVar.c(rectF2.centerX(), rectF2.centerY(), rectF2.width());
                            szf szfVar2 = n3gVar.e;
                            TL_wallet.walletTransaction wallettransaction3 = n3gVar.f;
                            ogf ogfVar = szfVar2.C0[0];
                            c9f c9fVar2 = null;
                            if (ogfVar != null) {
                                int i = 0;
                                while (true) {
                                    if (i < ogfVar.getChildCount()) {
                                        View childAt = ogfVar.getChildAt(i);
                                        if ((childAt instanceof c9f) && (wallettransaction2 = (c9fVar = (c9f) childAt).c0) != null && a9f.j(wallettransaction2, wallettransaction3)) {
                                            c9fVar2 = c9fVar;
                                        } else {
                                            i++;
                                        }
                                    }
                                }
                            }
                            if (c9fVar2 != null && c9fVar2.getWidth() > 0) {
                                c9f c9fVar3 = n3gVar.p;
                                if (c9fVar3 != c9fVar2) {
                                    if (c9fVar3 != null) {
                                        c9fVar3.f(false);
                                    }
                                    n3gVar.p = c9fVar2;
                                    c9fVar2.f(true);
                                }
                                x0g pendingDiamond = n3gVar.p.getPendingDiamond();
                                if (n3gVar.q && pendingDiamond != null && pendingDiamond.getWidth() > 0 && !n3gVar.p.isLayoutRequested()) {
                                    rectF.set(n3gVar.d(pendingDiamond));
                                    if (rectF.centerY() > 0.0f && rectF.centerY() < viewGroup2.getHeight()) {
                                        n3gVar.r = true;
                                        x0gVar3.c(x0gVar22);
                                        x0gVar3.setAlpha(1.0f);
                                        x0gVar22.setAlpha(0.0f);
                                        n3gVar.j.b(rectF2.centerX(), rectF2.centerY());
                                        animatorSet2.start();
                                        break;
                                    }
                                }
                            }
                            if (SystemClock.uptimeMillis() - n3gVar.t <= 450 && viewGroup2.isAttachedToWindow()) {
                                n3gVar.h.postOnAnimation(n3gVar.u);
                                break;
                            } else {
                                n3gVar.r = true;
                                x0gVar3.setAlpha(0.0f);
                                animatorSet2.setDuration(180L);
                                animatorSet2.start();
                                break;
                            }
                        }
                        break;
                    default:
                        n3gVar.q = true;
                        break;
                }
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(600L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new i1g(this, (byte) 5));
        animatorSet.playTogether(ofFloat);
        animatorSet.addListener(new m3g(this, f12Var, x0gVar));
        szfVar.h1();
        szfVar.q1(false);
        za zaVar = szfVar.a;
        if (zaVar != null) {
            zaVar.I0();
            szfVar.a.i3.g1(0, 0);
            ogf ogfVar = szfVar.C0[0];
            if (ogfVar != null) {
                jgf jgfVar = ogfVar.j3;
                ogfVar.I0();
                jgfVar.O(false);
                for (int i = 0; i < jgfVar.H.size(); i++) {
                    zef G = jgfVar.G(i);
                    if (G != null) {
                        Object obj = G.H;
                        if (obj instanceof TL_wallet.walletTransaction) {
                            TL_wallet.walletTransaction wallettransaction2 = (TL_wallet.walletTransaction) obj;
                            int i2 = a9f.b;
                            if ((wallettransaction2 instanceof z8f ? ((z8f) wallettransaction2).a : wallettransaction2) == wallettransaction || c.D0((TL_wallet.walletTransaction) obj, wallettransaction)) {
                                ogfVar.i3.g1(i, 0);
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
        byte b = 1;
        this.s = true;
        k3g k3gVar = this.u;
        l3g l3gVar = this.h;
        l3gVar.removeCallbacks(k3gVar);
        x0g x0gVar = this.i;
        x0gVar.l(null);
        c9f c9fVar = this.p;
        if (c9fVar != null && (wallettransaction = c9fVar.c0) != null && a9f.j(wallettransaction, this.f)) {
            x0g pendingDiamond = this.p.getPendingDiamond();
            if (pendingDiamond != null) {
                pendingDiamond.c(x0gVar);
            }
            this.p.f(false);
            RectF rectF = this.o;
            if (!rectF.isEmpty()) {
                float centerY = (((rectF.centerY() - (Math.min(this.n.centerY(), rectF.centerY()) - pm.M(150.0f))) * 2.0f) / 0.6f) / pm.p;
                c9f c9fVar2 = this.p;
                c9fVar2.d();
                eoa eoaVar = new eoa(new jl4(0.0f));
                c9fVar2.P = eoaVar;
                foa foaVar = new foa(0.0f);
                foaVar.a(0.65f);
                foaVar.b(200.0f);
                eoaVar.m = foaVar;
                c9fVar2.P.f(0.001f);
                c9fVar2.P.a = Math.max(20.0f, Math.min(36.0f, centerY * 0.04f));
                c9fVar2.P.b(new d30(c9fVar2, (byte) 18));
                c9fVar2.P.h();
            }
        }
        x0gVar.setPaused(true);
        l3gVar.removeView(x0gVar);
        l3gVar.setClickable(false);
        this.d.setAlpha(this.l);
        f12 f12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (f12Var == null) {
            this.c.setTranslationY(0.0f);
        } else {
            f12Var.V0(1.0f);
            if (this.j.d()) {
                szf szfVar = this.e;
                if (szfVar.getParentLayout() != null) {
                    ViewGroup view = szfVar.getParentLayout().getView();
                    if (view.isAttachedToWindow()) {
                        viewGroup.getLocationOnScreen(new int[2]);
                        view.getLocationOnScreen(new int[2]);
                        viewGroup.removeView(l3gVar);
                        l3gVar.setTranslationX(r6[0] - r4[0]);
                        l3gVar.setTranslationY(r6[1] - r4[1]);
                        view.addView(l3gVar, new ViewGroup.LayoutParams(-1, -1));
                        viewGroup = view;
                    }
                }
            }
        }
        this.g.run();
        pm.i3(new i2g(this, viewGroup, b), 650L);
    }

    public final void c(float f, float f2, float f3) {
        float M = pm.M(60.0f);
        l3g l3gVar = this.h;
        float f4 = M / 2.0f;
        x0g x0gVar = this.i;
        x0gVar.setTranslationX((f - l3gVar.getLeft()) - f4);
        x0gVar.setTranslationY((f2 - l3gVar.getTop()) - f4);
        float f5 = f3 / M;
        x0gVar.setScaleX(f5);
        x0gVar.setScaleY(f5);
    }

    public final RectF d(x0g x0gVar) {
        f12 f12Var = this.a;
        ViewGroup viewGroup = this.b;
        if (f12Var == null) {
            return a(x0gVar, viewGroup);
        }
        ViewGroup viewGroup2 = (ViewGroup) x0gVar.getRootView();
        RectF a = a(x0gVar, viewGroup2);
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
        f12 f12Var = this.a;
        x0g x0gVar = this.d;
        if (f12Var == null) {
            f(x0gVar, this.c, viewGroup, rectF);
        } else if (x0gVar.isAttachedToWindow() && x0gVar.getRootView() == viewGroup.getRootView()) {
            rectF.set(a(x0gVar, viewGroup));
            rectF.offset(0.0f, -f12Var.H1);
        }
    }
}
