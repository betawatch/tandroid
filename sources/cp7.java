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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cp7 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        qf9 qf9Var;
        a aVar;
        byte b = this.a;
        bv8 bv8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    bm.w1(((ep7) obj).P1.getEditText());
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
                    bm.w1(((ci8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                sr8 sr8Var = (sr8) obj;
                mr8 mr8Var = sr8Var.h1;
                if (i == 0) {
                    int M = bm.M(13.0f);
                    int i2 = sr8Var.u1;
                    int i3 = sr8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && mr8Var.canScrollVertically(1) && (qf9Var = (qf9) mr8Var.M(0)) != null) {
                        View view = qf9Var.a;
                        if (view.getTop() > bm.M(7.0f)) {
                            mr8Var.B0(0, view.getTop() - bm.M(7.0f), null);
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
                    gg9 gg9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        gg9Var.B0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = gg9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.B0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                ot8 ot8Var = (ot8) obj;
                if (i == 1) {
                    ot8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        bv8 bv8Var2 = (bv8) ot8Var.getChildAt(i4);
                        if (bv8Var == null || bv8Var2.a > bv8Var.a) {
                            bv8Var = bv8Var2;
                        }
                    }
                    if (bv8Var != null) {
                        ot8Var.G1(bv8Var, true);
                        ot8Var.m3 = false;
                        ot8Var.B0(0, bv8Var.getTop() - ((ot8Var.getMeasuredHeight() - bv8Var.getMeasuredHeight()) / 2), bm.H);
                    }
                    ot8Var.H1();
                    break;
                } else {
                    bm.r(ot8Var.n3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((w89) obj).w = false;
                    break;
                }
                break;
            case 12:
                gg9 gg9Var2 = (gg9) obj;
                boolean z = gg9Var2.u2;
                if (i == 0) {
                    if (z) {
                        gg9Var2.u2 = false;
                        uv7.e().k(uv7.m1, 512);
                    }
                } else if (!z && gg9Var2.w1) {
                    gg9Var2.u2 = true;
                    uv7.e().k(101, 512);
                }
                if (i != 0 && gg9Var2.M1 != null) {
                    dx4 dx4Var = gg9Var2.d1;
                    if (dx4Var != null) {
                        bm.r(dx4Var);
                        gg9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        gg9Var2.L1.y(obtain);
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    gg9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = gg9Var2.M1;
                    gg9Var2.r1(view2, 0.0f, 0.0f, false);
                    gg9Var2.M1 = null;
                    gg9Var2.u1(view2, null);
                    gg9Var2.O1 = false;
                }
                xg9 xg9Var = gg9Var2.Z0;
                if (xg9Var != null) {
                    xg9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                gg9Var2.J1 = z2;
                if (z2) {
                    gg9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    km9 km9Var = (km9) obj;
                    if (km9Var.h != null) {
                        int h = (oh0.h(km9Var.G) - km9Var.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
                        float f2 = km9Var.E;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    km9Var.h.C0(round, uv7.d3, f73.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    bm.w1(((bn9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                a5a a5aVar = (a5a) obj;
                if (i == 1) {
                    bm.w1(a5aVar.G.getCurrentFocus());
                }
                a5aVar.a();
                break;
            case 19:
                if (i == 0) {
                    taa taaVar = (taa) obj;
                    if (taaVar.Z1) {
                        taaVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    bm.w1(((uba) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                ada adaVar = (ada) obj;
                if (i == 0) {
                    adaVar.W = true;
                    adaVar.invalidate();
                }
                if (i == 1) {
                    adaVar.W = false;
                    kq kqVar = adaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) kqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) kqVar.c).cancel();
                        kqVar.c = null;
                    }
                    bm.w1(adaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    cla claVar = (cla) obj;
                    if (claVar.F != null) {
                        lva lvaVar = claVar.d;
                        if (lvaVar == null || !lvaVar.x()) {
                            float f4 = claVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                akc akcVar = claVar.c;
                                if (f4 >= 0.5f) {
                                    akcVar.B0(0, (int) (-(claVar.b0 - claVar.a0)), f73.h);
                                    break;
                                } else {
                                    akcVar.B0(0, (int) Math.ceil(claVar.a0 - claVar.c0), f73.h);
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
    @Override // xg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ym5 ym5Var;
        tt3 tt3Var;
        nf9 nf9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                vt7 vt7Var = (vt7) obj;
                if (!vt7Var.r && !vt7Var.s && vt7Var.w && vt7Var.a.g3.M0() >= vt7Var.a.h3.E.size() - 6) {
                    vt7Var.g0(false);
                    break;
                }
                break;
            case 3:
                ci8 ci8Var = (ci8) obj;
                if (ci8Var.K == null) {
                    int K0 = ci8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(ci8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > ci8Var.N.A() - 2 && !ci8Var.r && !ci8Var.s) {
                        ci8Var.j0(ci8Var.w, ci8Var.x, ci8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                tq8 tq8Var = (tq8) obj;
                if (i2 != 0 && (ym5Var = tq8Var.h) != null) {
                    ym5Var.a();
                }
                hpb hpbVar = tq8Var.R;
                if (hpbVar != null && hpbVar.s) {
                    fpb delegate = hpbVar.getDelegate();
                    if (delegate instanceof wq8) {
                        wyb wybVar = tq8Var.c;
                        View H = wybVar.H((wq8) delegate);
                        hh9 V = H != null ? wybVar.V(H) : null;
                        if (V != null) {
                            View view = V.a;
                            int direction = tq8Var.R.getDirection();
                            hpb hpbVar2 = tq8Var.R;
                            if (direction == 0) {
                                hpbVar2.setTranslationY((view.getY() - bm.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                hpbVar2.setTranslationY(view.getY());
                            }
                            qb6 qb6Var = tq8Var.d;
                            if (!qb6Var.c.h(view) || !qb6Var.d.h(view)) {
                                tq8Var.R.f();
                                break;
                            }
                        } else {
                            tq8Var.R.f();
                            break;
                        }
                    } else {
                        tq8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                sr8 sr8Var = (sr8) obj;
                if (sr8Var.h1.getChildCount() > 0) {
                    sr8Var.B0();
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
                ot8 ot8Var = (ot8) obj;
                if (recyclerView.getScrollState() == 1) {
                    ot8Var.G1(null, true);
                }
                ot8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).Q0();
                break;
            case 9:
                tw8 tw8Var = (tw8) obj;
                if (!tw8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(tw8Var.b.M0() - tw8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && tw8Var.b.M0() >= b2 - 10) {
                        tw8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                w89 w89Var = (w89) obj;
                if (!w89Var.w) {
                    w89Var.h.a(w89Var.f(w89Var.c()), true);
                    break;
                }
                break;
            case 11:
                md9 md9Var = (md9) obj;
                zc9 zc9Var = md9Var.b;
                int[] iArr = md9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof kd9) {
                        ((kd9) childAt).h = min;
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
                    if (childAt2 instanceof kd9) {
                        ((kd9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < zc9Var.getChildCount() - 1; i4++) {
                    View childAt3 = zc9Var.getChildAt(i4);
                    if (childAt3 instanceof kd9) {
                        ((kd9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                md9Var.invalidate();
                break;
            case 12:
                gg9 gg9Var = (gg9) obj;
                Rect rect = gg9Var.F1;
                xg9 xg9Var = gg9Var.Z0;
                if (xg9Var != null) {
                    xg9Var.b(recyclerView, i, i2);
                }
                if (gg9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    zv9 zv9Var = gg9Var.C1;
                    if (zv9Var != null) {
                        zv9Var.setBounds(rect);
                    }
                    gg9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                gg9Var.R0(false);
                if (i2 != 0 && (nf9Var = gg9Var.e1) != null) {
                    nf9Var.c();
                }
                rf9 rf9Var = gg9Var.T1;
                if (rf9Var != null) {
                    gg9Var.k1(rf9Var, 700, false);
                    break;
                }
                break;
            case 13:
                qk9 qk9Var = (qk9) obj;
                qk9Var.e.invalidate();
                rk9 rk9Var = qk9Var.w;
                int i5 = rk9.r1;
                rk9Var.b.invalidate();
                break;
            case 14:
                km9 km9Var = (km9) obj;
                if (km9Var.j0()) {
                    km9Var.d.q(false);
                }
                km9Var.z0();
                break;
            case 15:
                ((jm9) obj).T0();
                break;
            case 17:
                ((xa8) obj).run();
                break;
            case 19:
                taa taaVar = (taa) obj;
                taaVar.Z0();
                if (taaVar.j1.J1 && !taaVar.Z1) {
                    bm.w1(taaVar.b);
                    break;
                }
                break;
            case 20:
                iba ibaVar = (iba) obj;
                if (ibaVar.U0()) {
                    ibaVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((lba) obj).T0();
                break;
            case 23:
                ada adaVar = (ada) obj;
                adaVar.a();
                adaVar.invalidate();
                break;
            case 24:
                cla claVar = (cla) obj;
                claVar.p0(false, true);
                claVar.q0();
                if (claVar.c.J1) {
                    bm.w1(claVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((qta) obj).z0();
                break;
            case 26:
                kua kuaVar = (kua) obj;
                if (recyclerView == kuaVar.H) {
                    kuaVar.S += i2;
                }
                if (kuaVar.Q == null && kuaVar.R == 0) {
                    kuaVar.C();
                    break;
                }
                break;
            case 27:
                ((q0b) obj).O1.W();
                break;
            case 28:
                a1b a1bVar = (a1b) obj;
                View view2 = a1bVar.h2;
                FrameLayout frameLayout = a1bVar.c2;
                gg9 gg9Var2 = a1bVar.j1;
                for (int childCount = gg9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = gg9Var2.getChildAt(childCount);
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
                            if (a1bVar.m2 != z) {
                                a1bVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new kc8((byte) 14, (Object) a1bVar, z)).start();
                            }
                            a1bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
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
                        if (a1bVar.m2 != z) {
                        }
                        a1bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (a1bVar.m2 != z) {
                }
                a1bVar.A1 = f <= 0.0f ? 0 : bm.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((v4b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
