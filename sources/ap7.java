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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ap7 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ap7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        of9 of9Var;
        a aVar;
        byte b = this.a;
        zu8 zu8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((cp7) obj).P1.getEditText());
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
                    bm.w1(((ai8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                qr8 qr8Var = (qr8) obj;
                kr8 kr8Var = qr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = qr8Var.u1;
                    int i3 = qr8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && kr8Var.canScrollVertically(1) && (of9Var = (of9) kr8Var.M(0)) != null) {
                        View view = of9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            kr8Var.B0(0, view.getTop() - bm.M(7.0f), null);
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
                    eg9 eg9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        eg9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = eg9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.B0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                mt8 mt8Var = (mt8) obj;
                if (i == 1) {
                    mt8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        zu8 zu8Var2 = (zu8) mt8Var.getChildAt(i4);
                        if (zu8Var == null || zu8Var2.a > zu8Var.a) {
                            zu8Var = zu8Var2;
                        }
                    }
                    if (zu8Var != null) {
                        mt8Var.G1(zu8Var, true);
                        mt8Var.m3 = false;
                        mt8Var.B0(0, zu8Var.getTop() - ((mt8Var.getMeasuredHeight() - zu8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    mt8Var.H1();
                    break;
                } else {
                    bm.r(mt8Var.n3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((u89) obj).w = false;
                    break;
                }
                break;
            case 12:
                eg9 eg9Var2 = (eg9) obj;
                boolean z = eg9Var2.u2;
                if (i == 0) {
                    if (z) {
                        eg9Var2.u2 = false;
                        sv7.e().k(sv7.m1, 512);
                    }
                } else if (!z && eg9Var2.w1) {
                    eg9Var2.u2 = true;
                    sv7.e().k(101, 512);
                }
                if (i != 0 && eg9Var2.M1 != null) {
                    bx4 bx4Var = eg9Var2.d1;
                    if (bx4Var != null) {
                        bm.r(bx4Var);
                        eg9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        eg9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    eg9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = eg9Var2.M1;
                    eg9Var2.r1(view2, 0.0f, 0.0f, false);
                    eg9Var2.M1 = null;
                    eg9Var2.u1(view2, null);
                    eg9Var2.O1 = false;
                }
                vg9 vg9Var = eg9Var2.Z0;
                if (vg9Var != null) {
                    vg9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                eg9Var2.J1 = z2;
                if (z2) {
                    eg9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    im9 im9Var = (im9) obj;
                    if (im9Var.h != null) {
                        int h = (oh0.h(im9Var.G) - im9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f2 = im9Var.E;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    im9Var.h.C0(round, sv7.d3, f73.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    bm.w1(((zm9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                y4a y4aVar = (y4a) obj;
                if (i == 1) {
                    bm.w1(y4aVar.G.getCurrentFocus());
                }
                y4aVar.a();
                break;
            case 19:
                if (i == 0) {
                    raa raaVar = (raa) obj;
                    if (raaVar.Z1) {
                        raaVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    bm.w1(((sba) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                yca ycaVar = (yca) obj;
                if (i == 0) {
                    ycaVar.W = true;
                    ycaVar.invalidate();
                }
                if (i == 1) {
                    ycaVar.W = false;
                    kq kqVar = ycaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(ycaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    ala alaVar = (ala) obj;
                    if (alaVar.F != null) {
                        jva jvaVar = alaVar.d;
                        if (jvaVar == null || !jvaVar.x()) {
                            float f4 = alaVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                yjc yjcVar = alaVar.c;
                                if (f4 >= 0.5f) {
                                    yjcVar.B0(0, (int) (-(alaVar.b0 - alaVar.a0)), f73.h);
                                    break;
                                } else {
                                    yjcVar.B0(0, (int) Math.ceil(alaVar.a0 - alaVar.c0), f73.h);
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
    @Override // vg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wm5 wm5Var;
        tt3 tt3Var;
        lf9 lf9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                tt7 tt7Var = (tt7) obj;
                if (!tt7Var.r && !tt7Var.s && tt7Var.w && tt7Var.a.g3.M0() >= tt7Var.a.h3.E.size() - 6) {
                    tt7Var.g0(false);
                    break;
                }
                break;
            case 3:
                ai8 ai8Var = (ai8) obj;
                if (ai8Var.K == null) {
                    int K0 = ai8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(ai8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > ai8Var.N.A() - 2 && !ai8Var.r && !ai8Var.s) {
                        ai8Var.j0(ai8Var.w, ai8Var.x, ai8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                rq8 rq8Var = (rq8) obj;
                if (i2 != 0 && (wm5Var = rq8Var.h) != null) {
                    wm5Var.a();
                }
                fpb fpbVar = rq8Var.R;
                if (fpbVar != null && fpbVar.s) {
                    dpb delegate = fpbVar.getDelegate();
                    if (delegate instanceof uq8) {
                        uyb uybVar = rq8Var.c;
                        View H = uybVar.H((uq8) delegate);
                        fh9 V = H != null ? uybVar.V(H) : null;
                        if (V != null) {
                            View view = V.a;
                            int direction = rq8Var.R.getDirection();
                            fpb fpbVar2 = rq8Var.R;
                            if (direction == 0) {
                                fpbVar2.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                fpbVar2.setTranslationY(view.getY());
                            }
                            ob6 ob6Var = rq8Var.d;
                            if (!ob6Var.c.h(view) || !ob6Var.d.h(view)) {
                                rq8Var.R.f();
                                break;
                            }
                        } else {
                            rq8Var.R.f();
                            break;
                        }
                    } else {
                        rq8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                qr8 qr8Var = (qr8) obj;
                if (qr8Var.h1.getChildCount() > 0) {
                    qr8Var.B0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = premiumPreviewFragment.x0) != null) {
                    tt3Var.f(i, i2);
                    premiumPreviewFragment.o0();
                    break;
                }
                break;
            case 7:
                mt8 mt8Var = (mt8) obj;
                if (recyclerView.getScrollState() == 1) {
                    mt8Var.G1(null, true);
                }
                mt8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).Q0();
                break;
            case 9:
                rw8 rw8Var = (rw8) obj;
                if (!rw8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(rw8Var.b.M0() - rw8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && rw8Var.b.M0() >= b2 - 10) {
                        rw8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                u89 u89Var = (u89) obj;
                if (!u89Var.w) {
                    u89Var.h.a(u89Var.f(u89Var.c()), true);
                    break;
                }
                break;
            case 11:
                kd9 kd9Var = (kd9) obj;
                xc9 xc9Var = kd9Var.b;
                int[] iArr = kd9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof id9) {
                        ((id9) childAt).h = min;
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
                    if (childAt2 instanceof id9) {
                        ((id9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < xc9Var.getChildCount() - 1; i4++) {
                    View childAt3 = xc9Var.getChildAt(i4);
                    if (childAt3 instanceof id9) {
                        ((id9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                kd9Var.invalidate();
                break;
            case 12:
                eg9 eg9Var = (eg9) obj;
                Rect rect = eg9Var.F1;
                vg9 vg9Var = eg9Var.Z0;
                if (vg9Var != null) {
                    vg9Var.b(recyclerView, i, i2);
                }
                if (eg9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    xv9 xv9Var = eg9Var.C1;
                    if (xv9Var != null) {
                        xv9Var.setBounds(rect);
                    }
                    eg9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                eg9Var.R0(false);
                if (i2 != 0 && (lf9Var = eg9Var.e1) != null) {
                    lf9Var.c();
                }
                pf9 pf9Var = eg9Var.T1;
                if (pf9Var != null) {
                    eg9Var.k1(pf9Var, 700, false);
                    break;
                }
                break;
            case 13:
                ok9 ok9Var = (ok9) obj;
                ok9Var.e.invalidate();
                pk9 pk9Var = ok9Var.w;
                int i5 = pk9.r1;
                pk9Var.b.invalidate();
                break;
            case 14:
                im9 im9Var = (im9) obj;
                if (im9Var.j0()) {
                    im9Var.d.q(false);
                }
                im9Var.z0();
                break;
            case 15:
                ((hm9) obj).T0();
                break;
            case 17:
                ((va8) obj).run();
                break;
            case 19:
                raa raaVar = (raa) obj;
                raaVar.Z0();
                if (raaVar.j1.J1 && !raaVar.Z1) {
                    bm.w1(raaVar.b);
                    break;
                }
                break;
            case 20:
                gba gbaVar = (gba) obj;
                if (gbaVar.U0()) {
                    gbaVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((jba) obj).T0();
                break;
            case 23:
                yca ycaVar = (yca) obj;
                ycaVar.a();
                ycaVar.invalidate();
                break;
            case 24:
                ala alaVar = (ala) obj;
                alaVar.p0(false, true);
                alaVar.q0();
                if (alaVar.c.J1) {
                    bm.w1(alaVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((ota) obj).z0();
                break;
            case 26:
                iua iuaVar = (iua) obj;
                if (recyclerView == iuaVar.H) {
                    iuaVar.S += i2;
                }
                if (iuaVar.Q == null && iuaVar.R == 0) {
                    iuaVar.C();
                    break;
                }
                break;
            case 27:
                ((o0b) obj).O1.W();
                break;
            case 28:
                y0b y0bVar = (y0b) obj;
                View view2 = y0bVar.h2;
                FrameLayout frameLayout = y0bVar.c2;
                eg9 eg9Var2 = y0bVar.j1;
                for (int childCount = eg9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = eg9Var2.getChildAt(childCount);
                    int T = RecyclerView.T(childAt4);
                    if (T >= 0) {
                        if (T == 2) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        } else if (T == 1) {
                            f = childAt4.getY();
                            objArr = true;
                            float height = frameLayout.getHeight() + f;
                            if (objArr != false && height >= 0.0f) {
                                z = false;
                            }
                            if (y0bVar.m2 != z) {
                                y0bVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new ic8((byte) 14, (Object) y0bVar, z)).start();
                            }
                            y0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                            frameLayout.setVisibility(objArr == true ? 0 : 8);
                            frameLayout.setTranslationY(f);
                            break;
                        } else if (T == 0) {
                            y = childAt4.getY();
                            measuredHeight = frameLayout.getMeasuredHeight();
                        }
                        f = y - measuredHeight;
                        objArr = true;
                        float height2 = frameLayout.getHeight() + f;
                        if (objArr != false) {
                            z = false;
                        }
                        if (y0bVar.m2 != z) {
                        }
                        y0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (y0bVar.m2 != z) {
                }
                y0bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((t4b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
