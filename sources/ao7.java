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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ao7 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ao7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        ie9 ie9Var;
        a aVar;
        byte b = this.a;
        vt8 vt8Var = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == 1) {
                    am.w1(((co7) obj).P1.getEditText());
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    am.w1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    am.w1(((vg8) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 5:
                mq8 mq8Var = (mq8) obj;
                gq8 gq8Var = mq8Var.h1;
                if (i == 0) {
                    int M = am.M(13.0f);
                    int i2 = mq8Var.u1;
                    int i3 = mq8Var.r0;
                    if (((i2 - i3) - M) + i3 < a.getCurrentActionBarHeight() && gq8Var.canScrollVertically(1) && (ie9Var = (ie9) gq8Var.L(0)) != null) {
                        View view = ie9Var.a;
                        if (view.getTop() > am.M(7.0f)) {
                            gq8Var.A0(0, view.getTop() - am.M(7.0f), null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                if (i == 0) {
                    aVar = ((e) premiumPreviewFragment).actionBar;
                    int M2 = am.M(16.0f) + aVar.getBottom();
                    float f = premiumPreviewFragment.g0;
                    ye9 ye9Var = premiumPreviewFragment.a;
                    if (f > 0.5f) {
                        ye9Var.A0(0, premiumPreviewFragment.d0 - M2, null);
                        break;
                    } else {
                        View m = ye9Var.getLayoutManager() != null ? premiumPreviewFragment.a.getLayoutManager().m(0) : null;
                        if (m != null && m.getTop() < 0) {
                            premiumPreviewFragment.a.A0(0, m.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 7:
                is8 is8Var = (is8) obj;
                if (i == 1) {
                    is8Var.m3 = true;
                }
                if (i == 0) {
                    for (int i4 = 0; i4 < recyclerView.getChildCount(); i4++) {
                        vt8 vt8Var2 = (vt8) is8Var.getChildAt(i4);
                        if (vt8Var == null || vt8Var2.a > vt8Var.a) {
                            vt8Var = vt8Var2;
                        }
                    }
                    if (vt8Var != null) {
                        is8Var.G1(vt8Var, true);
                        is8Var.m3 = false;
                        is8Var.A0(0, vt8Var.getTop() - ((is8Var.getMeasuredHeight() - vt8Var.getMeasuredHeight()) / 2), am.H);
                    }
                    is8Var.H1();
                    break;
                } else {
                    am.r(is8Var.n3);
                    break;
                }
            case 10:
                if (i == 0) {
                    ((o79) obj).w = false;
                    break;
                }
                break;
            case 12:
                ye9 ye9Var2 = (ye9) obj;
                boolean z = ye9Var2.u2;
                if (i == 0) {
                    if (z) {
                        ye9Var2.u2 = false;
                        ru7.e().k(ru7.m1, 512);
                    }
                } else if (!z && ye9Var2.w1) {
                    ye9Var2.u2 = true;
                    ru7.e().k(101, 512);
                }
                if (i != 0 && ye9Var2.M1 != null) {
                    lw4 lw4Var = ye9Var2.d1;
                    if (lw4Var != null) {
                        am.r(lw4Var);
                        ye9Var2.d1 = null;
                    }
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    try {
                        ye9Var2.L1.U(obtain);
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                    ye9Var2.M1.onTouchEvent(obtain);
                    obtain.recycle();
                    View view2 = ye9Var2.M1;
                    ye9Var2.r1(view2, 0.0f, 0.0f, false);
                    ye9Var2.M1 = null;
                    ye9Var2.u1(view2, null);
                    ye9Var2.O1 = false;
                }
                pf9 pf9Var = ye9Var2.Z0;
                if (pf9Var != null) {
                    pf9Var.a(recyclerView, i);
                }
                boolean z2 = i == 1 || i == 2;
                ye9Var2.J1 = z2;
                if (z2) {
                    ye9Var2.K1 = true;
                    break;
                }
                break;
            case 14:
                if (i == 0) {
                    bl9 bl9Var = (bl9) obj;
                    if (bl9Var.h != null) {
                        int h = (oh0.h(bl9Var.E) - bl9Var.E) - ((a.getCurrentActionBarHeight() - am.M(46.0f)) / 2);
                        float f2 = bl9Var.x;
                        if (f2 > 0.0f) {
                            float f3 = h;
                            if (f2 < f3) {
                                int round = f2 > f3 / 2.0f ? Math.round(f3 - f2) : -Math.round(f2);
                                if (round != 0) {
                                    bl9Var.h.B0(round, ru7.d3, r63.h);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                if (i == 1) {
                    am.w1(((sl9) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 18:
                p3a p3aVar = (p3a) obj;
                if (i == 1) {
                    am.w1(p3aVar.G.getCurrentFocus());
                }
                p3aVar.a();
                break;
            case 19:
                if (i == 0) {
                    i9a i9aVar = (i9a) obj;
                    if (i9aVar.Z1) {
                        i9aVar.Z1 = false;
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    am.w1(((jaa) obj).P1.getEditText());
                    break;
                }
                break;
            case 23:
                qba qbaVar = (qba) obj;
                if (i == 0) {
                    qbaVar.W = true;
                    qbaVar.invalidate();
                }
                if (i == 1) {
                    qbaVar.W = false;
                    jq jqVar = qbaVar.d;
                    ValueAnimator valueAnimator = (ValueAnimator) jqVar.c;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ((ValueAnimator) jqVar.c).cancel();
                        jqVar.c = null;
                    }
                    am.w1(qbaVar);
                    break;
                }
                break;
            case 24:
                if (i == 0) {
                    mja mjaVar = (mja) obj;
                    if (mjaVar.F != null) {
                        xta xtaVar = mjaVar.d;
                        if (xtaVar == null || !xtaVar.x()) {
                            float f4 = mjaVar.Z;
                            if (f4 > 0.0f && f4 < 1.0f) {
                                whc whcVar = mjaVar.c;
                                if (f4 >= 0.5f) {
                                    whcVar.A0(0, (int) (-(mjaVar.b0 - mjaVar.a0)), r63.h);
                                    break;
                                } else {
                                    whcVar.A0(0, (int) Math.ceil(mjaVar.a0 - mjaVar.c0), r63.h);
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
    @Override // pf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(RecyclerView recyclerView, int i, int i2) {
        yl5 yl5Var;
        ct3 ct3Var;
        fe9 fe9Var;
        float f;
        Object[] objArr;
        float y;
        int measuredHeight;
        byte b = this.a;
        boolean z = true;
        Object obj = this.b;
        switch (b) {
            case 1:
                ss7 ss7Var = (ss7) obj;
                if (!ss7Var.r && !ss7Var.s && ss7Var.w && ss7Var.a.g3.M0() >= ss7Var.a.h3.E.size() - 6) {
                    ss7Var.g0(false);
                    break;
                }
                break;
            case 3:
                vg8 vg8Var = (vg8) obj;
                if (vg8Var.K == null) {
                    int K0 = vg8Var.N.K0();
                    int abs = K0 == -1 ? 0 : Math.abs(vg8Var.N.M0() - K0) + 1;
                    if (abs > 0 && K0 + abs > vg8Var.N.A() - 2 && !vg8Var.r && !vg8Var.s) {
                        vg8Var.j0(vg8Var.w, vg8Var.x, vg8Var.a, true);
                        break;
                    }
                }
                break;
            case 4:
                np8 np8Var = (np8) obj;
                if (i2 != 0 && (yl5Var = np8Var.h) != null) {
                    yl5Var.a();
                }
                jnb jnbVar = np8Var.R;
                if (jnbVar != null && jnbVar.s) {
                    hnb delegate = jnbVar.getDelegate();
                    if (delegate instanceof qp8) {
                        zwb zwbVar = np8Var.c;
                        View G = zwbVar.G((qp8) delegate);
                        zf9 U = G != null ? zwbVar.U(G) : null;
                        if (U != null) {
                            View view = U.a;
                            int direction = np8Var.R.getDirection();
                            jnb jnbVar2 = np8Var.R;
                            if (direction == 0) {
                                jnbVar2.setTranslationY((view.getY() - am.M(166.0f)) + view.getMeasuredHeight());
                            } else {
                                jnbVar2.setTranslationY(view.getY());
                            }
                            pa6 pa6Var = np8Var.d;
                            if (!pa6Var.c.d(view) || !pa6Var.d.d(view)) {
                                np8Var.R.f();
                                break;
                            }
                        } else {
                            np8Var.R.f();
                            break;
                        }
                    } else {
                        np8Var.R.f();
                        break;
                    }
                }
                break;
            case 5:
                mq8 mq8Var = (mq8) obj;
                if (mq8Var.h1.getChildCount() > 0) {
                    mq8Var.B0();
                    break;
                }
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                premiumPreviewFragment.e0.invalidate();
                if (Build.VERSION.SDK_INT >= 31 && (ct3Var = premiumPreviewFragment.x0) != null) {
                    ct3Var.f(i, i2);
                    premiumPreviewFragment.o0();
                    break;
                }
                break;
            case 7:
                is8 is8Var = (is8) obj;
                if (recyclerView.getScrollState() == 1) {
                    is8Var.G1(null, true);
                }
                is8Var.invalidate();
                break;
            case 8:
                ((PrivacyControlActivity) obj).Q0();
                break;
            case 9:
                ov8 ov8Var = (ov8) obj;
                if (!ov8Var.getMessagesController().B0) {
                    int abs2 = Math.abs(ov8Var.b.M0() - ov8Var.b.K0()) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (abs2 > 0 && ov8Var.b.M0() >= b2 - 10) {
                        ov8Var.getMessagesController().F0(false);
                        break;
                    }
                }
                break;
            case 10:
                o79 o79Var = (o79) obj;
                if (!o79Var.w) {
                    o79Var.h.a(o79Var.f(o79Var.c()), true);
                    break;
                }
                break;
            case 11:
                ec9 ec9Var = (ec9) obj;
                bv bvVar = ec9Var.b;
                int[] iArr = ec9Var.g0;
                if (recyclerView.getChildCount() > 2) {
                    recyclerView.getLocationInWindow(iArr);
                    int i3 = iArr[0];
                    View childAt = recyclerView.getChildAt(0);
                    childAt.getLocationInWindow(iArr);
                    float min = ((1.0f - Math.min(1.0f, (-Math.min(iArr[0] - i3, 0.0f)) / childAt.getWidth())) * 0.39999998f) + 0.6f;
                    if (Float.isNaN(min)) {
                        min = 1.0f;
                    }
                    if (childAt instanceof cc9) {
                        ((cc9) childAt).h = min;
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
                    if (childAt2 instanceof cc9) {
                        ((cc9) childAt2).h = min2;
                    } else {
                        childAt2.setScaleX(min2);
                        childAt2.setScaleY(min2);
                    }
                }
                for (int i4 = 1; i4 < bvVar.getChildCount() - 1; i4++) {
                    View childAt3 = bvVar.getChildAt(i4);
                    if (childAt3 instanceof cc9) {
                        ((cc9) childAt3).h = 1.0f;
                    } else {
                        childAt3.setScaleX(1.0f);
                        childAt3.setScaleY(1.0f);
                    }
                }
                ec9Var.invalidate();
                break;
            case 12:
                ye9 ye9Var = (ye9) obj;
                Rect rect = ye9Var.F1;
                pf9 pf9Var = ye9Var.Z0;
                if (pf9Var != null) {
                    pf9Var.b(recyclerView, i, i2);
                }
                if (ye9Var.D1 != -1) {
                    rect.offset(-i, -i2);
                    pg0 pg0Var = ye9Var.C1;
                    if (pg0Var != null) {
                        pg0Var.setBounds(rect);
                    }
                    ye9Var.invalidate();
                } else {
                    rect.setEmpty();
                }
                ye9Var.Q0(false);
                if (i2 != 0 && (fe9Var = ye9Var.e1) != null) {
                    fe9Var.c();
                }
                je9 je9Var = ye9Var.T1;
                if (je9Var != null) {
                    ye9Var.k1(je9Var, 700, false);
                    break;
                }
                break;
            case 13:
                jj9 jj9Var = (jj9) obj;
                jj9Var.e.invalidate();
                kj9 kj9Var = jj9Var.w;
                int i5 = kj9.r1;
                kj9Var.b.invalidate();
                break;
            case 14:
                bl9 bl9Var = (bl9) obj;
                if (bl9Var.j0()) {
                    bl9Var.d.p(false);
                }
                bl9Var.A0();
                break;
            case 15:
                ((al9) obj).T0();
                break;
            case 17:
                ((p98) obj).run();
                break;
            case 19:
                i9a i9aVar = (i9a) obj;
                i9aVar.Z0();
                if (i9aVar.j1.J1 && !i9aVar.Z1) {
                    am.w1(i9aVar.b);
                    break;
                }
                break;
            case 20:
                x9a x9aVar = (x9a) obj;
                if (x9aVar.U0()) {
                    x9aVar.P1.a();
                    break;
                }
                break;
            case 21:
                ((aaa) obj).T0();
                break;
            case 23:
                qba qbaVar = (qba) obj;
                qbaVar.a();
                qbaVar.invalidate();
                break;
            case 24:
                mja mjaVar = (mja) obj;
                mjaVar.p0(false, true);
                mjaVar.q0();
                if (mjaVar.c.J1) {
                    am.w1(mjaVar.fragmentView);
                    break;
                }
                break;
            case 25:
                ((bsa) obj).z0();
                break;
            case 26:
                vsa vsaVar = (vsa) obj;
                if (recyclerView == vsaVar.H) {
                    vsaVar.S += i2;
                }
                if (vsaVar.Q == null && vsaVar.R == 0) {
                    vsaVar.C();
                    break;
                }
                break;
            case 27:
                ((aza) obj).O1.W();
                break;
            case 28:
                kza kzaVar = (kza) obj;
                View view2 = kzaVar.h2;
                FrameLayout frameLayout = kzaVar.c2;
                ye9 ye9Var2 = kzaVar.j1;
                for (int childCount = ye9Var2.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt4 = ye9Var2.getChildAt(childCount);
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
                            if (kzaVar.m2 != z) {
                                kzaVar.m2 = z;
                                if (z) {
                                    view2.setVisibility(0);
                                }
                                view2.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).withEndAction(new cb8((byte) 14, (Object) kzaVar, z)).start();
                            }
                            kzaVar.A1 = f <= 0.0f ? 0 : am.M(6.0f);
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
                        if (kzaVar.m2 != z) {
                        }
                        kzaVar.A1 = f <= 0.0f ? 0 : am.M(6.0f);
                        frameLayout.setVisibility(objArr == true ? 0 : 8);
                        frameLayout.setTranslationY(f);
                    }
                }
                f = 0.0f;
                objArr = false;
                float height22 = frameLayout.getHeight() + f;
                if (objArr != false) {
                }
                if (kzaVar.m2 != z) {
                }
                kzaVar.A1 = f <= 0.0f ? 0 : am.M(6.0f);
                frameLayout.setVisibility(objArr == true ? 0 : 8);
                frameLayout.setTranslationY(f);
            case 29:
                ((d3b) obj).P1.c();
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
