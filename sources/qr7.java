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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qr7 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qr7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        dd9 dd9Var;
        a aVar;
        byte b = this.a;
        ss8 ss8Var = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    pl.v1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    pl.v1(((sf8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 4:
                jp8 jp8Var = (jp8) obj;
                dp8 dp8Var = jp8Var.h1;
                if (i == 0) {
                    int M = pl.M(13.0f);
                    int i2 = jp8Var.u1;
                    int i3 = jp8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && dp8Var.canScrollVertically(1) && (dd9Var = (dd9) dp8Var.L(0)) != null) {
                        View view = dd9Var.a;
                        if (view.getTop() > pl.M(7.0f)) {
                            dp8Var.A0(0, view.getTop() - pl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = pl.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    td9 td9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        td9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = td9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                gr8 gr8Var = (gr8) obj;
                if (i == 1) {
                    gr8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        ss8 ss8Var2 = (ss8) gr8Var.getChildAt(i4);
                        if (ss8Var == null || ss8Var2.a > ss8Var.a) {
                            ss8Var = ss8Var2;
                        }
                    }
                    if (ss8Var != null) {
                        gr8Var.F1(ss8Var, true);
                        gr8Var.l3 = false;
                        gr8Var.A0(0, ss8Var.getTop() - ((gr8Var.getMeasuredHeight() - ss8Var.getMeasuredHeight()) / 2), pl.H);
                    }
                    gr8Var.G1();
                    break;
                } else {
                    pl.r(gr8Var.m3);
                    break;
                }
                break;
            case 9:
                if (i == 0) {
                    ((j69) obj).w = false;
                    break;
                }
                break;
            case 11:
                td9 td9Var2 = (td9) obj;
                boolean z = td9Var2.u2;
                if (i == 0) {
                    if (z) {
                        td9Var2.u2 = false;
                        rt7.e().k(rt7.m1, 512);
                    }
                } else if (!z && td9Var2.w1) {
                    td9Var2.u2 = true;
                    rt7.e().k(101, 512);
                }
                if (i != 0 && td9Var2.M1 != null) {
                    dw4 dw4Var = td9Var2.d1;
                    if (dw4Var != null) {
                        pl.r(dw4Var);
                        td9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        td9Var2.L1.E(obtain);
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    td9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = td9Var2.M1;
                    td9Var2.q1(view2, 0.0f, 0.0f, false);
                    td9Var2.M1 = null;
                    td9Var2.t1(view2, null);
                    td9Var2.O1 = false;
                }
                ke9 ke9Var = td9Var2.Z0;
                if (ke9Var != null) {
                    ke9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                td9Var2.J1 = z2;
                if (z2) {
                    td9Var2.K1 = true;
                    break;
                }
                break;
            case 15:
                if (i == 1) {
                    pl.v1(((vk9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 17:
                r2a r2aVar = (r2a) obj;
                if (i == 1) {
                    pl.v1(r2aVar.G.getCurrentFocus());
                }
                r2aVar.a();
                break;
            case 18:
                if (i == 0) {
                    k8a k8aVar = (k8a) obj;
                    if (k8aVar.Z1) {
                        k8aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 21:
                if (i == 1) {
                    pl.v1(((l9a) obj).P1.getEditText());
                    break;
                }
                break;
            case 22:
                raa raaVar = (raa) obj;
                if (i == 0) {
                    raaVar.W = true;
                    raaVar.invalidate();
                }
                if (i == 1) {
                    raaVar.W = false;
                    xp xpVar = raaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) xpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) xpVar.c).cancel();
                        xpVar.c = null;
                    }
                    pl.v1(raaVar);
                    break;
                }
                break;
            case 23:
                if (i == 0) {
                    nia niaVar = (nia) obj;
                    if (niaVar.F != null) {
                        usa usaVar = niaVar.d;
                        if (usaVar == null || !usaVar.x()) {
                            float f2 = niaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                fhc fhcVar = niaVar.c;
                                if (f2 >= 0.5f) {
                                    fhcVar.A0(0, (int) (-(niaVar.a0 - niaVar.Z)), j63.h);
                                    break;
                                } else {
                                    fhcVar.A0(0, (int) Math.ceil(niaVar.Z - niaVar.b0), j63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
    
        if (r10.M() != false) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    @Override // ke9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pk5 pk5Var;
        ws3 ws3Var;
        ad9 ad9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        nsa nsaVar;
        byte b = this.a;
        boolean z = true;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                sr7 sr7Var = (sr7) obj;
                if (!sr7Var.r && !sr7Var.s && sr7Var.w && sr7Var.a.f3.M0() >= sr7Var.a.g3.E.size() - 6) {
                    sr7Var.f0(false);
                    break;
                }
                break;
            case 2:
                sf8 sf8Var = (sf8) obj;
                if (sf8Var.K == null) {
                    int K0 = sf8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(sf8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > sf8Var.N.A() - 2 && !sf8Var.r && !sf8Var.s) {
                        sf8Var.i0(sf8Var.w, sf8Var.x, sf8Var.a, true);
                        break;
                    }
                }
                break;
            case 3:
                jo8 jo8Var = (jo8) obj;
                if (i2 != 0 && (pk5Var = jo8Var.h) != null) {
                    pk5Var.a();
                }
                jmb jmbVar = jo8Var.R;
                if (jmbVar != null && jmbVar.s) {
                    hmb delegate = jmbVar.getDelegate();
                    if (delegate instanceof mo8) {
                        bwb bwbVar = jo8Var.c;
                        View G = bwbVar.G((mo8) delegate);
                        ue9 U = G != null ? bwbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = jo8Var.R.getDirection();
                            jmb jmbVar2 = jo8Var.R;
                            if (direction == 0) {
                                jmbVar2.setTranslationY((view.getY() - pl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                jmbVar2.setTranslationY(view.getY());
                            }
                            g96 g96Var = jo8Var.d;
                            if (!g96Var.c.c(view) || !g96Var.d.c(view)) {
                                jo8Var.R.f();
                                break;
                            }
                        } else {
                            jo8Var.R.f();
                            break;
                        }
                    } else {
                        jo8Var.R.f();
                        break;
                    }
                }
                break;
            case 4:
                jp8 jp8Var = (jp8) obj;
                if (jp8Var.h1.getChildCount() > 0) {
                    jp8Var.B0();
                    break;
                }
                break;
            case 5:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (ws3Var = premiumPreviewFragment.x0) != null) {
                    ws3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 6:
                gr8 gr8Var = (gr8) obj;
                if (recyclerView.getScrollState() == 1) {
                    gr8Var.F1(null, true);
                }
                gr8Var.invalidate();
                break;
            case 7:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 8:
                mu8 mu8Var = (mu8) obj;
                if (!mu8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(mu8Var.b.M0() - mu8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && mu8Var.b.M0() >= b2 - 10) {
                        mu8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 9:
                j69 j69Var = (j69) obj;
                if (!j69Var.w) {
                    j69Var.h.a(j69Var.f(j69Var.c()), true);
                    break;
                }
                break;
            case 10:
                za9 za9Var = (za9) obj;
                su suVar = za9Var.b;
                int[] iArr = za9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof xa9) {
                        ((xa9) childAt).h = min;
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
                    if (childAt2 instanceof xa9) {
                        ((xa9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < suVar.getChildCount() - 1; i4++) {
                    View childAt3 = suVar.getChildAt(i4);
                    if (childAt3 instanceof xa9) {
                        ((xa9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                za9Var.invalidate();
                break;
            case 11:
                td9 td9Var = (td9) obj;
                Rect rect = td9Var.F1;
                ke9 ke9Var = td9Var.Z0;
                if (ke9Var != null) {
                    ke9Var.b(recyclerView, i, i2);
                }
                if (td9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    fg0 fg0Var = td9Var.C1;
                    if (fg0Var != null) {
                        fg0Var.setBounds(rect);
                    }
                    td9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                td9Var.P0(false);
                if (i2 != 0 && (ad9Var = td9Var.e1) != null) {
                    ad9Var.c();
                }
                ed9 ed9Var = td9Var.T1;
                if (ed9Var != null) {
                    td9Var.j1(ed9Var, 700, false);
                    break;
                }
                break;
            case 12:
                ci9 ci9Var = (ci9) obj;
                ci9Var.e.invalidate();
                di9 di9Var = ci9Var.w;
                int i5 = di9.r1;
                di9Var.b.invalidate();
                break;
            case 13:
                ek9 ek9Var = (ek9) obj;
                if (ek9Var.b0()) {
                    ek9Var.e.o(false);
                    break;
                }
                break;
            case 14:
                ((dk9) obj).T0();
                break;
            case 16:
                ((bc8) obj).run();
                break;
            case 18:
                k8a k8aVar = (k8a) obj;
                k8aVar.Z0();
                if (k8aVar.j1.J1 && !k8aVar.Z1) {
                    pl.v1(k8aVar.b);
                    break;
                }
                break;
            case 19:
                z8a z8aVar = (z8a) obj;
                if (z8aVar.U0()) {
                    z8aVar.P1.a();
                    break;
                }
                break;
            case 20:
                ((c9a) obj).T0();
                break;
            case 22:
                raa raaVar = (raa) obj;
                raaVar.a();
                raaVar.invalidate();
                break;
            case 23:
                nia niaVar = (nia) obj;
                niaVar.o0(false, true);
                niaVar.p0();
                if (niaVar.c.J1) {
                    pl.v1(niaVar.fragmentView);
                    break;
                }
                break;
            case 24:
                ((ara) obj).z0();
                break;
            case 25:
                tra traVar = (tra) obj;
                if (recyclerView == traVar.H) {
                    traVar.S += i2;
                }
                if (traVar.Q == null && traVar.R == 0) {
                    traVar.C();
                    break;
                }
                break;
            case 26:
                ((bya) obj).O1.W();
                break;
            case 27:
                mya myaVar = (mya) obj;
                View view2 = myaVar.h2;
                FrameLayout frameLayout = myaVar.c2;
                td9 td9Var2 = myaVar.j1;
                for (int childCount = td9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = td9Var2.getChildAt(childCount);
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
                            if (myaVar.m2 != z) {
                                myaVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new z98((byte) 14, (Object) myaVar, z)).start();
                            }
                            myaVar.A1 = f <= 0.0f ? 0 : pl.M(6.0f);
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
                        if (myaVar.m2 != z) {
                        }
                        myaVar.A1 = f <= 0.0f ? 0 : pl.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (myaVar.m2 != z) {
                }
                myaVar.A1 = f <= 0.0f ? 0 : pl.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 28:
                ((d2b) obj).P1.c();
                break;
            case 29:
                t6b t6bVar = (t6b) obj;
                dn0 dn0Var = t6bVar.Y;
                if (!t6bVar.c.canScrollVertically(-1)) {
                    nsaVar = ((e) t6bVar).simpleActionBar;
                    break;
                }
                z2 = true;
                dn0Var.a(z2, true);
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
