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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class no7 extends yf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ no7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yf9
    public final void a(RecyclerView recyclerView, int i) {
        re9 re9Var;
        a aVar;
        byte b = this.a;
        fu8 fu8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((po7) obj).P1.getEditText());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    bm.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bm.w1(((eh8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                wq8 wq8Var = (wq8) obj;
                qq8 qq8Var = wq8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = wq8Var.u1;
                    int i3 = wq8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && qq8Var.canScrollVertically(1) && (re9Var = (re9) qq8Var.L(0)) != null) {
                        View view = re9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            qq8Var.A0(0, view.getTop() - bm.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = bm.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    hf9 hf9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        hf9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = hf9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                ss8 ss8Var = (ss8) obj;
                if (i == 1) {
                    ss8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        fu8 fu8Var2 = (fu8) ss8Var.getChildAt(i4);
                        if (fu8Var == null || fu8Var2.a > fu8Var.a) {
                            fu8Var = fu8Var2;
                        }
                    }
                    if (fu8Var != null) {
                        ss8Var.G1(fu8Var, true);
                        ss8Var.m3 = false;
                        ss8Var.A0(0, fu8Var.getTop() - ((ss8Var.getMeasuredHeight() - fu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    ss8Var.H1();
                    break;
                } else {
                    bm.r(ss8Var.n3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((y79) obj).w = false;
                    break;
                }
                break;
            case 12:
                hf9 hf9Var2 = (hf9) obj;
                boolean z = hf9Var2.u2;
                if (i == 0) {
                    if (z) {
                        hf9Var2.u2 = false;
                        dv7.e().k(dv7.m1, 512);
                    }
                } else if (!z && hf9Var2.w1) {
                    hf9Var2.u2 = true;
                    dv7.e().k(101, 512);
                }
                if (i != 0 && hf9Var2.M1 != null) {
                    nw4 nw4Var = hf9Var2.d1;
                    if (nw4Var != null) {
                        bm.r(nw4Var);
                        hf9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        hf9Var2.L1.I(obtain);
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                    hf9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = hf9Var2.M1;
                    hf9Var2.r1(view2, 0.0f, 0.0f, false);
                    hf9Var2.M1 = null;
                    hf9Var2.u1(view2, null);
                    hf9Var2.O1 = false;
                }
                yf9 yf9Var = hf9Var2.Z0;
                if (yf9Var != null) {
                    yf9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                hf9Var2.J1 = z2;
                if (z2) {
                    hf9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    jl9 jl9Var = (jl9) obj;
                    if (jl9Var.f != null) {
                        int h = (nh0.h(jl9Var.E) - jl9Var.E) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f2 = jl9Var.x;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    jl9Var.f.B0(round, dv7.d3, t63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    bm.w1(((am9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                y3a y3aVar = (y3a) obj;
                if (i == 1) {
                    bm.w1(y3aVar.G.getCurrentFocus());
                }
                y3aVar.a();
                break;
            case 19:
                if (i == 0) {
                    q9a q9aVar = (q9a) obj;
                    if (q9aVar.Z1) {
                        q9aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    bm.w1(((raa) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                xba xbaVar = (xba) obj;
                if (i == 0) {
                    xbaVar.W = true;
                    xbaVar.invalidate();
                }
                if (i == 1) {
                    xbaVar.W = false;
                    jq jqVar = xbaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jqVar.c).cancel();
                        jqVar.c = null;
                    }
                    bm.w1(xbaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    tja tjaVar = (tja) obj;
                    if (tjaVar.F != null) {
                        eua euaVar = tjaVar.d;
                        if (euaVar == null || !euaVar.x()) {
                            float f4 = tjaVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                gic gicVar = tjaVar.c;
                                if (f4 >= 0.5f) {
                                    gicVar.A0(0, (int) (-(tjaVar.b0 - tjaVar.a0)), t63.h);
                                    break;
                                } else {
                                    gicVar.A0(0, (int) Math.ceil(tjaVar.a0 - tjaVar.c0), t63.h);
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
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    @Override // yf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        zl5 zl5Var;
        et3 et3Var;
        oe9 oe9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                ft7 ft7Var = (ft7) obj;
                if (!ft7Var.r && !ft7Var.s && ft7Var.w && ft7Var.a.g3.M0() >= ft7Var.a.h3.E.size() - 6) {
                    ft7Var.f0(false);
                    break;
                }
                break;
            case 3:
                eh8 eh8Var = (eh8) obj;
                if (eh8Var.K == null) {
                    int K0 = eh8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(eh8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > eh8Var.N.A() - 2 && !eh8Var.r && !eh8Var.s) {
                        eh8Var.i0(eh8Var.w, eh8Var.x, eh8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                xp8 xp8Var = (xp8) obj;
                if (i2 != 0 && (zl5Var = xp8Var.h) != null) {
                    zl5Var.a();
                }
                nnb nnbVar = xp8Var.R;
                if (nnbVar != null && nnbVar.s) {
                    lnb delegate = nnbVar.getDelegate();
                    if (delegate instanceof aq8) {
                        dxb dxbVar = xp8Var.c;
                        View G = dxbVar.G((aq8) delegate);
                        ig9 U = G != null ? dxbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = xp8Var.R.getDirection();
                            nnb nnbVar2 = xp8Var.R;
                            if (direction == 0) {
                                nnbVar2.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                nnbVar2.setTranslationY(view.getY());
                            }
                            ra6 ra6Var = xp8Var.d;
                            if (!ra6Var.c.h(view) || !ra6Var.d.h(view)) {
                                xp8Var.R.f();
                                break;
                            }
                        } else {
                            xp8Var.R.f();
                            break;
                        }
                    } else {
                        xp8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                wq8 wq8Var = (wq8) obj;
                if (wq8Var.h1.getChildCount() > 0) {
                    wq8Var.B0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (et3Var = premiumPreviewFragment.x0) != null) {
                    et3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 7:
                ss8 ss8Var = (ss8) obj;
                if (recyclerView.getScrollState() == 1) {
                    ss8Var.G1(null, true);
                }
                ss8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 9:
                xv8 xv8Var = (xv8) obj;
                if (!xv8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(xv8Var.b.M0() - xv8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && xv8Var.b.M0() >= b2 - 10) {
                        xv8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                y79 y79Var = (y79) obj;
                if (!y79Var.w) {
                    y79Var.h.a(y79Var.f(y79Var.c()), true);
                    break;
                }
                break;
            case 11:
                nc9 nc9Var = (nc9) obj;
                cv cvVar = nc9Var.b;
                int[] iArr = nc9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof lc9) {
                        ((lc9) childAt).h = min;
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
                    if (childAt2 instanceof lc9) {
                        ((lc9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < cvVar.getChildCount() - 1; i4++) {
                    View childAt3 = cvVar.getChildAt(i4);
                    if (childAt3 instanceof lc9) {
                        ((lc9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                nc9Var.invalidate();
                break;
            case 12:
                hf9 hf9Var = (hf9) obj;
                Rect rect = hf9Var.F1;
                yf9 yf9Var = hf9Var.Z0;
                if (yf9Var != null) {
                    yf9Var.b(recyclerView, i, i2);
                }
                if (hf9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    pg0 pg0Var = hf9Var.C1;
                    if (pg0Var != null) {
                        pg0Var.setBounds(rect);
                    }
                    hf9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                hf9Var.Q0(false);
                if (i2 != 0 && (oe9Var = hf9Var.e1) != null) {
                    oe9Var.c();
                }
                se9 se9Var = hf9Var.T1;
                if (se9Var != null) {
                    hf9Var.k1(se9Var, 700, false);
                    break;
                }
                break;
            case 13:
                sj9 sj9Var = (sj9) obj;
                sj9Var.e.invalidate();
                tj9 tj9Var = sj9Var.w;
                int i5 = tj9.r1;
                tj9Var.b.invalidate();
                break;
            case 14:
                jl9 jl9Var = (jl9) obj;
                if (jl9Var.g0()) {
                    jl9Var.d.r(false);
                }
                jl9Var.u0();
                break;
            case 15:
                ((il9) obj).T0();
                break;
            case 17:
                ((wd8) obj).run();
                break;
            case 19:
                q9a q9aVar = (q9a) obj;
                q9aVar.Z0();
                if (q9aVar.j1.J1 && !q9aVar.Z1) {
                    bm.w1(q9aVar.b);
                    break;
                }
                break;
            case 20:
                faa faaVar = (faa) obj;
                if (faaVar.U0()) {
                    faaVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((iaa) obj).T0();
                break;
            case 23:
                xba xbaVar = (xba) obj;
                xbaVar.a();
                xbaVar.invalidate();
                break;
            case 24:
                tja tjaVar = (tja) obj;
                tjaVar.o0(false, true);
                tjaVar.p0();
                if (tjaVar.c.J1) {
                    bm.w1(tjaVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((jsa) obj).z0();
                break;
            case 26:
                cta ctaVar = (cta) obj;
                if (recyclerView == ctaVar.H) {
                    ctaVar.S += i2;
                }
                if (ctaVar.Q == null && ctaVar.R == 0) {
                    ctaVar.C();
                    break;
                }
                break;
            case 27:
                ((gza) obj).O1.W();
                break;
            case 28:
                qza qzaVar = (qza) obj;
                View view2 = qzaVar.h2;
                FrameLayout frameLayout = qzaVar.c2;
                hf9 hf9Var2 = qzaVar.j1;
                for (int childCount = hf9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = hf9Var2.getChildAt(childCount);
                    int S = RecyclerView.S(childAt4);
                    if (S >= 0) {
                        if (S == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (S == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z = false;
                            }
                            if (qzaVar.m2 != z) {
                                qzaVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new lb8((byte) 14, (Object) qzaVar, z)).start();
                            }
                            qzaVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (S == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z = false;
                        }
                        if (qzaVar.m2 != z) {
                        }
                        qzaVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (qzaVar.m2 != z) {
                }
                qzaVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((h3b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
