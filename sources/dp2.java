// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dp2 extends kb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kb9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        cpa cpaVar;
        cpa cpaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fp2 fp2Var = (fp2) obj;
                if (i == 0) {
                    fp2Var.e = !fp2Var.d.canScrollVertically(-1);
                    fp2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    hl.u1(((vy2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                ax3 ax3Var = (ax3) obj;
                if (i == 0 && ax3Var.n >= 0.0f && !ax3Var.b.canScrollVertically(-1)) {
                    ax3Var.n = -1.0f;
                    break;
                }
                break;
            case 9:
                zy3 zy3Var = (zy3) obj;
                zy3Var.d0 = i == 1;
                if (i != 0) {
                    zy3Var.b0 = System.currentTimeMillis() - zy3.g0;
                }
                zy3Var.invalidate();
                break;
            case 13:
                if (i == 0) {
                    ty4 ty4Var = (ty4) obj;
                    if (ty4Var.m2) {
                        ty4Var.m2 = false;
                        break;
                    }
                }
                break;
            case 14:
                ((n05) obj).g++;
                break;
            case 15:
                e35 e35Var = (e35) obj;
                if (i == 0) {
                    int M = hl.M(16.0f) + e35Var.o0().getBottom();
                    float f = e35Var.w;
                    ra9 ra9Var = e35Var.c;
                    if (f <= 0.5f) {
                        if ((ra9Var.getLayoutManager() != null ? e35Var.c.getLayoutManager().m(0) : null) != null) {
                            if (e35Var.p0() + r7.getTop() < 0.0f) {
                                e35Var.c.z0(0, Math.round(e35Var.p0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        ra9Var.z0(0, e35Var.r - M, null);
                        break;
                    }
                }
                break;
            case 16:
                fe5 fe5Var = (fe5) obj;
                if (i == 0) {
                    float f2 = fe5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) fe5Var).actionBar;
                        int bottom = aVar.getBottom();
                        fb9 layoutManager = fe5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            fe5Var.N.z0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = fe5Var.N.getLayoutManager() != null ? fe5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            fe5Var.N.z0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 17:
                te5 te5Var = (te5) obj;
                if (i == 1) {
                    te5Var.f.r.m();
                    hl.u1(te5Var.f.r);
                    break;
                }
                break;
            case 18:
                if (i == 1) {
                    hl.u1(((ze5) obj).c);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    hl.u1(((pf5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 21:
                ku5 ku5Var = (ku5) obj;
                if (i == 1) {
                    cpaVar = ((e) ku5Var).simpleActionBar;
                    if (cpaVar.L) {
                        cpaVar2 = ((e) ku5Var).simpleActionBar;
                        hl.u1(cpaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    hl.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 24:
                g47 g47Var = (g47) obj;
                g47Var.f3 = i != 0;
                g47Var.g3 = i == 1;
                break;
            case 28:
                if (i == 1) {
                    hl.u1(((bl7) obj).T1.getEditText());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    hl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        ex3 ex3Var;
        int i3;
        ex3 ex3Var2;
        lg4 lg4Var;
        zt3 zt3Var;
        a aVar;
        gr3 gr3Var;
        String str;
        TLRPC.User user;
        String str2;
        byte b = this.a;
        int i4 = -1;
        boolean z = false;
        int i5 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                hp2 hp2Var = ((fp2) obj).f;
                int i6 = hp2.P1;
                hp2Var.b.invalidate();
                break;
            case 1:
                ap2 ap2Var = (ap2) obj;
                ap2Var.n.G1.b(ap2Var.d);
                break;
            case 3:
                ((cz2) obj).a1();
                break;
            case 4:
                pf3 pf3Var = (pf3) obj;
                iy0 iy0Var = pf3Var.t1;
                if (iy0Var != null) {
                    pn7 pn7Var = iy0Var.o0;
                    if (pn7Var != null && pn7Var.getTop() == iy0Var.q0) {
                        z = true;
                    }
                    pf3Var.v1 = !z;
                    iy0Var.invalidate();
                    break;
                }
                break;
            case 5:
                ui3 ui3Var = (ui3) obj;
                ui3Var.invalidate();
                ui3Var.c();
                ni5 ni5Var = ui3Var.K;
                if (ni5Var != null) {
                    ni5Var.f(true);
                    break;
                }
                break;
            case 6:
                tw3 tw3Var = (tw3) obj;
                rw3 rw3Var = tw3Var.c;
                lx3 lx3Var = tw3Var.r;
                int i7 = lx3.C1;
                lx3Var.b.invalidate();
                if (lx3Var.d && tw3Var.b.J1 && (ex3Var = tw3Var.d) != null && ex3Var.e != null) {
                    lx3Var.H0();
                }
                if (tw3Var.e.L0() + 7 >= rw3Var.b() - 1) {
                    rw3Var.F();
                    break;
                }
                break;
            case 7:
                ax3 ax3Var = (ax3) obj;
                zw3 zw3Var = ax3Var.c;
                pw3 pw3Var = ax3Var.b;
                lx3 lx3Var2 = ax3Var.s;
                int i8 = lx3.C1;
                lx3Var2.b.invalidate();
                if (ax3Var.n < 0.0f) {
                    i3 = ax3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < pw3Var.getChildCount()) {
                            View childAt = pw3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > ax3Var.n + pw3Var.getPaddingTop()) {
                                pw3Var.getClass();
                                i3 = RecyclerView.S(childAt);
                            } else {
                                i5++;
                            }
                        } else {
                            i3 = -1;
                        }
                    }
                    if (i3 == -1) {
                    }
                }
                int size = zw3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = zw3Var.E.keyAt(size);
                        int valueAt = zw3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    ax3Var.e.j(i4, true);
                }
                if (lx3Var2.d && pw3Var.J1 && (ex3Var2 = ax3Var.f) != null && ex3Var2.e != null) {
                    lx3Var2.H0();
                    break;
                }
                break;
            case 8:
                xy3 xy3Var = (xy3) obj;
                py3 py3Var = xy3Var.p1;
                if (py3Var != null && xy3Var.q1.J1 && py3Var.x) {
                    py3Var.x = false;
                    py3Var.invalidate();
                    break;
                }
                break;
            case 9:
                zy3 zy3Var = (zy3) obj;
                if (i2 != 0) {
                    zy3Var.b0 = System.currentTimeMillis() - zy3.g0;
                    zy3Var.invalidate();
                    break;
                }
                break;
            case 10:
                qg4 qg4Var = (qg4) obj;
                if (qg4Var.a.J1 && (lg4Var = qg4Var.L) != null && (zt3Var = lg4Var.b) != null) {
                    if (zt3Var.e) {
                        zt3Var.k(true);
                        break;
                    } else {
                        zt3Var.d();
                        break;
                    }
                }
                break;
            case 11:
                ih4 ih4Var = (ih4) obj;
                ih4Var.G.invalidate();
                ih4Var.invalidate();
                break;
            case 12:
                ((ei4) obj).G0();
                break;
            case 13:
                ty4 ty4Var = (ty4) obj;
                ty4Var.k1();
                if (ty4Var.n1.J1 && !ty4Var.m2) {
                    hl.u1(ty4Var.b);
                    break;
                }
                break;
            case 14:
                ((n05) obj).h(i, i2);
                break;
            case 15:
                ((e35) obj).s.invalidate();
                break;
            case 16:
                fe5 fe5Var = (fe5) obj;
                rh1 rh1Var = fe5Var.A0;
                if (rh1Var == null) {
                    rh1Var = (rh1) fe5Var.B0(fe5Var.a0);
                    fe5Var.A0 = rh1Var;
                }
                int measuredHeight = rh1Var.getMeasuredHeight();
                aVar = ((e) fe5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = fe5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                fe5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(fe5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                fe5Var.A0.b.setAlpha(hl.S1(1.0f, 0.0f, min));
                fe5Var.A0.f.setAlpha(hl.S1(1.0f, 0.0f, min));
                fe5Var.A0.c.setAlpha(hl.S1(0.0f, 1.0f, min2));
                float f2 = fe5Var.B0;
                rh1 rh1Var2 = fe5Var.A0;
                if (f2 >= 1.0f) {
                    rh1Var2.setTranslationY(top - f);
                    break;
                } else {
                    rh1Var2.setTranslationY(0.0f);
                    break;
                }
            case 17:
                te5 te5Var = (te5) obj;
                int K0 = te5Var.r.K0();
                View childAt2 = te5Var.n.getChildAt(0);
                ((fm0) te5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < te5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (gr3Var = te5Var.q0) != null) {
                    gr3Var.f(i, i2);
                    te5Var.f0();
                    break;
                }
                break;
            case 20:
                ri5 ri5Var = (ri5) obj;
                if (ri5Var.a.J1) {
                    hl.u1(ri5Var.fragmentView);
                    break;
                }
                break;
            case 23:
                e76 e76Var = (e76) recyclerView.getLayoutManager();
                k37 k37Var = (k37) obj;
                b37 b37Var = k37Var.C;
                if (k37Var.x && !k37Var.w && e76Var != null) {
                    if (k37Var.f.b() - e76Var.M0() < 10) {
                        hl.r(b37Var);
                        hl.d3(b37Var);
                        break;
                    }
                }
                break;
            case 24:
                g47 g47Var = (g47) obj;
                fb9 layoutManager = g47Var.getLayoutManager();
                h47 h47Var = g47Var.j3;
                a47 a47Var = h47Var.d;
                int M0 = layoutManager == a47Var ? a47Var.M0() : h47Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    x37 x37Var = h47Var.f;
                    if (M0 > x37Var.N0 - 5 && x37Var.v0 == 0 && (str = x37Var.t0) != null && str.length() != 0 && (user = x37Var.x0) != null && (str2 = x37Var.s0) != null) {
                        x37Var.T(true, user, str2, x37Var.t0);
                    }
                }
                boolean z2 = !g47Var.canScrollVertically(-1);
                g47Var.canScrollVertically(1);
                h47Var.n(z2);
                h47Var.b();
                break;
            case 25:
                v77 v77Var = (v77) obj;
                y81 y81Var = v77Var.b;
                fu fuVar = v77Var.f;
                for (int i9 = 0; i9 < fuVar.getChildCount(); i9++) {
                    View childAt3 = fuVar.getChildAt(i9);
                    if (childAt3 instanceof fc2) {
                        ((fc2) childAt3).B3(y81Var.getMeasuredWidth(), y81Var.getBackgroundSizeY());
                    }
                }
                p77 p77Var = v77Var.e;
                if (p77Var != null) {
                    p77Var.v();
                    break;
                }
                break;
            case 26:
                ((z87) obj).K.invalidate();
                break;
            case 27:
                i97 i97Var = (i97) obj;
                int K02 = i97Var.h.K0();
                int abs = K02 != -1 ? Math.abs(i97Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !i97Var.W && !i97Var.F && !i97Var.y.isEmpty() && K02 + abs >= b2 - 5 && i97Var.E) {
                    i97Var.g0();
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
