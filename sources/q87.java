// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class q87 extends hc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q87(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        bb9 bb9Var;
        a aVar;
        byte b = this.a;
        jr8 jr8Var = null;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 1) {
                    pm.x1(((bm7) obj).S1.getEditText());
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    pm.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                if (i == 1) {
                    pm.x1(((pe8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                do8 do8Var = (do8) obj;
                xn8 xn8Var = do8Var.k1;
                if (i == 0) {
                    int M = pm.M(13.0f);
                    int i2 = do8Var.x1;
                    int i3 = do8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && xn8Var.canScrollVertically(1) && (bb9Var = (bb9) xn8Var.N(0)) != null) {
                        View view = bb9Var.a;
                        if (view.getTop() > pm.M(7.0f)) {
                            xn8Var.C0(0, view.getTop() - pm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = pm.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.j0;
                    rb9 rb9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        rb9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = rb9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                aq8 aq8Var = (aq8) obj;
                if (i == 1) {
                    aq8Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        jr8 jr8Var2 = (jr8) aq8Var.getChildAt(i4);
                        if (jr8Var == null || jr8Var2.a > jr8Var.a) {
                            jr8Var = jr8Var2;
                        }
                    }
                    if (jr8Var != null) {
                        aq8Var.I1(jr8Var, true);
                        aq8Var.o3 = false;
                        aq8Var.C0(0, jr8Var.getTop() - ((aq8Var.getMeasuredHeight() - jr8Var.getMeasuredHeight()) / 2), pm.H);
                    }
                    aq8Var.J1();
                    break;
                } else {
                    pm.r(aq8Var.p3);
                    break;
                }
            case 13:
                if (i == 0) {
                    ((r49) obj).w = false;
                    break;
                }
                break;
            case 15:
                rb9 rb9Var2 = (rb9) obj;
                boolean z = rb9Var2.x2;
                if (i == 0) {
                    if (z) {
                        rb9Var2.x2 = false;
                        ws7.e().k(ws7.m1, 512);
                    }
                } else if (!z && rb9Var2.z1) {
                    rb9Var2.x2 = true;
                    ws7.e().k(101, 512);
                }
                if (i != 0 && rb9Var2.P1 != null) {
                    pv4 pv4Var = rb9Var2.g1;
                    if (pv4Var != null) {
                        pm.r(pv4Var);
                        rb9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        rb9Var2.O1.B(obtain);
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                    rb9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = rb9Var2.P1;
                    rb9Var2.s1(view2, 0.0f, 0.0f, false);
                    rb9Var2.P1 = null;
                    rb9Var2.v1(view2, null);
                    rb9Var2.R1 = false;
                }
                hc9 hc9Var = rb9Var2.c1;
                if (hc9Var != null) {
                    hc9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                rb9Var2.M1 = z2;
                if (z2) {
                    rb9Var2.N1 = true;
                    break;
                }
                break;
            case 17:
                if (i == 0) {
                    uh9 uh9Var = (uh9) obj;
                    if (uh9Var.h != null) {
                        int h = (xh0.h(uh9Var.J) - uh9Var.J) - ((a.getCurrentActionBarHeight() - pm.M(46.0f)) / 2);
                        float f2 = uh9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    uh9Var.h.D0(round, ws7.d3, t43.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 19:
                if (i == 1) {
                    pm.x1(((mi9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 21:
                b0a b0aVar = (b0a) obj;
                if (i == 1) {
                    pm.x1(b0aVar.J.getCurrentFocus());
                }
                b0aVar.a();
                break;
            case 22:
                if (i == 0) {
                    u5a u5aVar = (u5a) obj;
                    if (u5aVar.c2) {
                        u5aVar.c2 = false;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    pm.x1(((q6a) obj).S1.getEditText());
                    break;
                }
                break;
            case 27:
                u7a u7aVar = (u7a) obj;
                if (i == 0) {
                    u7aVar.c0 = true;
                    u7aVar.invalidate();
                }
                if (i == 1) {
                    u7aVar.c0 = false;
                    yq yqVar = u7aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) yqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) yqVar.c).cancel();
                        yqVar.c = null;
                    }
                    pm.x1(u7aVar);
                    break;
                }
                break;
            case 29:
                if (i == 0) {
                    jfa jfaVar = (jfa) obj;
                    if (jfaVar.I != null) {
                        woa woaVar = jfaVar.d;
                        if (woaVar == null || !woaVar.x()) {
                            float f4 = jfaVar.b0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                pgf pgfVar = jfaVar.c;
                                if (f4 >= 0.5f) {
                                    pgfVar.C0(0, (int) (-(jfaVar.d0 - jfaVar.c0)), t43.h);
                                    break;
                                } else {
                                    pgfVar.C0(0, (int) Math.ceil(jfaVar.c0 - jfaVar.e0), t43.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xj5 xj5Var;
        ts3 ts3Var;
        ya9 ya9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s87 s87Var = (s87) obj;
                ca1 ca1Var = s87Var.b;
                pv pvVar = s87Var.f;
                for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
                    View childAt = pvVar.getChildAt(i3);
                    if (childAt instanceof hc2) {
                        ((hc2) childAt).R3(ca1Var.getMeasuredWidth(), ca1Var.getBackgroundSizeY());
                    }
                }
                n87 n87Var = s87Var.e;
                if (n87Var != null) {
                    n87Var.v();
                    break;
                }
                break;
            case 1:
                ((w97) obj).N.invalidate();
                break;
            case 2:
                da7 da7Var = (da7) obj;
                int K0 = da7Var.h.K0();
                int abs = K0 != -1 ? Math.abs(da7Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !da7Var.Z && !da7Var.I && !da7Var.y.isEmpty() && K0 + abs >= b2 - 5 && da7Var.H) {
                    da7Var.o0();
                    break;
                }
                break;
            case 4:
                wq7 wq7Var = (wq7) obj;
                if (!wq7Var.r && !wq7Var.s && wq7Var.w && wq7Var.a.i3.M0() >= wq7Var.a.j3.H.size() - 6) {
                    wq7Var.m0(false);
                    break;
                }
                break;
            case 6:
                pe8 pe8Var = (pe8) obj;
                if (pe8Var.N == null) {
                    int K02 = pe8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(pe8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > pe8Var.Q.A() - 2 && !pe8Var.r && !pe8Var.s) {
                        pe8Var.p0(pe8Var.w, pe8Var.x, pe8Var.a, true);
                        break;
                    }
                }
                break;
            case 7:
                fn8 fn8Var = (fn8) obj;
                if (i2 != 0 && (xj5Var = fn8Var.h) != null) {
                    xj5Var.a();
                }
                bib bibVar = fn8Var.U;
                if (bibVar != null && bibVar.s) {
                    zhb delegate = bibVar.getDelegate();
                    if (delegate instanceof in8) {
                        pve pveVar = fn8Var.c;
                        View I = pveVar.I((in8) delegate);
                        rc9 W = I != null ? pveVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = fn8Var.U.getDirection();
                            bib bibVar2 = fn8Var.U;
                            if (direction == 0) {
                                bibVar2.setTranslationY((view.getY() - pm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                bibVar2.setTranslationY(view.getY());
                            }
                            l86 l86Var = fn8Var.d;
                            if (!l86Var.c.I(view) || !l86Var.d.I(view)) {
                                fn8Var.U.f();
                                break;
                            }
                        } else {
                            fn8Var.U.f();
                            break;
                        }
                    } else {
                        fn8Var.U.f();
                        break;
                    }
                }
                break;
            case 8:
                do8 do8Var = (do8) obj;
                if (do8Var.k1.getChildCount() > 0) {
                    do8Var.B0();
                    break;
                }
                break;
            case 9:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (ts3Var = premiumPreviewFragment.A0) != null) {
                    ts3Var.f(i, i2);
                    premiumPreviewFragment.u0();
                    break;
                }
                break;
            case 10:
                aq8 aq8Var = (aq8) obj;
                if (recyclerView.getScrollState() == 1) {
                    aq8Var.I1(null, true);
                }
                aq8Var.invalidate();
                break;
            case 11:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 12:
                xs8 xs8Var = (xs8) obj;
                if (!xs8Var.getMessagesController().E0) {
                    int abs3 = Math.abs(xs8Var.b.M0() - xs8Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && xs8Var.b.M0() >= b3 - 10) {
                        xs8Var.getMessagesController().H0(false);
                        break;
                    }
                }
                break;
            case 13:
                r49 r49Var = (r49) obj;
                if (!r49Var.w) {
                    r49Var.h.a(r49Var.f(r49Var.c()), true);
                    break;
                }
                break;
            case 14:
                c99 c99Var = (c99) obj;
                u98 u98Var = c99Var.b;
                int[] iArr = c99Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    View childAt2 = recyclerView.getChildAt(0);
                    childAt2.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i4, 0.0f)) / childAt2.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt2 instanceof a99) {
                        ((a99) childAt2).h = min;
                    } else {
                        childAt2.setScaleX(min);
                        childAt2.setScaleY(min);
                    }
                    View childAt3 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                    childAt3.getLocationInWindow(iArr);
                    float min2 = ((1.0f - Math.min(1.0f, (-Math.min((recyclerView.getWidth() + i4) - (childAt3.getWidth() + iArr[0]), 0.0f)) / childAt3.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min2)) {
                        min2 = 1.0f;
                    }
                    if (childAt3 instanceof a99) {
                        ((a99) childAt3).h = min2;
                    } else {
                        childAt3.setScaleX(min2);
                        childAt3.setScaleY(min2);
                    }
                }
                for (int i5 = 1; i5 < u98Var.getChildCount() - 1; i5++) {
                    View childAt4 = u98Var.getChildAt(i5);
                    if (childAt4 instanceof a99) {
                        ((a99) childAt4).h = 1.0f;
                    } else {
                        childAt4.setScaleX(1.0f);
                        childAt4.setScaleY(1.0f);
                    }
                }
                c99Var.invalidate();
                break;
            case 15:
                rb9 rb9Var = (rb9) obj;
                Rect rect = rb9Var.I1;
                hc9 hc9Var = rb9Var.c1;
                if (hc9Var != null) {
                    hc9Var.b(recyclerView, i, i2);
                }
                if (rb9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    rq9 rq9Var = rb9Var.F1;
                    if (rq9Var != null) {
                        rq9Var.setBounds(rect);
                    }
                    rb9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                rb9Var.S0(false);
                if (i2 != 0 && (ya9Var = rb9Var.h1) != null) {
                    ya9Var.c();
                }
                cb9 cb9Var = rb9Var.W1;
                if (cb9Var != null) {
                    rb9Var.l1(cb9Var, 700, false);
                    break;
                }
                break;
            case 16:
                ag9 ag9Var = (ag9) obj;
                ag9Var.e.invalidate();
                bg9 bg9Var = ag9Var.w;
                int i6 = bg9.u1;
                bg9Var.b.invalidate();
                break;
            case 17:
                uh9 uh9Var = (uh9) obj;
                if (uh9Var.n0()) {
                    uh9Var.d.r(false);
                }
                uh9Var.B0();
                break;
            case 18:
                ((th9) obj).U0();
                break;
            case 20:
                ((yy8) obj).run();
                break;
            case 22:
                u5a u5aVar = (u5a) obj;
                u5aVar.a1();
                if (u5aVar.m1.M1 && !u5aVar.c2) {
                    pm.x1(u5aVar.b);
                    break;
                }
                break;
            case 23:
                y5a y5aVar = (y5a) obj;
                if (y5aVar.m1.M1) {
                    pm.x1(y5aVar.W1);
                }
                y5aVar.W0();
                break;
            case 24:
                d6a d6aVar = (d6a) obj;
                if (d6aVar.V0()) {
                    d6aVar.S1.a();
                    break;
                }
                break;
            case 25:
                ((g6a) obj).U0();
                break;
            case 27:
                u7a u7aVar = (u7a) obj;
                u7aVar.a();
                u7aVar.invalidate();
                break;
            case 28:
                kx1 kx1Var = (kx1) obj;
                View view2 = kx1Var.v;
                boolean z = kx1Var.x.H0() != 0;
                Boolean bool = kx1Var.y;
                if (bool == null || z != bool.booleanValue()) {
                    view2.animate().cancel();
                    view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
                    kx1Var.y = Boolean.valueOf(z);
                    break;
                }
                break;
            case 29:
                jfa jfaVar = (jfa) obj;
                jfaVar.v0(false, true);
                jfaVar.w0();
                if (jfaVar.c.M1) {
                    pm.x1(jfaVar.fragmentView);
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
