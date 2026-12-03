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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lu7 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        vb9 vb9Var;
        a aVar;
        byte b = this.a;
        ir8 ir8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    ol.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    ol.u1(((je8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                ao8 ao8Var = (ao8) obj;
                un8 un8Var = ao8Var.h1;
                if (i == 0) {
                    int M = ol.M(13.0f);
                    int i2 = ao8Var.u1;
                    int i3 = ao8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && un8Var.canScrollVertically(1) && (vb9Var = (vb9) un8Var.L(0)) != null) {
                        View view = vb9Var.a;
                        if (view.getTop() > ol.M(7.0f)) {
                            un8Var.A0(0, view.getTop() - ol.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = ol.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    lc9 lc9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        lc9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = lc9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 5:
                wp8 wp8Var = (wp8) obj;
                if (i == 1) {
                    wp8Var.l3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        ir8 ir8Var2 = (ir8) wp8Var.getChildAt(i4);
                        if (ir8Var == null || ir8Var2.a > ir8Var.a) {
                            ir8Var = ir8Var2;
                        }
                    }
                    if (ir8Var != null) {
                        wp8Var.G1(ir8Var, true);
                        wp8Var.l3 = false;
                        wp8Var.A0(0, ir8Var.getTop() - ((wp8Var.getMeasuredHeight() - ir8Var.getMeasuredHeight()) / 2), ol.H);
                    }
                    wp8Var.H1();
                    break;
                } else {
                    ol.r(wp8Var.m3);
                    break;
                }
                break;
            case 8:
                if (i == 0) {
                    ((z49) obj).w = false;
                    break;
                }
                break;
            case 10:
                lc9 lc9Var2 = (lc9) obj;
                boolean z = lc9Var2.u2;
                if (i == 0) {
                    if (z) {
                        lc9Var2.u2 = false;
                        ds7.e().k(100, 512);
                    }
                } else if (!z && lc9Var2.w1) {
                    lc9Var2.u2 = true;
                    ds7.e().k(99, 512);
                }
                if (i != 0 && lc9Var2.M1 != null) {
                    tv4 tv4Var = lc9Var2.d1;
                    if (tv4Var != null) {
                        ol.r(tv4Var);
                        lc9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        lc9Var2.L1.Y(obtain);
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                    lc9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = lc9Var2.M1;
                    lc9Var2.r1(view2, 0.0f, 0.0f, false);
                    lc9Var2.M1 = null;
                    lc9Var2.u1(view2, null);
                    lc9Var2.O1 = false;
                }
                ed9 ed9Var = lc9Var2.Z0;
                if (ed9Var != null) {
                    ed9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                lc9Var2.J1 = z2;
                if (z2) {
                    lc9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 1) {
                    ol.u1(((oj9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 16:
                k1a k1aVar = (k1a) obj;
                if (i == 1) {
                    ol.u1(k1aVar.G.getCurrentFocus());
                }
                k1aVar.a();
                break;
            case 17:
                if (i == 0) {
                    b7a b7aVar = (b7a) obj;
                    if (b7aVar.Z1) {
                        b7aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 20:
                if (i == 1) {
                    ol.u1(((d8a) obj).P1.getEditText());
                    break;
                }
                break;
            case 21:
                j9a j9aVar = (j9a) obj;
                if (i == 0) {
                    j9aVar.W = true;
                    j9aVar.invalidate();
                }
                if (i == 1) {
                    j9aVar.W = false;
                    wp wpVar = j9aVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) wpVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) wpVar.c).cancel();
                        wpVar.c = null;
                    }
                    ol.u1(j9aVar);
                    break;
                }
                break;
            case 22:
                if (i == 0) {
                    fha fhaVar = (fha) obj;
                    if (fhaVar.F != null) {
                        hra hraVar = fhaVar.d;
                        if (hraVar == null || !hraVar.x()) {
                            float f2 = fhaVar.Y;
                            if (f2 > 0.0f && f2 < 1.0f) {
                                pfc pfcVar = fhaVar.c;
                                if (f2 >= 0.5f) {
                                    pfcVar.A0(0, (int) (-(fhaVar.a0 - fhaVar.Z)), j63.h);
                                    break;
                                } else {
                                    pfcVar.A0(0, (int) Math.ceil(fhaVar.Z - fhaVar.b0), j63.h);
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
    
        if (r10.N() != false) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cf  */
    @Override // ed9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fk5 fk5Var;
        us3 us3Var;
        sb9 sb9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        ara araVar;
        byte b = this.a;
        boolean z = false;
        boolean z2 = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                je8 je8Var = (je8) obj;
                if (je8Var.K == null) {
                    int K0 = je8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(je8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > je8Var.N.A() - 2 && !je8Var.r && !je8Var.s) {
                        je8Var.i0(je8Var.w, je8Var.x, je8Var.a, true);
                        break;
                    }
                }
                break;
            case 2:
                bn8 bn8Var = (bn8) obj;
                if (i2 != 0 && (fk5Var = bn8Var.h) != null) {
                    fk5Var.a();
                }
                vkb vkbVar = bn8Var.R;
                if (vkbVar != null && vkbVar.s) {
                    tkb delegate = vkbVar.getDelegate();
                    if (delegate instanceof en8) {
                        mub mubVar = bn8Var.c;
                        View G = mubVar.G((en8) delegate);
                        od9 U = G != null ? mubVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = bn8Var.R.getDirection();
                            vkb vkbVar2 = bn8Var.R;
                            if (direction == 0) {
                                vkbVar2.setTranslationY((view.getY() - ol.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                vkbVar2.setTranslationY(view.getY());
                            }
                            u86 u86Var = bn8Var.d;
                            if (!u86Var.c.c(view) || !u86Var.d.c(view)) {
                                bn8Var.R.f();
                                break;
                            }
                        } else {
                            bn8Var.R.f();
                            break;
                        }
                    } else {
                        bn8Var.R.f();
                        break;
                    }
                }
                break;
            case 3:
                ao8 ao8Var = (ao8) obj;
                if (ao8Var.h1.getChildCount() > 0) {
                    ao8Var.B0();
                    break;
                }
                break;
            case 4:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = premiumPreviewFragment.x0) != null) {
                    us3Var.f(i, i2);
                    premiumPreviewFragment.n0();
                    break;
                }
                break;
            case 5:
                wp8 wp8Var = (wp8) obj;
                if (recyclerView.getScrollState() == 1) {
                    wp8Var.G1(null, true);
                }
                wp8Var.invalidate();
                break;
            case 6:
                ((PrivacyControlActivity) obj).P0();
                break;
            case 7:
                ct8 ct8Var = (ct8) obj;
                if (!ct8Var.getMessagesController().z0) {
                    int abs2 = Math.abs(ct8Var.b.M0() - ct8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && ct8Var.b.M0() >= b2 - 10) {
                        ct8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 8:
                z49 z49Var = (z49) obj;
                if (!z49Var.w) {
                    z49Var.h.a(z49Var.f(z49Var.c()), true);
                    break;
                }
                break;
            case 9:
                q99 q99Var = (q99) obj;
                ru ruVar = q99Var.b;
                int[] iArr = q99Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof o99) {
                        ((o99) childAt).h = min;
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
                    if (childAt2 instanceof o99) {
                        ((o99) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < ruVar.getChildCount() - 1; i4++) {
                    View childAt3 = ruVar.getChildAt(i4);
                    if (childAt3 instanceof o99) {
                        ((o99) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                q99Var.invalidate();
                break;
            case 10:
                lc9 lc9Var = (lc9) obj;
                Rect rect = lc9Var.F1;
                ed9 ed9Var = lc9Var.Z0;
                if (ed9Var != null) {
                    ed9Var.b(recyclerView, i, i2);
                }
                if (lc9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    eg0 eg0Var = lc9Var.C1;
                    if (eg0Var != null) {
                        eg0Var.setBounds(rect);
                    }
                    lc9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                lc9Var.P0(false);
                if (i2 != 0 && (sb9Var = lc9Var.e1) != null) {
                    sb9Var.c();
                }
                wb9 wb9Var = lc9Var.T1;
                if (wb9Var != null) {
                    lc9Var.k1(wb9Var, 700, false);
                    break;
                }
                break;
            case 11:
                wg9 wg9Var = (wg9) obj;
                wg9Var.e.invalidate();
                xg9 xg9Var = wg9Var.w;
                int i5 = xg9.r1;
                xg9Var.b.invalidate();
                break;
            case 12:
                xi9 xi9Var = (xi9) obj;
                if (xi9Var.b0()) {
                    xi9Var.e.o(false);
                    break;
                }
                break;
            case 13:
                ((wi9) obj).T0();
                break;
            case 15:
                ((ab8) obj).run();
                break;
            case 17:
                b7a b7aVar = (b7a) obj;
                b7aVar.Z0();
                if (b7aVar.j1.J1 && !b7aVar.Z1) {
                    ol.u1(b7aVar.b);
                    break;
                }
                break;
            case 18:
                r7a r7aVar = (r7a) obj;
                if (r7aVar.U0()) {
                    r7aVar.P1.a();
                    break;
                }
                break;
            case 19:
                ((u7a) obj).T0();
                break;
            case 21:
                j9a j9aVar = (j9a) obj;
                j9aVar.a();
                j9aVar.invalidate();
                break;
            case 22:
                fha fhaVar = (fha) obj;
                fhaVar.o0(false, true);
                fhaVar.p0();
                if (fhaVar.c.J1) {
                    ol.u1(fhaVar.fragmentView);
                    break;
                }
                break;
            case 23:
                ((spa) obj).z0();
                break;
            case 24:
                mqa mqaVar = (mqa) obj;
                if (recyclerView == mqaVar.H) {
                    mqaVar.S += i2;
                }
                if (mqaVar.Q == null && mqaVar.R == 0) {
                    mqaVar.C();
                    break;
                }
                break;
            case 25:
                ((nwa) obj).O1.W();
                break;
            case 26:
                xwa xwaVar = (xwa) obj;
                View view2 = xwaVar.h2;
                FrameLayout frameLayout = xwaVar.c2;
                lc9 lc9Var2 = xwaVar.j1;
                for (int childCount = lc9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = lc9Var2.getChildAt(childCount);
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
                            if (xwaVar.m2 != z2) {
                                xwaVar.m2 = z2;
                                if (z2) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z2 ? 1.0f : 0.0f).setDuration(200L).withEndAction(new q88((byte) 17, (Object) xwaVar, z2)).start();
                            }
                            xwaVar.A1 = f <= 0.0f ? 0 : ol.M(6.0f);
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
                        if (xwaVar.m2 != z2) {
                        }
                        xwaVar.A1 = f <= 0.0f ? 0 : ol.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (xwaVar.m2 != z2) {
                }
                xwaVar.A1 = f <= 0.0f ? 0 : ol.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 27:
                ((p0b) obj).P1.c();
                break;
            case 28:
                e5b e5bVar = (e5b) obj;
                cn0 cn0Var = e5bVar.Y;
                if (!e5bVar.c.canScrollVertically(-1)) {
                    araVar = ((e) e5bVar).simpleActionBar;
                    break;
                }
                z = true;
                cn0Var.a(z, true);
                break;
            case 29:
                b5b b5bVar = (b5b) obj;
                pfc pfcVar = b5bVar.a;
                if (pfcVar.canScrollVertically(1)) {
                    for (int i6 = 0; i6 < pfcVar.getChildCount(); i6++) {
                        if (!(pfcVar.getChildAt(i6) instanceof kn4)) {
                        }
                    }
                    break;
                }
                b5bVar.h.run();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
