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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lk7 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        eo9 eo9Var;
        a aVar;
        byte b = this.a;
        g39 g39Var = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    cn.x1(((kw7) obj).S1.getEditText());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    cn.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    cn.x1(((gq8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                wz8 wz8Var = (wz8) obj;
                qz8 qz8Var = wz8Var.k1;
                if (i == 0) {
                    int M = cn.M(13.0f);
                    int i2 = wz8Var.x1;
                    int i3 = wz8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && qz8Var.canScrollVertically(1) && (eo9Var = (eo9) qz8Var.N(0)) != null) {
                        View view = eo9Var.a;
                        if (view.getTop() > cn.M(7.0f)) {
                            qz8Var.C0(0, view.getTop() - cn.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = cn.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.j0;
                    uo9 uo9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        uo9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = uo9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                t19 t19Var = (t19) obj;
                if (i == 1) {
                    t19Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        g39 g39Var2 = (g39) t19Var.getChildAt(i4);
                        if (g39Var == null || g39Var2.a > g39Var.a) {
                            g39Var = g39Var2;
                        }
                    }
                    if (g39Var != null) {
                        t19Var.H1(g39Var, true);
                        t19Var.o3 = false;
                        t19Var.C0(0, g39Var.getTop() - ((t19Var.getMeasuredHeight() - g39Var.getMeasuredHeight()) / 2), cn.H);
                    }
                    t19Var.I1();
                    break;
                } else {
                    cn.r(t19Var.p3);
                    break;
                }
            case 11:
                if (i == 0) {
                    ((kh9) obj).w = false;
                    break;
                }
                break;
            case 13:
                uo9 uo9Var2 = (uo9) obj;
                boolean z = uo9Var2.x2;
                if (i == 0) {
                    if (z) {
                        uo9Var2.x2 = false;
                        j38.e().k(j38.m1, 512);
                    }
                } else if (!z && uo9Var2.z1) {
                    uo9Var2.x2 = true;
                    j38.e().k(101, 512);
                }
                if (i != 0 && uo9Var2.P1 != null) {
                    k25 k25Var = uo9Var2.g1;
                    if (k25Var != null) {
                        cn.r(k25Var);
                        uo9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        uo9Var2.O1.u(obtain);
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    uo9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = uo9Var2.P1;
                    uo9Var2.s1(view2, 0.0f, 0.0f, false);
                    uo9Var2.P1 = null;
                    uo9Var2.v1(view2, null);
                    uo9Var2.R1 = false;
                }
                lp9 lp9Var = uo9Var2.c1;
                if (lp9Var != null) {
                    lp9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                uo9Var2.M1 = z2;
                if (z2) {
                    uo9Var2.N1 = true;
                    break;
                }
                break;
            case 15:
                if (i == 0) {
                    zu9 zu9Var = (zu9) obj;
                    if (zu9Var.h != null) {
                        int h = (zi0.h(zu9Var.J) - zu9Var.J) - ((a.getCurrentActionBarHeight() - cn.M(46.0f)) / 2);
                        float f2 = zu9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    zu9Var.h.D0(round, j38.d3, m93.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 17:
                if (i == 1) {
                    cn.x1(((rv9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 19:
                gea geaVar = (gea) obj;
                if (i == 1) {
                    cn.x1(geaVar.J.getCurrentFocus());
                }
                geaVar.a();
                break;
            case 20:
                if (i == 0) {
                    cka ckaVar = (cka) obj;
                    if (ckaVar.c2) {
                        ckaVar.c2 = false;
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    cn.x1(((gla) obj).S1.getEditText());
                    break;
                }
                break;
            case 24:
                mma mmaVar = (mma) obj;
                if (i == 0) {
                    mmaVar.c0 = true;
                    mmaVar.invalidate();
                }
                if (i == 1) {
                    mmaVar.c0 = false;
                    lr lrVar = mmaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) lrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) lrVar.c).cancel();
                        lrVar.c = null;
                    }
                    cn.x1(mmaVar);
                    break;
                }
                break;
            case 25:
                if (i == 0) {
                    rua ruaVar = (rua) obj;
                    if (ruaVar.I != null) {
                        c5b c5bVar = ruaVar.d;
                        if (c5bVar == null || !c5bVar.x()) {
                            float f4 = ruaVar.c0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                yuc yucVar = ruaVar.c;
                                if (f4 >= 0.5f) {
                                    yucVar.C0(0, (int) (-(ruaVar.e0 - ruaVar.d0)), m93.h);
                                    break;
                                } else {
                                    yucVar.C0(0, (int) Math.ceil(ruaVar.d0 - ruaVar.f0), m93.h);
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
    @Override // lp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xs5 xs5Var;
        qx3 qx3Var;
        bo9 bo9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int K0 = qk7Var.h.K0();
                int abs = K0 != -1 ? Math.abs(qk7Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !qk7Var.Z && !qk7Var.I && !qk7Var.y.isEmpty() && K0 + abs >= b2 - 5 && qk7Var.H) {
                    qk7Var.o0();
                    break;
                }
                break;
            case 2:
                i18 i18Var = (i18) obj;
                if (!i18Var.r && !i18Var.s && i18Var.w && i18Var.a.i3.M0() >= i18Var.a.j3.H.size() - 6) {
                    i18Var.m0(false);
                    break;
                }
                break;
            case 4:
                gq8 gq8Var = (gq8) obj;
                if (gq8Var.N == null) {
                    int K02 = gq8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(gq8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > gq8Var.Q.A() - 2 && !gq8Var.r && !gq8Var.s) {
                        gq8Var.p0(gq8Var.w, gq8Var.x, gq8Var.a, true);
                        break;
                    }
                }
                break;
            case 5:
                xy8 xy8Var = (xy8) obj;
                if (i2 != 0 && (xs5Var = xy8Var.h) != null) {
                    xs5Var.a();
                }
                izb izbVar = xy8Var.U;
                if (izbVar != null && izbVar.s) {
                    gzb delegate = izbVar.getDelegate();
                    if (delegate instanceof az8) {
                        b9c b9cVar = xy8Var.c;
                        View I = b9cVar.I((az8) delegate);
                        vp9 W = I != null ? b9cVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = xy8Var.U.getDirection();
                            izb izbVar2 = xy8Var.U;
                            if (direction == 0) {
                                izbVar2.setTranslationY((view.getY() - cn.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                izbVar2.setTranslationY(view.getY());
                            }
                            di6 di6Var = xy8Var.d;
                            if (!di6Var.c.e(view) || !di6Var.d.e(view)) {
                                xy8Var.U.f();
                                break;
                            }
                        } else {
                            xy8Var.U.f();
                            break;
                        }
                    } else {
                        xy8Var.U.f();
                        break;
                    }
                }
                break;
            case 6:
                wz8 wz8Var = (wz8) obj;
                if (wz8Var.k1.getChildCount() > 0) {
                    wz8Var.C0();
                    break;
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (qx3Var = premiumPreviewFragment.A0) != null) {
                    qx3Var.f(i, i2);
                    premiumPreviewFragment.u0();
                    break;
                }
                break;
            case 8:
                t19 t19Var = (t19) obj;
                if (recyclerView.getScrollState() == 1) {
                    t19Var.H1(null, true);
                }
                t19Var.invalidate();
                break;
            case 9:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 10:
                z49 z49Var = (z49) obj;
                if (!z49Var.getMessagesController().E0) {
                    int abs3 = Math.abs(z49Var.b.M0() - z49Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && z49Var.b.M0() >= b3 - 10) {
                        z49Var.getMessagesController().G0(false);
                        break;
                    }
                }
                break;
            case 11:
                kh9 kh9Var = (kh9) obj;
                if (!kh9Var.w) {
                    kh9Var.h.a(kh9Var.f(kh9Var.c()), true);
                    break;
                }
                break;
            case 12:
                bm9 bm9Var = (bm9) obj;
                ew ewVar = bm9Var.b;
                int[] iArr = bm9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof zl9) {
                        ((zl9) childAt).h = min;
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
                    if (childAt2 instanceof zl9) {
                        ((zl9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < ewVar.getChildCount() - 1; i4++) {
                    View childAt3 = ewVar.getChildAt(i4);
                    if (childAt3 instanceof zl9) {
                        ((zl9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                bm9Var.invalidate();
                break;
            case 13:
                uo9 uo9Var = (uo9) obj;
                Rect rect = uo9Var.I1;
                lp9 lp9Var = uo9Var.c1;
                if (lp9Var != null) {
                    lp9Var.b(recyclerView, i, i2);
                }
                if (uo9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    l4a l4aVar = uo9Var.F1;
                    if (l4aVar != null) {
                        l4aVar.setBounds(rect);
                    }
                    uo9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                uo9Var.S0(false);
                if (i2 != 0 && (bo9Var = uo9Var.h1) != null) {
                    bo9Var.c();
                }
                fo9 fo9Var = uo9Var.W1;
                if (fo9Var != null) {
                    uo9Var.l1(fo9Var, 700, false);
                    break;
                }
                break;
            case 14:
                ft9 ft9Var = (ft9) obj;
                ft9Var.e.invalidate();
                gt9 gt9Var = ft9Var.w;
                int i5 = gt9.u1;
                gt9Var.b.invalidate();
                break;
            case 15:
                zu9 zu9Var = (zu9) obj;
                if (zu9Var.q0()) {
                    zu9Var.d.q(false);
                }
                zu9Var.J0();
                break;
            case 16:
                ((yu9) obj).U0();
                break;
            case 18:
                ((dd9) obj).run();
                break;
            case 20:
                cka ckaVar = (cka) obj;
                ckaVar.a1();
                if (ckaVar.m1.M1 && !ckaVar.c2) {
                    cn.x1(ckaVar.b);
                    break;
                }
                break;
            case 21:
                tka tkaVar = (tka) obj;
                if (tkaVar.V0()) {
                    tkaVar.S1.a();
                    break;
                }
                break;
            case 22:
                ((xka) obj).U0();
                break;
            case 24:
                mma mmaVar = (mma) obj;
                mmaVar.a();
                mmaVar.invalidate();
                break;
            case 25:
                rua ruaVar = (rua) obj;
                ruaVar.w0(false, true);
                ruaVar.x0();
                if (ruaVar.c.M1) {
                    cn.x1(ruaVar.fragmentView);
                    break;
                }
                break;
            case 26:
                ((x2b) obj).A0();
                break;
            case 27:
                s3b s3bVar = (s3b) obj;
                if (recyclerView == s3bVar.K) {
                    s3bVar.V += i2;
                }
                if (s3bVar.T == null && s3bVar.U == 0) {
                    s3bVar.C();
                    break;
                }
                break;
            case 28:
                ((fab) obj).R1.W();
                break;
            case 29:
                pab pabVar = (pab) obj;
                View view2 = pabVar.k2;
                FrameLayout frameLayout = pabVar.f2;
                uo9 uo9Var2 = pabVar.m1;
                for (int childCount = uo9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = uo9Var2.getChildAt(childCount);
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
                            if (pabVar.p2 != z) {
                                pabVar.p2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new ad8((byte) 14, (Object) pabVar, z)).start();
                            }
                            pabVar.D1 = f <= 0.0f ? 0 : cn.M(6.0f);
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
                        if (pabVar.p2 != z) {
                        }
                        pabVar.D1 = f <= 0.0f ? 0 : cn.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (pabVar.p2 != z) {
                }
                pabVar.D1 = f <= 0.0f ? 0 : cn.M(6.0f);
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
