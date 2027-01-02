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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class d67 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d67(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        k79 k79Var;
        a aVar;
        byte b = this.a;
        go8 go8Var = null;
        Object obj = this.b;
        switch (b) {
            case 3:
                if (i == 1) {
                    pm.x1(((mj7) obj).S1.getEditText());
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
                    pm.x1(((wb8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                el8 el8Var = (el8) obj;
                xk8 xk8Var = el8Var.k1;
                if (i == 0) {
                    int M = pm.M(13.0f);
                    int i2 = el8Var.x1;
                    int i3 = el8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && xk8Var.canScrollVertically(1) && (k79Var = (k79) xk8Var.N(0)) != null) {
                        View view = k79Var.a;
                        if (view.getTop() > pm.M(7.0f)) {
                            xk8Var.C0(0, view.getTop() - pm.M(7.0f), null);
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
                    a89 a89Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        a89Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = a89Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                an8 an8Var = (an8) obj;
                if (i == 1) {
                    an8Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        go8 go8Var2 = (go8) an8Var.getChildAt(i4);
                        if (go8Var == null || go8Var2.a > go8Var.a) {
                            go8Var = go8Var2;
                        }
                    }
                    if (go8Var != null) {
                        an8Var.I1(go8Var, true);
                        an8Var.o3 = false;
                        an8Var.C0(0, go8Var.getTop() - ((an8Var.getMeasuredHeight() - go8Var.getMeasuredHeight()) / 2), pm.H);
                    }
                    an8Var.J1();
                    break;
                } else {
                    pm.r(an8Var.p3);
                    break;
                }
            case 13:
                if (i == 0) {
                    ((f19) obj).w = false;
                    break;
                }
                break;
            case 15:
                a89 a89Var2 = (a89) obj;
                boolean z = a89Var2.x2;
                if (i == 0) {
                    if (z) {
                        a89Var2.x2 = false;
                        jq7.e().k(jq7.m1, 512);
                    }
                } else if (!z && a89Var2.z1) {
                    a89Var2.x2 = true;
                    jq7.e().k(101, 512);
                }
                if (i != 0 && a89Var2.P1 != null) {
                    vt4 vt4Var = a89Var2.g1;
                    if (vt4Var != null) {
                        pm.r(vt4Var);
                        a89Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        a89Var2.O1.e0(obtain);
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                    a89Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = a89Var2.P1;
                    a89Var2.s1(view2, 0.0f, 0.0f, false);
                    a89Var2.P1 = null;
                    a89Var2.v1(view2, null);
                    a89Var2.R1 = false;
                }
                p89 p89Var = a89Var2.c1;
                if (p89Var != null) {
                    p89Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                a89Var2.M1 = z2;
                if (z2) {
                    a89Var2.N1 = true;
                    break;
                }
                break;
            case 17:
                if (i == 0) {
                    zd9 zd9Var = (zd9) obj;
                    if (zd9Var.h != null) {
                        int h = (wh0.h(zd9Var.J) - zd9Var.J) - ((a.getCurrentActionBarHeight() - pm.M(46.0f)) / 2);
                        float f2 = zd9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    zd9Var.h.D0(round, jq7.d3, q33.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 19:
                if (i == 1) {
                    pm.x1(((re9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 21:
                rv9 rv9Var = (rv9) obj;
                if (i == 1) {
                    pm.x1(rv9Var.J.getCurrentFocus());
                }
                rv9Var.a();
                break;
            case 22:
                if (i == 0) {
                    h1a h1aVar = (h1a) obj;
                    if (h1aVar.c2) {
                        h1aVar.c2 = false;
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    pm.x1(((e2a) obj).S1.getEditText());
                    break;
                }
                break;
            case 27:
                i3a i3aVar = (i3a) obj;
                if (i == 0) {
                    i3aVar.c0 = true;
                    i3aVar.invalidate();
                }
                if (i == 1) {
                    i3aVar.c0 = false;
                    yq yqVar = i3aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) yqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) yqVar.c).cancel();
                        yqVar.c = null;
                    }
                    pm.x1(i3aVar);
                    break;
                }
                break;
            case 29:
                if (i == 0) {
                    xaa xaaVar = (xaa) obj;
                    if (xaaVar.I != null) {
                        zja zjaVar = xaaVar.d;
                        if (zjaVar == null || !zjaVar.x()) {
                            float f4 = xaaVar.b0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                ogf ogfVar = xaaVar.c;
                                if (f4 >= 0.5f) {
                                    ogfVar.C0(0, (int) (-(xaaVar.d0 - xaaVar.c0)), q33.h);
                                    break;
                                } else {
                                    ogfVar.C0(0, (int) Math.ceil(xaaVar.c0 - xaaVar.e0), q33.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zh5 zh5Var;
        kr3 kr3Var;
        h79 h79Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f67 f67Var = (f67) obj;
                w91 w91Var = f67Var.b;
                pv pvVar = f67Var.f;
                for (int i3 = 0; i3 < pvVar.getChildCount(); i3++) {
                    View childAt = pvVar.getChildAt(i3);
                    if (childAt instanceof nb2) {
                        ((nb2) childAt).R3(w91Var.getMeasuredWidth(), w91Var.getBackgroundSizeY());
                    }
                }
                jt1 jt1Var = f67Var.e;
                if (jt1Var != null) {
                    jt1Var.v();
                    break;
                }
                break;
            case 1:
                ((h77) obj).N.invalidate();
                break;
            case 2:
                o77 o77Var = (o77) obj;
                int K0 = o77Var.h.K0();
                int abs = K0 != -1 ? Math.abs(o77Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !o77Var.Z && !o77Var.I && !o77Var.y.isEmpty() && K0 + abs >= b2 - 5 && o77Var.H) {
                    o77Var.n0();
                    break;
                }
                break;
            case 4:
                jo7 jo7Var = (jo7) obj;
                if (!jo7Var.r && !jo7Var.s && jo7Var.w && jo7Var.a.i3.M0() >= jo7Var.a.j3.H.size() - 6) {
                    jo7Var.l0(false);
                    break;
                }
                break;
            case 6:
                wb8 wb8Var = (wb8) obj;
                if (wb8Var.N == null) {
                    int K02 = wb8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(wb8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > wb8Var.Q.A() - 2 && !wb8Var.r && !wb8Var.s) {
                        wb8Var.p0(wb8Var.w, wb8Var.x, wb8Var.a, true);
                        break;
                    }
                }
                break;
            case 7:
                gk8 gk8Var = (gk8) obj;
                if (i2 != 0 && (zh5Var = gk8Var.h) != null) {
                    zh5Var.a();
                }
                tcb tcbVar = gk8Var.U;
                if (tcbVar != null && tcbVar.s) {
                    rcb delegate = tcbVar.getDelegate();
                    if (delegate instanceof jk8) {
                        tve tveVar = gk8Var.c;
                        View I = tveVar.I((jk8) delegate);
                        z89 W = I != null ? tveVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = gk8Var.U.getDirection();
                            tcb tcbVar2 = gk8Var.U;
                            if (direction == 0) {
                                tcbVar2.setTranslationY((view.getY() - pm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                tcbVar2.setTranslationY(view.getY());
                            }
                            h66 h66Var = gk8Var.d;
                            if (!h66Var.c.N(view) || !h66Var.d.N(view)) {
                                gk8Var.U.f();
                                break;
                            }
                        } else {
                            gk8Var.U.f();
                            break;
                        }
                    } else {
                        gk8Var.U.f();
                        break;
                    }
                }
                break;
            case 8:
                el8 el8Var = (el8) obj;
                if (el8Var.k1.getChildCount() > 0) {
                    el8Var.C0();
                    break;
                }
                break;
            case 9:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (kr3Var = premiumPreviewFragment.A0) != null) {
                    kr3Var.f(i, i2);
                    premiumPreviewFragment.v0();
                    break;
                }
                break;
            case 10:
                an8 an8Var = (an8) obj;
                if (recyclerView.getScrollState() == 1) {
                    an8Var.I1(null, true);
                }
                an8Var.invalidate();
                break;
            case 11:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 12:
                up8 up8Var = (up8) obj;
                if (!up8Var.getMessagesController().E0) {
                    int abs3 = Math.abs(up8Var.b.M0() - up8Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && up8Var.b.M0() >= b3 - 10) {
                        up8Var.getMessagesController().H0(false);
                        break;
                    }
                }
                break;
            case 13:
                f19 f19Var = (f19) obj;
                if (!f19Var.w) {
                    f19Var.h.a(f19Var.f(f19Var.c()), true);
                    break;
                }
                break;
            case 14:
                o59 o59Var = (o59) obj;
                b78 b78Var = o59Var.b;
                int[] iArr = o59Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    View childAt2 = recyclerView.getChildAt(0);
                    childAt2.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i4, 0.0f)) / childAt2.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt2 instanceof m59) {
                        ((m59) childAt2).h = min;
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
                    if (childAt3 instanceof m59) {
                        ((m59) childAt3).h = min2;
                    } else {
                        childAt3.setScaleX(min2);
                        childAt3.setScaleY(min2);
                    }
                }
                for (int i5 = 1; i5 < b78Var.getChildCount() - 1; i5++) {
                    View childAt4 = b78Var.getChildAt(i5);
                    if (childAt4 instanceof m59) {
                        ((m59) childAt4).h = 1.0f;
                    } else {
                        childAt4.setScaleX(1.0f);
                        childAt4.setScaleY(1.0f);
                    }
                }
                o59Var.invalidate();
                break;
            case 15:
                a89 a89Var = (a89) obj;
                Rect rect = a89Var.I1;
                p89 p89Var = a89Var.c1;
                if (p89Var != null) {
                    p89Var.b(recyclerView, i, i2);
                }
                if (a89Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    km9 km9Var = a89Var.F1;
                    if (km9Var != null) {
                        km9Var.setBounds(rect);
                    }
                    a89Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                a89Var.S0(false);
                if (i2 != 0 && (h79Var = a89Var.h1) != null) {
                    h79Var.c();
                }
                l79 l79Var = a89Var.W1;
                if (l79Var != null) {
                    a89Var.l1(l79Var, 700, false);
                    break;
                }
                break;
            case 16:
                hc9 hc9Var = (hc9) obj;
                hc9Var.e.invalidate();
                ic9 ic9Var = hc9Var.w;
                int i6 = ic9.u1;
                ic9Var.b.invalidate();
                break;
            case 17:
                zd9 zd9Var = (zd9) obj;
                if (zd9Var.m0()) {
                    zd9Var.d.r(false);
                }
                zd9Var.C0();
                break;
            case 18:
                ((yd9) obj).U0();
                break;
            case 20:
                ((qv8) obj).run();
                break;
            case 22:
                h1a h1aVar = (h1a) obj;
                h1aVar.a1();
                if (h1aVar.m1.M1 && !h1aVar.c2) {
                    pm.x1(h1aVar.b);
                    break;
                }
                break;
            case 23:
                m1a m1aVar = (m1a) obj;
                if (m1aVar.m1.M1) {
                    pm.x1(m1aVar.W1);
                }
                m1aVar.W0();
                break;
            case 24:
                s1a s1aVar = (s1a) obj;
                if (s1aVar.V0()) {
                    s1aVar.S1.a();
                    break;
                }
                break;
            case 25:
                ((v1a) obj).U0();
                break;
            case 27:
                i3a i3aVar = (i3a) obj;
                i3aVar.a();
                i3aVar.invalidate();
                break;
            case 28:
                yw1 yw1Var = (yw1) obj;
                View view2 = yw1Var.v;
                boolean z = yw1Var.x.H0() != 0;
                Boolean bool = yw1Var.y;
                if (bool == null || z != bool.booleanValue()) {
                    view2.animate().cancel();
                    view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(150L).start();
                    yw1Var.y = Boolean.valueOf(z);
                    break;
                }
                break;
            case 29:
                xaa xaaVar = (xaa) obj;
                xaaVar.w0(false, true);
                xaaVar.x0();
                if (xaaVar.c.M1) {
                    pm.x1(xaaVar.fragmentView);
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
