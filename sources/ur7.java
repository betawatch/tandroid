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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ur7 extends na9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ur7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // na9
    public final void a(RecyclerView recyclerView, int i) {
        e99 e99Var;
        a aVar;
        byte b = this.a;
        po8 po8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    hm.t1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    hm.t1(((sb8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                gl8 gl8Var = (gl8) obj;
                al8 al8Var = gl8Var.l1;
                if (i == 0) {
                    int L = hm.L(13.0f);
                    int i2 = gl8Var.y1;
                    int i3 = gl8Var.t0;
                    if (((i2 - i3) - L) + i3 < a.getCurrentActionBarHeight() && al8Var.canScrollVertically(1) && (e99Var = (e99) al8Var.L(0)) != null) {
                        View view = e99Var.a;
                        if (view.getTop() > hm.L(7.0f)) {
                            al8Var.y0(0, view.getTop() - hm.L(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int L2 = hm.L(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    u99 u99Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        u99Var.y0(0, premiumPreviewFragment.d0 - L2, null);
                        break;
                    } else {
                        View m = u99Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.y0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                dn8 dn8Var = (dn8) obj;
                if (i == 1) {
                    dn8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        po8 po8Var2 = (po8) dn8Var.getChildAt(i4);
                        if (po8Var == null || po8Var2.a > po8Var.a) {
                            po8Var = po8Var2;
                        }
                    }
                    if (po8Var != null) {
                        dn8Var.B1(po8Var, true);
                        dn8Var.l3 = false;
                        dn8Var.y0(0, po8Var.getTop() - ((dn8Var.getMeasuredHeight() - po8Var.getMeasuredHeight()) / 2), hm.H);
                    }
                    dn8Var.C1();
                    break;
                } else {
                    hm.r(dn8Var.m3);
                    break;
                }
                break;
            case 8:
                if (i == 0) {
                    ((g29) obj).w = false;
                    break;
                }
                break;
            case 10:
                u99 u99Var2 = (u99) obj;
                boolean z = u99Var2.u2;
                if (i == 0) {
                    if (z) {
                        u99Var2.u2 = false;
                        op7.e().k(100, 512);
                    }
                } else if (!z && u99Var2.w1) {
                    u99Var2.u2 = true;
                    op7.e().k(99, 512);
                }
                if (i != 0 && u99Var2.M1 != null) {
                    eu4 eu4Var = u99Var2.d1;
                    if (eu4Var != null) {
                        hm.r(eu4Var);
                        u99Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        u99Var2.L1.F(obtain);
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                    u99Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = u99Var2.M1;
                    u99Var2.m1(view2, 0.0f, 0.0f, false);
                    u99Var2.M1 = null;
                    u99Var2.p1(view2, null);
                    u99Var2.O1 = false;
                }
                na9 na9Var = u99Var2.Z0;
                if (na9Var != null) {
                    na9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                u99Var2.J1 = z2;
                if (z2) {
                    u99Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 1) {
                    hm.t1(((yg9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 15:
                sy9 sy9Var = (sy9) obj;
                if (i == 1) {
                    hm.t1(sy9Var.G.getCurrentFocus());
                }
                sy9Var.a();
                break;
            case 16:
                if (i == 0) {
                    k4a k4aVar = (k4a) obj;
                    if (k4aVar.d2) {
                        k4aVar.d2 = false;
                        break;
                    }
                }
                break;
            case 19:
                if (i == 1) {
                    hm.t1(((l5a) obj).T1.getEditText());
                    break;
                }
                break;
            case 20:
                r6a r6aVar = (r6a) obj;
                if (i == 0) {
                    r6aVar.W = true;
                    r6aVar.invalidate();
                }
                if (i == 1) {
                    r6aVar.W = false;
                    kq kqVar = r6aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    hm.t1(r6aVar);
                    break;
                }
                break;
            case 21:
                if (i == 0) {
                    mea meaVar = (mea) obj;
                    if (meaVar.F != null) {
                        moa moaVar = meaVar.d;
                        if (moaVar == null || !moaVar.x()) {
                            float f2 = meaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                scc sccVar = meaVar.c;
                                if (f2 >= 0.5f) {
                                    sccVar.y0(0, (int) (-(meaVar.a0 - meaVar.Z)), r53.h);
                                    break;
                                } else {
                                    sccVar.y0(0, (int) Math.ceil(meaVar.Z - meaVar.b0), r53.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        if (r10.z() != false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f5  */
    @Override // na9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fi5 fi5Var;
        as3 as3Var;
        b99 b99Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        eoa eoaVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                sb8 sb8Var = (sb8) obj;
                if (sb8Var.K == null) {
                    int K0 = sb8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(sb8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > sb8Var.N.A() - 2 && !sb8Var.r && !sb8Var.s) {
                        sb8Var.i0(sb8Var.w, sb8Var.x, sb8Var.a, true);
                        break;
                    }
                }
                break;
            case 2:
                ik8 ik8Var = (ik8) obj;
                if (i2 != 0 && (fi5Var = ik8Var.h) != null) {
                    fi5Var.a();
                }
                aib aibVar = ik8Var.R;
                if (aibVar != null && aibVar.s) {
                    yhb delegate = aibVar.getDelegate();
                    if (delegate instanceof lk8) {
                        srb srbVar = ik8Var.c;
                        View G = srbVar.G((lk8) delegate);
                        xa9 U = G != null ? srbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = ik8Var.R.getDirection();
                            aib aibVar2 = ik8Var.R;
                            if (direction == 0) {
                                aibVar2.setTranslationY((view.getY() - hm.L(166.0f)) + view.getMeasuredHeight());
                            } else {
                                aibVar2.setTranslationY(view.getY());
                            }
                            v66 v66Var = ik8Var.d;
                            if (!v66Var.c.f(view) || !v66Var.d.f(view)) {
                                ik8Var.R.f();
                                break;
                            }
                        } else {
                            ik8Var.R.f();
                            break;
                        }
                    } else {
                        ik8Var.R.f();
                        break;
                    }
                }
                break;
            case 3:
                gl8 gl8Var = (gl8) obj;
                if (gl8Var.l1.getChildCount() > 0) {
                    gl8Var.H0();
                    break;
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = premiumPreviewFragment.x0) != null) {
                    as3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 5:
                dn8 dn8Var = (dn8) obj;
                if (recyclerView.getScrollState() == 1) {
                    dn8Var.B1(null, true);
                }
                dn8Var.invalidate();
                break;
            case 6:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 7:
                iq8 iq8Var = (iq8) obj;
                if (!iq8Var.getMessagesController().z0) {
                    int abs2 = Math.abs(iq8Var.b.M0() - iq8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && iq8Var.b.M0() >= b2 - 10) {
                        iq8Var.getMessagesController().G0(false);
                        break;
                    }
                }
                break;
            case 8:
                g29 g29Var = (g29) obj;
                if (!g29Var.w) {
                    g29Var.h.a(g29Var.f(g29Var.c()), true);
                    break;
                }
                break;
            case 9:
                x69 x69Var = (x69) obj;
                fv fvVar = x69Var.b;
                int[] iArr = x69Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof v69) {
                        ((v69) childAt).h = min;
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
                    if (childAt2 instanceof v69) {
                        ((v69) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < fvVar.getChildCount() - 1; i4++) {
                    View childAt3 = fvVar.getChildAt(i4);
                    if (childAt3 instanceof v69) {
                        ((v69) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                x69Var.invalidate();
                break;
            case 10:
                u99 u99Var = (u99) obj;
                Rect rect = u99Var.F1;
                na9 na9Var = u99Var.Z0;
                if (na9Var != null) {
                    na9Var.b(recyclerView, i, i2);
                }
                if (u99Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    hg0 hg0Var = u99Var.C1;
                    if (hg0Var != null) {
                        hg0Var.setBounds(rect);
                    }
                    u99Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                u99Var.N0(false);
                if (i2 != 0 && (b99Var = u99Var.e1) != null) {
                    b99Var.c();
                }
                f99 f99Var = u99Var.T1;
                if (f99Var != null) {
                    u99Var.h1(f99Var, 700, false);
                    break;
                }
                break;
            case 11:
                ge9 ge9Var = (ge9) obj;
                ge9Var.e.invalidate();
                he9 he9Var = ge9Var.w;
                int i5 = he9.v1;
                he9Var.b.invalidate();
                break;
            case 12:
                hg9 hg9Var = (hg9) obj;
                if (hg9Var.b0()) {
                    hg9Var.e.o(false);
                    break;
                }
                break;
            case 13:
                ((gg9) obj).Z0();
                break;
            case 16:
                k4a k4aVar = (k4a) obj;
                k4aVar.f1();
                if (k4aVar.n1.J1 && !k4aVar.d2) {
                    hm.t1(k4aVar.b);
                    break;
                }
                break;
            case 17:
                z4a z4aVar = (z4a) obj;
                if (z4aVar.a1()) {
                    z4aVar.T1.a();
                    break;
                }
                break;
            case 18:
                ((c5a) obj).Z0();
                break;
            case 20:
                r6a r6aVar = (r6a) obj;
                r6aVar.a();
                r6aVar.invalidate();
                break;
            case 21:
                mea meaVar = (mea) obj;
                meaVar.o0(false, true);
                meaVar.p0();
                if (meaVar.c.J1) {
                    hm.t1(meaVar.fragmentView);
                    break;
                }
                break;
            case 22:
                ((yma) obj).F0();
                break;
            case 23:
                rna rnaVar = (rna) obj;
                if (recyclerView == rnaVar.H) {
                    rnaVar.S += i2;
                }
                if (rnaVar.Q == null && rnaVar.R == 0) {
                    rnaVar.C();
                    break;
                }
                break;
            case 24:
                ((rta) obj).S1.W();
                break;
            case 25:
                bua buaVar = (bua) obj;
                View view2 = buaVar.l2;
                FrameLayout frameLayout = buaVar.g2;
                u99 u99Var2 = buaVar.n1;
                for (int childCount = u99Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = u99Var2.getChildAt(childCount);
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
                                z2 = false;
                            }
                            if (buaVar.q2 != z2) {
                                buaVar.q2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new z58((byte) 17, (Object) buaVar, z2)).start();
                            }
                            buaVar.E1 = f <= 0.0f ? 0 : hm.L(6.0f);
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
                            z2 = false;
                        }
                        if (buaVar.q2 != z2) {
                        }
                        buaVar.E1 = f <= 0.0f ? 0 : hm.L(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (buaVar.q2 != z2) {
                }
                buaVar.E1 = f <= 0.0f ? 0 : hm.L(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 26:
                ((sxa) obj).T1.c();
                break;
            case 27:
                h2b h2bVar = (h2b) obj;
                fn0 fn0Var = h2bVar.Y;
                if (!h2bVar.c.canScrollVertically(-1)) {
                    eoaVar = ((e) h2bVar).simpleActionBar;
                    break;
                }
                z = true;
                fn0Var.a(z, true);
                break;
            case 28:
                e2b e2bVar = (e2b) obj;
                scc sccVar = e2bVar.a;
                if (sccVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < sccVar.getChildCount(); i6++) {
                        if (!(sccVar.getChildAt(i6) instanceof xl4)) {
                        }
                    }
                    break;
                }
                e2bVar.h.run();
                break;
            case 29:
                q4b q4bVar = (q4b) obj;
                if (q4bVar.v0.size() != q4bVar.w0.size() && !q4bVar.A0 && q4bVar.U.M0() > q4bVar.X.d0 - 20) {
                    q4bVar.k0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
