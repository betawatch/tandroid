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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eq7 extends si9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eq7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // si9
    public final void a(RecyclerView recyclerView, int i) {
        lh9 lh9Var;
        a aVar;
        byte b = this.a;
        sw8 sw8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.x1(((gq7) obj).P1.getEditText());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    bm.x1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bm.x1(((rj8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                it8 it8Var = (it8) obj;
                ct8 ct8Var = it8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = it8Var.u1;
                    int i3 = it8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && ct8Var.canScrollVertically(1) && (lh9Var = (lh9) ct8Var.N(0)) != null) {
                        View view = lh9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            ct8Var.C0(0, view.getTop() - bm.M(7.0f), null);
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
                    bi9 bi9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        bi9Var.C0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = bi9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                fv8 fv8Var = (fv8) obj;
                if (i == 1) {
                    fv8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        sw8 sw8Var2 = (sw8) fv8Var.getChildAt(i4);
                        if (sw8Var == null || sw8Var2.a > sw8Var.a) {
                            sw8Var = sw8Var2;
                        }
                    }
                    if (sw8Var != null) {
                        fv8Var.H1(sw8Var, true);
                        fv8Var.l3 = false;
                        fv8Var.C0(0, sw8Var.getTop() - ((fv8Var.getMeasuredHeight() - sw8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    fv8Var.I1();
                    break;
                } else {
                    bm.r(fv8Var.m3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((qa9) obj).w = false;
                    break;
                }
                break;
            case 12:
                bi9 bi9Var2 = (bi9) obj;
                boolean z = bi9Var2.u2;
                if (i == 0) {
                    if (z) {
                        bi9Var2.u2 = false;
                        xw7.e().k(xw7.m1, 512);
                    }
                } else if (!z && bi9Var2.w1) {
                    bi9Var2.u2 = true;
                    xw7.e().k(101, 512);
                }
                if (i != 0 && bi9Var2.M1 != null) {
                    ix4 ix4Var = bi9Var2.d1;
                    if (ix4Var != null) {
                        bm.r(ix4Var);
                        bi9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        bi9Var2.L1.P(obtain);
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                    bi9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = bi9Var2.M1;
                    bi9Var2.s1(view2, 0.0f, 0.0f, false);
                    bi9Var2.M1 = null;
                    bi9Var2.v1(view2, null);
                    bi9Var2.O1 = false;
                }
                si9 si9Var = bi9Var2.Z0;
                if (si9Var != null) {
                    si9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                bi9Var2.J1 = z2;
                if (z2) {
                    bi9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    ho9 ho9Var = (ho9) obj;
                    if (ho9Var.h != null) {
                        int h = (oh0.h(ho9Var.G) - ho9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f2 = ho9Var.E;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    ho9Var.h.D0(round, xw7.d3, a73.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    bm.x1(((yo9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                w6a w6aVar = (w6a) obj;
                if (i == 1) {
                    bm.x1(w6aVar.G.getCurrentFocus());
                }
                w6aVar.a();
                break;
            case 19:
                if (i == 0) {
                    oca ocaVar = (oca) obj;
                    if (ocaVar.Z1) {
                        ocaVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    bm.x1(((pda) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                wea weaVar = (wea) obj;
                if (i == 0) {
                    weaVar.W = true;
                    weaVar.invalidate();
                }
                if (i == 1) {
                    weaVar.W = false;
                    kq kqVar = weaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.x1(weaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    bna bnaVar = (bna) obj;
                    if (bnaVar.F != null) {
                        kxa kxaVar = bnaVar.d;
                        if (kxaVar == null || !kxaVar.x()) {
                            float f4 = bnaVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                pmc pmcVar = bnaVar.c;
                                if (f4 >= 0.5f) {
                                    pmcVar.C0(0, (int) (-(bnaVar.b0 - bnaVar.a0)), a73.h);
                                    break;
                                } else {
                                    pmcVar.C0(0, (int) Math.ceil(bnaVar.a0 - bnaVar.c0), a73.h);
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
    @Override // si9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        jn5 jn5Var;
        wt3 wt3Var;
        ih9 ih9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                yu7 yu7Var = (yu7) obj;
                if (!yu7Var.r && !yu7Var.s && yu7Var.w && yu7Var.a.f3.M0() >= yu7Var.a.g3.E.size() - 6) {
                    yu7Var.f0(false);
                    break;
                }
                break;
            case 3:
                rj8 rj8Var = (rj8) obj;
                if (rj8Var.K == null) {
                    int K0 = rj8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(rj8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > rj8Var.N.A() - 2 && !rj8Var.r && !rj8Var.s) {
                        rj8Var.i0(rj8Var.w, rj8Var.x, rj8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                js8 js8Var = (js8) obj;
                if (i2 != 0 && (jn5Var = js8Var.h) != null) {
                    jn5Var.a();
                }
                nrb nrbVar = js8Var.R;
                if (nrbVar != null && nrbVar.s) {
                    lrb delegate = nrbVar.getDelegate();
                    if (delegate instanceof ms8) {
                        f1c f1cVar = js8Var.c;
                        View I = f1cVar.I((ms8) delegate);
                        cj9 W = I != null ? f1cVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = js8Var.R.getDirection();
                            nrb nrbVar2 = js8Var.R;
                            if (direction == 0) {
                                nrbVar2.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                nrbVar2.setTranslationY(view.getY());
                            }
                            cc6 cc6Var = js8Var.d;
                            if (!cc6Var.c.c(view) || !cc6Var.d.c(view)) {
                                js8Var.R.f();
                                break;
                            }
                        } else {
                            js8Var.R.f();
                            break;
                        }
                    } else {
                        js8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                it8 it8Var = (it8) obj;
                if (it8Var.h1.getChildCount() > 0) {
                    it8Var.C0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (wt3Var = premiumPreviewFragment.x0) != null) {
                    wt3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 7:
                fv8 fv8Var = (fv8) obj;
                if (recyclerView.getScrollState() == 1) {
                    fv8Var.H1(null, true);
                }
                fv8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).Q0();
                break;
            case 9:
                iy8 iy8Var = (iy8) obj;
                if (!iy8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(iy8Var.b.M0() - iy8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && iy8Var.b.M0() >= b2 - 10) {
                        iy8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                qa9 qa9Var = (qa9) obj;
                if (!qa9Var.w) {
                    qa9Var.h.a(qa9Var.f(qa9Var.c()), true);
                    break;
                }
                break;
            case 11:
                hf9 hf9Var = (hf9) obj;
                cv cvVar = hf9Var.b;
                int[] iArr = hf9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof ff9) {
                        ((ff9) childAt).h = min;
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
                    if (childAt2 instanceof ff9) {
                        ((ff9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < cvVar.getChildCount() - 1; i4++) {
                    View childAt3 = cvVar.getChildAt(i4);
                    if (childAt3 instanceof ff9) {
                        ((ff9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                hf9Var.invalidate();
                break;
            case 12:
                bi9 bi9Var = (bi9) obj;
                Rect rect = bi9Var.F1;
                si9 si9Var = bi9Var.Z0;
                if (si9Var != null) {
                    si9Var.b(recyclerView, i, i2);
                }
                if (bi9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    tx9 tx9Var = bi9Var.C1;
                    if (tx9Var != null) {
                        tx9Var.setBounds(rect);
                    }
                    bi9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                bi9Var.S0(false);
                if (i2 != 0 && (ih9Var = bi9Var.e1) != null) {
                    ih9Var.c();
                }
                mh9 mh9Var = bi9Var.T1;
                if (mh9Var != null) {
                    bi9Var.l1(mh9Var, 700, false);
                    break;
                }
                break;
            case 13:
                lm9 lm9Var = (lm9) obj;
                lm9Var.e.invalidate();
                mm9 mm9Var = lm9Var.w;
                int i5 = mm9.r1;
                mm9Var.b.invalidate();
                break;
            case 14:
                ho9 ho9Var = (ho9) obj;
                if (ho9Var.j0()) {
                    ho9Var.d.q(false);
                }
                ho9Var.C0();
                break;
            case 15:
                ((go9) obj).U0();
                break;
            case 17:
                ((za9) obj).run();
                break;
            case 19:
                oca ocaVar = (oca) obj;
                ocaVar.a1();
                if (ocaVar.j1.J1 && !ocaVar.Z1) {
                    bm.x1(ocaVar.b);
                    break;
                }
                break;
            case 20:
                dda ddaVar = (dda) obj;
                if (ddaVar.V0()) {
                    ddaVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((gda) obj).U0();
                break;
            case 23:
                wea weaVar = (wea) obj;
                weaVar.a();
                weaVar.invalidate();
                break;
            case 24:
                bna bnaVar = (bna) obj;
                bnaVar.p0(false, true);
                bnaVar.q0();
                if (bnaVar.c.J1) {
                    bm.x1(bnaVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((hva) obj).A0();
                break;
            case 26:
                bwa bwaVar = (bwa) obj;
                if (recyclerView == bwaVar.H) {
                    bwaVar.S += i2;
                }
                if (bwaVar.Q == null && bwaVar.R == 0) {
                    bwaVar.C();
                    break;
                }
                break;
            case 27:
                ((k2b) obj).O1.W();
                break;
            case 28:
                u2b u2bVar = (u2b) obj;
                View view2 = u2bVar.h2;
                FrameLayout frameLayout = u2bVar.c2;
                bi9 bi9Var2 = u2bVar.j1;
                for (int childCount = bi9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = bi9Var2.getChildAt(childCount);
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
                            if (u2bVar.m2 != z) {
                                u2bVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new n68((byte) 15, (Object) u2bVar, z)).start();
                            }
                            u2bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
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
                        if (u2bVar.m2 != z) {
                        }
                        u2bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (u2bVar.m2 != z) {
                }
                u2bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((o6b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
