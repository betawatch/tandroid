// default package

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nj7 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        zm9 zm9Var;
        a aVar;
        byte b = this.a;
        c29 c29Var = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    an.x1(((sv7) obj).S1.getEditText());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    an.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    an.x1(((bp8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                sy8 sy8Var = (sy8) obj;
                ly8 ly8Var = sy8Var.k1;
                if (i == 0) {
                    int M = an.M(13.0f);
                    int i2 = sy8Var.x1;
                    int i3 = sy8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && ly8Var.canScrollVertically(1) && (zm9Var = (zm9) ly8Var.N(0)) != null) {
                        View view = zm9Var.a;
                        if (view.getTop() > an.M(7.0f)) {
                            ly8Var.C0(0, view.getTop() - an.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = an.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.j0;
                    pn9 pn9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        pn9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = pn9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                q09 q09Var = (q09) obj;
                if (i == 1) {
                    q09Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        c29 c29Var2 = (c29) q09Var.getChildAt(i4);
                        if (c29Var == null || c29Var2.a > c29Var.a) {
                            c29Var = c29Var2;
                        }
                    }
                    if (c29Var != null) {
                        q09Var.I1(c29Var, true);
                        q09Var.o3 = false;
                        q09Var.C0(0, c29Var.getTop() - ((q09Var.getMeasuredHeight() - c29Var.getMeasuredHeight()) / 2), an.H);
                    }
                    q09Var.J1();
                    break;
                } else {
                    an.r(q09Var.p3);
                    break;
                }
            case 11:
                if (i == 0) {
                    ((gg9) obj).w = false;
                    break;
                }
                break;
            case 13:
                pn9 pn9Var2 = (pn9) obj;
                boolean z = pn9Var2.x2;
                if (i == 0) {
                    if (z) {
                        pn9Var2.x2 = false;
                        q28.e().k(q28.m1, 512);
                    }
                } else if (!z && pn9Var2.z1) {
                    pn9Var2.x2 = true;
                    q28.e().k(101, 512);
                }
                if (i != 0 && pn9Var2.P1 != null) {
                    d25 d25Var = pn9Var2.g1;
                    if (d25Var != null) {
                        an.r(d25Var);
                        pn9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        pn9Var2.O1.P(obtain);
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                    pn9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = pn9Var2.P1;
                    pn9Var2.s1(view2, 0.0f, 0.0f, false);
                    pn9Var2.P1 = null;
                    pn9Var2.v1(view2, null);
                    pn9Var2.R1 = false;
                }
                go9 go9Var = pn9Var2.c1;
                if (go9Var != null) {
                    go9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                pn9Var2.M1 = z2;
                if (z2) {
                    pn9Var2.N1 = true;
                    break;
                }
                break;
            case 15:
                if (i == 0) {
                    vt9 vt9Var = (vt9) obj;
                    if (vt9Var.h != null) {
                        int h = (wi0.h(vt9Var.J) - vt9Var.J) - ((a.getCurrentActionBarHeight() - an.M(46.0f)) / 2);
                        float f2 = vt9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    vt9Var.h.D0(round, q28.d3, c93.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 17:
                if (i == 1) {
                    an.x1(((nu9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 19:
                zca zcaVar = (zca) obj;
                if (i == 1) {
                    an.x1(zcaVar.J.getCurrentFocus());
                }
                zcaVar.a();
                break;
            case 20:
                if (i == 0) {
                    uia uiaVar = (uia) obj;
                    if (uiaVar.c2) {
                        uiaVar.c2 = false;
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    an.x1(((yja) obj).S1.getEditText());
                    break;
                }
                break;
            case 24:
                ela elaVar = (ela) obj;
                if (i == 0) {
                    elaVar.c0 = true;
                    elaVar.invalidate();
                }
                if (i == 1) {
                    elaVar.c0 = false;
                    jr jrVar = elaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jrVar.c).cancel();
                        jrVar.c = null;
                    }
                    an.x1(elaVar);
                    break;
                }
                break;
            case 25:
                if (i == 0) {
                    jta jtaVar = (jta) obj;
                    if (jtaVar.I != null) {
                        v3b v3bVar = jtaVar.d;
                        if (v3bVar == null || !v3bVar.x()) {
                            float f4 = jtaVar.b0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                qce qceVar = jtaVar.c;
                                if (f4 >= 0.5f) {
                                    qceVar.C0(0, (int) (-(jtaVar.d0 - jtaVar.c0)), c93.h);
                                    break;
                                } else {
                                    qceVar.C0(0, (int) Math.ceil(jtaVar.c0 - jtaVar.e0), c93.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    @Override // go9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ms5 ms5Var;
        jx3 jx3Var;
        wm9 wm9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                sj7 sj7Var = (sj7) obj;
                int K0 = sj7Var.h.K0();
                int abs = K0 != -1 ? Math.abs(sj7Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !sj7Var.Z && !sj7Var.I && !sj7Var.y.isEmpty() && K0 + abs >= b2 - 5 && sj7Var.H) {
                    sj7Var.p0();
                    break;
                }
                break;
            case 2:
                q08 q08Var = (q08) obj;
                if (!q08Var.r && !q08Var.s && q08Var.w && q08Var.a.i3.M0() >= q08Var.a.j3.H.size() - 6) {
                    q08Var.n0(false);
                    break;
                }
                break;
            case 4:
                bp8 bp8Var = (bp8) obj;
                if (bp8Var.N == null) {
                    int K02 = bp8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(bp8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > bp8Var.Q.A() - 2 && !bp8Var.r && !bp8Var.s) {
                        bp8Var.q0(bp8Var.w, bp8Var.x, bp8Var.a, true);
                        break;
                    }
                }
                break;
            case 5:
                sx8 sx8Var = (sx8) obj;
                if (i2 != 0 && (ms5Var = sx8Var.h) != null) {
                    ms5Var.a();
                }
                vxb vxbVar = sx8Var.U;
                if (vxbVar != null && vxbVar.s) {
                    txb delegate = vxbVar.getDelegate();
                    if (delegate instanceof vx8) {
                        vqd vqdVar = sx8Var.c;
                        View I = vqdVar.I((vx8) delegate);
                        qo9 W = I != null ? vqdVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = sx8Var.U.getDirection();
                            vxb vxbVar2 = sx8Var.U;
                            if (direction == 0) {
                                vxbVar2.setTranslationY((view.getY() - an.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                vxbVar2.setTranslationY(view.getY());
                            }
                            vh6 vh6Var = sx8Var.d;
                            if (!vh6Var.c.e(view) || !vh6Var.d.e(view)) {
                                sx8Var.U.f();
                                break;
                            }
                        } else {
                            sx8Var.U.f();
                            break;
                        }
                    } else {
                        sx8Var.U.f();
                        break;
                    }
                }
                break;
            case 6:
                sy8 sy8Var = (sy8) obj;
                if (sy8Var.k1.getChildCount() > 0) {
                    sy8Var.C0();
                    break;
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (jx3Var = premiumPreviewFragment.A0) != null) {
                    jx3Var.f(i, i2);
                    premiumPreviewFragment.v0();
                    break;
                }
                break;
            case 8:
                q09 q09Var = (q09) obj;
                if (recyclerView.getScrollState() == 1) {
                    q09Var.I1(null, true);
                }
                q09Var.invalidate();
                break;
            case 9:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 10:
                v39 v39Var = (v39) obj;
                if (!v39Var.getMessagesController().E0) {
                    int abs3 = Math.abs(v39Var.b.M0() - v39Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && v39Var.b.M0() >= b3 - 10) {
                        v39Var.getMessagesController().H0(false);
                        break;
                    }
                }
                break;
            case 11:
                gg9 gg9Var = (gg9) obj;
                if (!gg9Var.w) {
                    gg9Var.h.a(gg9Var.f(gg9Var.c()), true);
                    break;
                }
                break;
            case 12:
                wk9 wk9Var = (wk9) obj;
                cw cwVar = wk9Var.b;
                int[] iArr = wk9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof uk9) {
                        ((uk9) childAt).h = min;
                    } else {
                        childAt.setScaleX(min);
                        childAt.setScaleY(min);
                    }
                    View childAt2 = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
                    childAt2.getLocationInWindow(iArr);
                    float min2 = ((1.0f - Math.min(1.0f, (-Math.min((recyclerView.getWidth() + i3) - (childAt2.getWidth() + iArr[0]), 0.0f)) / childAt2.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min2)) {
                        min2 = 1.0f;
                    }
                    if (childAt2 instanceof uk9) {
                        ((uk9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < cwVar.getChildCount() - 1; i4++) {
                    View childAt3 = cwVar.getChildAt(i4);
                    if (childAt3 instanceof uk9) {
                        ((uk9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                wk9Var.invalidate();
                break;
            case 13:
                pn9 pn9Var = (pn9) obj;
                Rect rect = pn9Var.I1;
                go9 go9Var = pn9Var.c1;
                if (go9Var != null) {
                    go9Var.b(recyclerView, i, i2);
                }
                if (pn9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    f3a f3aVar = pn9Var.F1;
                    if (f3aVar != null) {
                        f3aVar.setBounds(rect);
                    }
                    pn9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                pn9Var.S0(false);
                if (i2 != 0 && (wm9Var = pn9Var.h1) != null) {
                    wm9Var.c();
                }
                an9 an9Var = pn9Var.W1;
                if (an9Var != null) {
                    pn9Var.l1(an9Var, 700, false);
                    break;
                }
                break;
            case 14:
                zr9 zr9Var = (zr9) obj;
                zr9Var.e.invalidate();
                as9 as9Var = zr9Var.w;
                int i5 = as9.u1;
                as9Var.b.invalidate();
                break;
            case 15:
                vt9 vt9Var = (vt9) obj;
                if (vt9Var.p0()) {
                    vt9Var.d.q(false);
                }
                vt9Var.F0();
                break;
            case 16:
                ((ut9) obj).U0();
                break;
            case 18:
                ((dg9) obj).run();
                break;
            case 20:
                uia uiaVar = (uia) obj;
                uiaVar.a1();
                if (uiaVar.m1.M1 && !uiaVar.c2) {
                    an.x1(uiaVar.b);
                    break;
                }
                break;
            case 21:
                lja ljaVar = (lja) obj;
                if (ljaVar.V0()) {
                    ljaVar.S1.a();
                    break;
                }
                break;
            case 22:
                ((oja) obj).U0();
                break;
            case 24:
                ela elaVar = (ela) obj;
                elaVar.a();
                elaVar.invalidate();
                break;
            case 25:
                jta jtaVar = (jta) obj;
                jtaVar.w0(false, true);
                jtaVar.x0();
                if (jtaVar.c.M1) {
                    an.x1(jtaVar.fragmentView);
                    break;
                }
                break;
            case 26:
                ((q1b) obj).A0();
                break;
            case 27:
                l2b l2bVar = (l2b) obj;
                if (recyclerView == l2bVar.K) {
                    l2bVar.V += i2;
                }
                if (l2bVar.T == null && l2bVar.U == 0) {
                    l2bVar.C();
                    break;
                }
                break;
            case 28:
                ((z8b) obj).R1.W();
                break;
            case 29:
                j9b j9bVar = (j9b) obj;
                View view2 = j9bVar.k2;
                FrameLayout frameLayout = j9bVar.f2;
                pn9 pn9Var2 = j9bVar.m1;
                for (int childCount = pn9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = pn9Var2.getChildAt(childCount);
                    int U = RecyclerView.U(childAt4);
                    if (U >= 0) {
                        if (U == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (U == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z = false;
                            }
                            if (j9bVar.p2 != z) {
                                j9bVar.p2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new hj8((byte) 13, (Object) j9bVar, z)).start();
                            }
                            j9bVar.D1 = f <= 0.0f ? 0 : an.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (U == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z = false;
                        }
                        if (j9bVar.p2 != z) {
                        }
                        j9bVar.D1 = f <= 0.0f ? 0 : an.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (j9bVar.p2 != z) {
                }
                j9bVar.D1 = f <= 0.0f ? 0 : an.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i) {
    }

    private final void e(RecyclerView recyclerView, int i, int i2) {
    }
}
