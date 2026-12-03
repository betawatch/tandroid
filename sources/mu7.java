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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class mu7 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        wb9 wb9Var;
        a aVar;
        byte b = this.a;
        jr8 jr8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    pl.v1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    pl.v1(((ke8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                bo8 bo8Var = (bo8) obj;
                vn8 vn8Var = bo8Var.h1;
                if (i == 0) {
                    int M = pl.M(13.0f);
                    int i2 = bo8Var.u1;
                    int i3 = bo8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && vn8Var.canScrollVertically(1) && (wb9Var = (wb9) vn8Var.L(0)) != null) {
                        View view = wb9Var.a;
                        if (view.getTop() > pl.M(7.0f)) {
                            vn8Var.A0(0, view.getTop() - pl.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = pl.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    mc9 mc9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        mc9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = mc9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                xp8 xp8Var = (xp8) obj;
                if (i == 1) {
                    xp8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        jr8 jr8Var2 = (jr8) xp8Var.getChildAt(i4);
                        if (jr8Var == null || jr8Var2.a > jr8Var.a) {
                            jr8Var = jr8Var2;
                        }
                    }
                    if (jr8Var != null) {
                        xp8Var.G1(jr8Var, true);
                        xp8Var.l3 = false;
                        xp8Var.A0(0, jr8Var.getTop() - ((xp8Var.getMeasuredHeight() - jr8Var.getMeasuredHeight()) / 2), pl.H);
                    }
                    xp8Var.H1();
                    break;
                } else {
                    pl.r(xp8Var.m3);
                    break;
                }
                break;
            case 8:
                if (i == 0) {
                    ((a59) obj).w = false;
                    break;
                }
                break;
            case 10:
                mc9 mc9Var2 = (mc9) obj;
                boolean z = mc9Var2.u2;
                if (i == 0) {
                    if (z) {
                        mc9Var2.u2 = false;
                        es7.e().k(100, 512);
                    }
                } else if (!z && mc9Var2.w1) {
                    mc9Var2.u2 = true;
                    es7.e().k(99, 512);
                }
                if (i != 0 && mc9Var2.M1 != null) {
                    vv4 vv4Var = mc9Var2.d1;
                    if (vv4Var != null) {
                        pl.r(vv4Var);
                        mc9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        mc9Var2.L1.Y(obtain);
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                    mc9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = mc9Var2.M1;
                    mc9Var2.r1(view2, 0.0f, 0.0f, false);
                    mc9Var2.M1 = null;
                    mc9Var2.u1(view2, null);
                    mc9Var2.O1 = false;
                }
                fd9 fd9Var = mc9Var2.Z0;
                if (fd9Var != null) {
                    fd9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                mc9Var2.J1 = z2;
                if (z2) {
                    mc9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 1) {
                    pl.v1(((pj9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 16:
                l1a l1aVar = (l1a) obj;
                if (i == 1) {
                    pl.v1(l1aVar.G.getCurrentFocus());
                }
                l1aVar.a();
                break;
            case 17:
                if (i == 0) {
                    c7a c7aVar = (c7a) obj;
                    if (c7aVar.Z1) {
                        c7aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 20:
                if (i == 1) {
                    pl.v1(((e8a) obj).P1.getEditText());
                    break;
                }
                break;
            case 21:
                k9a k9aVar = (k9a) obj;
                if (i == 0) {
                    k9aVar.W = true;
                    k9aVar.invalidate();
                }
                if (i == 1) {
                    k9aVar.W = false;
                    xp xpVar = k9aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) xpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) xpVar.c).cancel();
                        xpVar.c = null;
                    }
                    pl.v1(k9aVar);
                    break;
                }
                break;
            case 22:
                if (i == 0) {
                    gha ghaVar = (gha) obj;
                    if (ghaVar.F != null) {
                        ira iraVar = ghaVar.d;
                        if (iraVar == null || !iraVar.x()) {
                            float f2 = ghaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                qfc qfcVar = ghaVar.c;
                                if (f2 >= 0.5f) {
                                    qfcVar.A0(0, (int) (-(ghaVar.a0 - ghaVar.Z)), k63.h);
                                    break;
                                } else {
                                    qfcVar.A0(0, (int) Math.ceil(ghaVar.Z - ghaVar.b0), k63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if (r10.M() != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    @Override // fd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        hk5 hk5Var;
        vs3 vs3Var;
        tb9 tb9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        bra braVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                ke8 ke8Var = (ke8) obj;
                if (ke8Var.K == null) {
                    int K0 = ke8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(ke8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > ke8Var.N.A() - 2 && !ke8Var.r && !ke8Var.s) {
                        ke8Var.i0(ke8Var.w, ke8Var.x, ke8Var.a, true);
                        break;
                    }
                }
                break;
            case 2:
                cn8 cn8Var = (cn8) obj;
                if (i2 != 0 && (hk5Var = cn8Var.h) != null) {
                    hk5Var.a();
                }
                wkb wkbVar = cn8Var.R;
                if (wkbVar != null && wkbVar.s) {
                    ukb delegate = wkbVar.getDelegate();
                    if (delegate instanceof fn8) {
                        mub mubVar = cn8Var.c;
                        View G = mubVar.G((fn8) delegate);
                        pd9 U = G != null ? mubVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = cn8Var.R.getDirection();
                            wkb wkbVar2 = cn8Var.R;
                            if (direction == 0) {
                                wkbVar2.setTranslationY((view.getY() - pl.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                wkbVar2.setTranslationY(view.getY());
                            }
                            w86 w86Var = cn8Var.d;
                            if (!w86Var.c.c(view) || !w86Var.d.c(view)) {
                                cn8Var.R.f();
                                break;
                            }
                        } else {
                            cn8Var.R.f();
                            break;
                        }
                    } else {
                        cn8Var.R.f();
                        break;
                    }
                }
                break;
            case 3:
                bo8 bo8Var = (bo8) obj;
                if (bo8Var.h1.getChildCount() > 0) {
                    bo8Var.B0();
                    break;
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (vs3Var = premiumPreviewFragment.x0) != null) {
                    vs3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 5:
                xp8 xp8Var = (xp8) obj;
                if (recyclerView.getScrollState() == 1) {
                    xp8Var.G1(null, true);
                }
                xp8Var.invalidate();
                break;
            case 6:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 7:
                dt8 dt8Var = (dt8) obj;
                if (!dt8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(dt8Var.b.M0() - dt8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && dt8Var.b.M0() >= b2 - 10) {
                        dt8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 8:
                a59 a59Var = (a59) obj;
                if (!a59Var.w) {
                    a59Var.h.a(a59Var.f(a59Var.c()), true);
                    break;
                }
                break;
            case 9:
                s99 s99Var = (s99) obj;
                su suVar = s99Var.b;
                int[] iArr = s99Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof q99) {
                        ((q99) childAt).h = min;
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
                    if (childAt2 instanceof q99) {
                        ((q99) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < suVar.getChildCount() - 1; i4++) {
                    View childAt3 = suVar.getChildAt(i4);
                    if (childAt3 instanceof q99) {
                        ((q99) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                s99Var.invalidate();
                break;
            case 10:
                mc9 mc9Var = (mc9) obj;
                Rect rect = mc9Var.F1;
                fd9 fd9Var = mc9Var.Z0;
                if (fd9Var != null) {
                    fd9Var.b(recyclerView, i, i2);
                }
                if (mc9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    fg0 fg0Var = mc9Var.C1;
                    if (fg0Var != null) {
                        fg0Var.setBounds(rect);
                    }
                    mc9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                mc9Var.P0(false);
                if (i2 != 0 && (tb9Var = mc9Var.e1) != null) {
                    tb9Var.c();
                }
                xb9 xb9Var = mc9Var.T1;
                if (xb9Var != null) {
                    mc9Var.k1(xb9Var, 700, false);
                    break;
                }
                break;
            case 11:
                xg9 xg9Var = (xg9) obj;
                xg9Var.e.invalidate();
                yg9 yg9Var = xg9Var.w;
                int i5 = yg9.r1;
                yg9Var.b.invalidate();
                break;
            case 12:
                yi9 yi9Var = (yi9) obj;
                if (yi9Var.b0()) {
                    yi9Var.e.o(false);
                    break;
                }
                break;
            case 13:
                ((xi9) obj).T0();
                break;
            case 15:
                ((bb8) obj).run();
                break;
            case 17:
                c7a c7aVar = (c7a) obj;
                c7aVar.Z0();
                if (c7aVar.j1.J1 && !c7aVar.Z1) {
                    pl.v1(c7aVar.b);
                    break;
                }
                break;
            case 18:
                s7a s7aVar = (s7a) obj;
                if (s7aVar.U0()) {
                    s7aVar.P1.a();
                    break;
                }
                break;
            case 19:
                ((v7a) obj).T0();
                break;
            case 21:
                k9a k9aVar = (k9a) obj;
                k9aVar.a();
                k9aVar.invalidate();
                break;
            case 22:
                gha ghaVar = (gha) obj;
                ghaVar.o0(false, true);
                ghaVar.p0();
                if (ghaVar.c.J1) {
                    pl.v1(ghaVar.fragmentView);
                    break;
                }
                break;
            case 23:
                ((tpa) obj).z0();
                break;
            case 24:
                nqa nqaVar = (nqa) obj;
                if (recyclerView == nqaVar.H) {
                    nqaVar.S += i2;
                }
                if (nqaVar.Q == null && nqaVar.R == 0) {
                    nqaVar.C();
                    break;
                }
                break;
            case 25:
                ((owa) obj).O1.W();
                break;
            case 26:
                ywa ywaVar = (ywa) obj;
                View view2 = ywaVar.h2;
                FrameLayout frameLayout = ywaVar.c2;
                mc9 mc9Var2 = ywaVar.j1;
                for (int childCount = mc9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = mc9Var2.getChildAt(childCount);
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
                            if (ywaVar.m2 != z2) {
                                ywaVar.m2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new r88((byte) 14, (Object) ywaVar, z2)).start();
                            }
                            ywaVar.A1 = f <= 0.0f ? 0 : pl.M(6.0f);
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
                        if (ywaVar.m2 != z2) {
                        }
                        ywaVar.A1 = f <= 0.0f ? 0 : pl.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (ywaVar.m2 != z2) {
                }
                ywaVar.A1 = f <= 0.0f ? 0 : pl.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 27:
                ((q0b) obj).P1.c();
                break;
            case 28:
                f5b f5bVar = (f5b) obj;
                dn0 dn0Var = f5bVar.Y;
                if (!f5bVar.c.canScrollVertically(-1)) {
                    braVar = ((e) f5bVar).simpleActionBar;
                    break;
                }
                z = true;
                dn0Var.a(z, true);
                break;
            case 29:
                c5b c5bVar = (c5b) obj;
                qfc qfcVar = c5bVar.a;
                if (qfcVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < qfcVar.getChildCount(); i6++) {
                        if (!(qfcVar.getChildAt(i6) instanceof mn4)) {
                        }
                    }
                    break;
                }
                c5bVar.h.run();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
