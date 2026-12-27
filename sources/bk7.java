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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bk7 extends fp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fp9
    public final void a(RecyclerView recyclerView, int i) {
        yn9 yn9Var;
        a aVar;
        byte b = this.a;
        c39 c39Var = null;
        Object obj = this.b;
        switch (b) {
            case 1:
                if (i == 1) {
                    an.x1(((gw7) obj).S1.getEditText());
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
                    an.x1(((bq8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 6:
                sz8 sz8Var = (sz8) obj;
                lz8 lz8Var = sz8Var.k1;
                if (i == 0) {
                    int M = an.M(13.0f);
                    int i2 = sz8Var.x1;
                    int i3 = sz8Var.u0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && lz8Var.canScrollVertically(1) && (yn9Var = (yn9) lz8Var.N(0)) != null) {
                        View view = yn9Var.a;
                        if (view.getTop() > an.M(7.0f)) {
                            lz8Var.C0(0, view.getTop() - an.M(7.0f), null);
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
                    oo9 oo9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        oo9Var.C0(0, premiumPreviewFragment.g0 - M2, null);
                        break;
                    } else {
                        View m = oo9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.C0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 8:
                q19 q19Var = (q19) obj;
                if (i == 1) {
                    q19Var.o3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        c39 c39Var2 = (c39) q19Var.getChildAt(i4);
                        if (c39Var == null || c39Var2.a > c39Var.a) {
                            c39Var = c39Var2;
                        }
                    }
                    if (c39Var != null) {
                        q19Var.I1(c39Var, true);
                        q19Var.o3 = false;
                        q19Var.C0(0, c39Var.getTop() - ((q19Var.getMeasuredHeight() - c39Var.getMeasuredHeight()) / 2), an.H);
                    }
                    q19Var.J1();
                    break;
                } else {
                    an.r(q19Var.p3);
                    break;
                }
            case 11:
                if (i == 0) {
                    ((fh9) obj).w = false;
                    break;
                }
                break;
            case 13:
                oo9 oo9Var2 = (oo9) obj;
                boolean z = oo9Var2.x2;
                if (i == 0) {
                    if (z) {
                        oo9Var2.x2 = false;
                        e38.e().k(e38.m1, 512);
                    }
                } else if (!z && oo9Var2.z1) {
                    oo9Var2.x2 = true;
                    e38.e().k(101, 512);
                }
                if (i != 0 && oo9Var2.P1 != null) {
                    e25 e25Var = oo9Var2.g1;
                    if (e25Var != null) {
                        an.r(e25Var);
                        oo9Var2.g1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        oo9Var2.O1.P(obtain);
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                    oo9Var2.P1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = oo9Var2.P1;
                    oo9Var2.s1(view2, 0.0f, 0.0f, false);
                    oo9Var2.P1 = null;
                    oo9Var2.v1(view2, null);
                    oo9Var2.R1 = false;
                }
                fp9 fp9Var = oo9Var2.c1;
                if (fp9Var != null) {
                    fp9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                oo9Var2.M1 = z2;
                if (z2) {
                    oo9Var2.N1 = true;
                    break;
                }
                break;
            case 15:
                if (i == 0) {
                    uu9 uu9Var = (uu9) obj;
                    if (uu9Var.h != null) {
                        int h = (wi0.h(uu9Var.J) - uu9Var.J) - ((a.getCurrentActionBarHeight() - an.M(46.0f)) / 2);
                        float f2 = uu9Var.H;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    uu9Var.h.D0(round, e38.d3, d93.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 17:
                if (i == 1) {
                    an.x1(((mv9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 19:
                yda ydaVar = (yda) obj;
                if (i == 1) {
                    an.x1(ydaVar.J.getCurrentFocus());
                }
                ydaVar.a();
                break;
            case 20:
                if (i == 0) {
                    vja vjaVar = (vja) obj;
                    if (vjaVar.c2) {
                        vjaVar.c2 = false;
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    an.x1(((yka) obj).S1.getEditText());
                    break;
                }
                break;
            case 24:
                ema emaVar = (ema) obj;
                if (i == 0) {
                    emaVar.c0 = true;
                    emaVar.invalidate();
                }
                if (i == 1) {
                    emaVar.c0 = false;
                    jr jrVar = emaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jrVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jrVar.c).cancel();
                        jrVar.c = null;
                    }
                    an.x1(emaVar);
                    break;
                }
                break;
            case 25:
                if (i == 0) {
                    jua juaVar = (jua) obj;
                    if (juaVar.I != null) {
                        u4b u4bVar = juaVar.d;
                        if (u4bVar == null || !u4bVar.x()) {
                            float f4 = juaVar.b0;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                cee ceeVar = juaVar.c;
                                if (f4 >= 0.5f) {
                                    ceeVar.C0(0, (int) (-(juaVar.d0 - juaVar.c0)), d93.h);
                                    break;
                                } else {
                                    ceeVar.C0(0, (int) Math.ceil(juaVar.c0 - juaVar.e0), d93.h);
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
    @Override // fp9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        os5 os5Var;
        kx3 kx3Var;
        vn9 vn9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 0:
                gk7 gk7Var = (gk7) obj;
                int K0 = gk7Var.h.K0();
                int abs = K0 != -1 ? Math.abs(gk7Var.h.M0() - K0) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !gk7Var.Z && !gk7Var.I && !gk7Var.y.isEmpty() && K0 + abs >= b2 - 5 && gk7Var.H) {
                    gk7Var.p0();
                    break;
                }
                break;
            case 2:
                e18 e18Var = (e18) obj;
                if (!e18Var.r && !e18Var.s && e18Var.w && e18Var.a.i3.M0() >= e18Var.a.j3.H.size() - 6) {
                    e18Var.n0(false);
                    break;
                }
                break;
            case 4:
                bq8 bq8Var = (bq8) obj;
                if (bq8Var.N == null) {
                    int K02 = bq8Var.Q.K0();
                    int abs2 = K02 == -1 ? 0 : Math.abs(bq8Var.Q.M0() - K02) + 1;
                    if (abs2 > 0 && K02 + abs2 > bq8Var.Q.A() - 2 && !bq8Var.r && !bq8Var.s) {
                        bq8Var.q0(bq8Var.w, bq8Var.x, bq8Var.a, true);
                        break;
                    }
                }
                break;
            case 5:
                sy8 sy8Var = (sy8) obj;
                if (i2 != 0 && (os5Var = sy8Var.h) != null) {
                    os5Var.a();
                }
                czb czbVar = sy8Var.U;
                if (czbVar != null && czbVar.s) {
                    azb delegate = czbVar.getDelegate();
                    if (delegate instanceof vy8) {
                        esd esdVar = sy8Var.c;
                        View I = esdVar.I((vy8) delegate);
                        pp9 W = I != null ? esdVar.W(I) : null;
                        if (W != null) {
                            View view = W.a;
                            int direction = sy8Var.U.getDirection();
                            czb czbVar2 = sy8Var.U;
                            if (direction == 0) {
                                czbVar2.setTranslationY((view.getY() - an.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                czbVar2.setTranslationY(view.getY());
                            }
                            xh6 xh6Var = sy8Var.d;
                            if (!xh6Var.c.e(view) || !xh6Var.d.e(view)) {
                                sy8Var.U.f();
                                break;
                            }
                        } else {
                            sy8Var.U.f();
                            break;
                        }
                    } else {
                        sy8Var.U.f();
                        break;
                    }
                }
                break;
            case 6:
                sz8 sz8Var = (sz8) obj;
                if (sz8Var.k1.getChildCount() > 0) {
                    sz8Var.C0();
                    break;
                }
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.h0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (kx3Var = premiumPreviewFragment.A0) != null) {
                    kx3Var.f(i, i2);
                    premiumPreviewFragment.v0();
                    break;
                }
                break;
            case 8:
                q19 q19Var = (q19) obj;
                if (recyclerView.getScrollState() == 1) {
                    q19Var.I1(null, true);
                }
                q19Var.invalidate();
                break;
            case 9:
                ((PrivacyControlActivity) obj).X0();
                break;
            case 10:
                u49 u49Var = (u49) obj;
                if (!u49Var.getMessagesController().E0) {
                    int abs3 = Math.abs(u49Var.b.M0() - u49Var.b.K0()) + 1;
                    int b3 = recyclerView.getAdapter().b();
                    if (abs3 > 0 && u49Var.b.M0() >= b3 - 10) {
                        u49Var.getMessagesController().H0(false);
                        break;
                    }
                }
                break;
            case 11:
                fh9 fh9Var = (fh9) obj;
                if (!fh9Var.w) {
                    fh9Var.h.a(fh9Var.f(fh9Var.c()), true);
                    break;
                }
                break;
            case 12:
                vl9 vl9Var = (vl9) obj;
                cw cwVar = vl9Var.b;
                int[] iArr = vl9Var.j0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof tl9) {
                        ((tl9) childAt).h = min;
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
                    if (childAt2 instanceof tl9) {
                        ((tl9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < cwVar.getChildCount() - 1; i4++) {
                    View childAt3 = cwVar.getChildAt(i4);
                    if (childAt3 instanceof tl9) {
                        ((tl9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                vl9Var.invalidate();
                break;
            case 13:
                oo9 oo9Var = (oo9) obj;
                Rect rect = oo9Var.I1;
                fp9 fp9Var = oo9Var.c1;
                if (fp9Var != null) {
                    fp9Var.b(recyclerView, i, i2);
                }
                if (oo9Var.G1 != -1) {
                    rect.offset(-i, -i2);
                    e4a e4aVar = oo9Var.F1;
                    if (e4aVar != null) {
                        e4aVar.setBounds(rect);
                    }
                    oo9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                oo9Var.S0(false);
                if (i2 != 0 && (vn9Var = oo9Var.h1) != null) {
                    vn9Var.c();
                }
                zn9 zn9Var = oo9Var.W1;
                if (zn9Var != null) {
                    oo9Var.l1(zn9Var, 700, false);
                    break;
                }
                break;
            case 14:
                ys9 ys9Var = (ys9) obj;
                ys9Var.e.invalidate();
                zs9 zs9Var = ys9Var.w;
                int i5 = zs9.u1;
                zs9Var.b.invalidate();
                break;
            case 15:
                uu9 uu9Var = (uu9) obj;
                if (uu9Var.p0()) {
                    uu9Var.d.q(false);
                }
                uu9Var.F0();
                break;
            case 16:
                ((tu9) obj).U0();
                break;
            case 18:
                ((zc9) obj).run();
                break;
            case 20:
                vja vjaVar = (vja) obj;
                vjaVar.a1();
                if (vjaVar.m1.M1 && !vjaVar.c2) {
                    an.x1(vjaVar.b);
                    break;
                }
                break;
            case 21:
                mka mkaVar = (mka) obj;
                if (mkaVar.V0()) {
                    mkaVar.S1.a();
                    break;
                }
                break;
            case 22:
                ((pka) obj).U0();
                break;
            case 24:
                ema emaVar = (ema) obj;
                emaVar.a();
                emaVar.invalidate();
                break;
            case 25:
                jua juaVar = (jua) obj;
                juaVar.w0(false, true);
                juaVar.x0();
                if (juaVar.c.M1) {
                    an.x1(juaVar.fragmentView);
                    break;
                }
                break;
            case 26:
                ((p2b) obj).A0();
                break;
            case 27:
                k3b k3bVar = (k3b) obj;
                if (recyclerView == k3bVar.K) {
                    k3bVar.V += i2;
                }
                if (k3bVar.T == null && k3bVar.U == 0) {
                    k3bVar.C();
                    break;
                }
                break;
            case 28:
                ((y9b) obj).R1.W();
                break;
            case 29:
                iab iabVar = (iab) obj;
                View view2 = iabVar.k2;
                FrameLayout frameLayout = iabVar.f2;
                oo9 oo9Var2 = iabVar.m1;
                for (int childCount = oo9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = oo9Var2.getChildAt(childCount);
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
                            if (iabVar.p2 != z) {
                                iabVar.p2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new vc8((byte) 14, (Object) iabVar, z)).start();
                            }
                            iabVar.D1 = f <= 0.0f ? 0 : an.M(6.0f);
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
                        if (iabVar.p2 != z) {
                        }
                        iabVar.D1 = f <= 0.0f ? 0 : an.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (iabVar.p2 != z) {
                }
                iabVar.D1 = f <= 0.0f ? 0 : an.M(6.0f);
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
