// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class br2 extends vg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ br2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vg9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        cva cvaVar;
        cva cvaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                gr2 gr2Var = (gr2) obj;
                if (i == 0) {
                    gr2Var.e = !gr2Var.d.canScrollVertically(-1);
                    gr2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bm.w1(((b13) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                qz3 qz3Var = (qz3) obj;
                if (i == 0 && qz3Var.n >= 0.0f && !qz3Var.b.canScrollVertically(-1)) {
                    qz3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                o14 o14Var = (o14) obj;
                o14Var.d0 = i == 1;
                if (i != 0) {
                    o14Var.b0 = System.currentTimeMillis() - o14.g0;
                }
                o14Var.invalidate();
                break;
            case 15:
                if (i == 0) {
                    u25 u25Var = (u25) obj;
                    if (u25Var.i2) {
                        u25Var.i2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((m45) obj).g++;
                break;
            case 17:
                i75 i75Var = (i75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + i75Var.q0().getBottom();
                    float f = i75Var.w;
                    eg9 eg9Var = i75Var.c;
                    if (f <= 0.5f) {
                        if ((eg9Var.getLayoutManager() != null ? i75Var.c.getLayoutManager().m(0) : null) != null) {
                            if (i75Var.r0() + r7.getTop() < 0.0f) {
                                i75Var.c.B0(0, Math.round(i75Var.r0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        eg9Var.B0(0, i75Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                oi5 oi5Var = (oi5) obj;
                if (i == 0) {
                    float f2 = oi5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) oi5Var).actionBar;
                        int bottom = aVar.getBottom();
                        qg9 layoutManager = oi5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            oi5Var.N.B0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = oi5Var.N.getLayoutManager() != null ? oi5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            oi5Var.N.B0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                cj5 cj5Var = (cj5) obj;
                if (i == 1) {
                    cj5Var.f.r.m();
                    bm.w1(cj5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    bm.w1(((hj5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    bm.w1(((xj5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                ty5 ty5Var = (ty5) obj;
                if (i == 1) {
                    cvaVar = ((e) ty5Var).simpleActionBar;
                    if (cvaVar.N) {
                        cvaVar2 = ((e) ty5Var).simpleActionBar;
                        bm.w1(cvaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 24:
                if (i == 1) {
                    bm.w1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 26:
                g87 g87Var = (g87) obj;
                g87Var.g3 = i != 0;
                g87Var.h3 = i == 1;
                break;
        }
    }

    @Override // vg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        uz3 uz3Var;
        int i3;
        uz3 uz3Var2;
        ij4 ij4Var;
        mw3 mw3Var;
        a aVar;
        tt3 tt3Var;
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
                ir2 ir2Var = (ir2) obj;
                if (ir2Var.w1.J1) {
                    bm.w1(ir2Var.u1.r);
                    break;
                }
                break;
            case 1:
                ir2 ir2Var2 = ((gr2) obj).f;
                int i6 = ir2.L1;
                ir2Var2.b.invalidate();
                break;
            case 2:
                cr2 cr2Var = (cr2) obj;
                cr2Var.n.C1.b(cr2Var.d);
                break;
            case 4:
                ((i13) obj).U0();
                break;
            case 5:
                yh3 yh3Var = (yh3) obj;
                qz0 qz0Var = yh3Var.p1;
                if (qz0Var != null) {
                    rr7 rr7Var = qz0Var.W;
                    if (rr7Var != null && rr7Var.getTop() == qz0Var.b0) {
                        z = true;
                    }
                    yh3Var.r1 = !z;
                    qz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                dl3 dl3Var = (dl3) obj;
                dl3Var.invalidate();
                dl3Var.c();
                vm5 vm5Var = dl3Var.K;
                if (vm5Var != null) {
                    vm5Var.f(true);
                    break;
                }
                break;
            case 7:
                kz3 kz3Var = (kz3) obj;
                iz3 iz3Var = kz3Var.c;
                b04 b04Var = kz3Var.r;
                int i7 = b04.y1;
                b04Var.b.invalidate();
                if (b04Var.d && kz3Var.b.J1 && (uz3Var = kz3Var.d) != null && uz3Var.e != null) {
                    b04Var.B0();
                }
                if (kz3Var.e.L0() + 7 >= iz3Var.b() - 1) {
                    iz3Var.F();
                    break;
                }
                break;
            case 8:
                qz3 qz3Var = (qz3) obj;
                pz3 pz3Var = qz3Var.c;
                gz3 gz3Var = qz3Var.b;
                b04 b04Var2 = qz3Var.s;
                int i8 = b04.y1;
                b04Var2.b.invalidate();
                if (qz3Var.n < 0.0f) {
                    i3 = qz3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < gz3Var.getChildCount()) {
                            View childAt = gz3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > qz3Var.n + gz3Var.getPaddingTop()) {
                                gz3Var.getClass();
                                i3 = RecyclerView.T(childAt);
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
                int size = pz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = pz3Var.E.keyAt(size);
                        int valueAt = pz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    qz3Var.e.j(i4, true);
                }
                if (b04Var2.d && gz3Var.J1 && (uz3Var2 = qz3Var.f) != null && uz3Var2.e != null) {
                    b04Var2.B0();
                    break;
                }
                break;
            case 9:
                m14 m14Var = (m14) obj;
                e14 e14Var = m14Var.l1;
                if (e14Var != null && m14Var.m1.J1 && e14Var.x) {
                    e14Var.x = false;
                    e14Var.invalidate();
                    break;
                }
                break;
            case 10:
                o14 o14Var = (o14) obj;
                if (i2 != 0) {
                    o14Var.b0 = System.currentTimeMillis() - o14.g0;
                    o14Var.invalidate();
                    break;
                }
                break;
            case 11:
                nj4 nj4Var = (nj4) obj;
                if (nj4Var.a.J1 && (ij4Var = nj4Var.L) != null && (mw3Var = ij4Var.b) != null) {
                    if (mw3Var.e) {
                        mw3Var.m(true);
                        break;
                    } else {
                        mw3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                gk4 gk4Var = (gk4) obj;
                gk4Var.G.invalidate();
                gk4Var.invalidate();
                break;
            case 13:
                ((bl4) obj).A0();
                break;
            case 14:
                ((z05) obj).G0();
                break;
            case 15:
                u25 u25Var = (u25) obj;
                u25Var.e1();
                if (u25Var.j1.J1 && !u25Var.i2) {
                    bm.w1(u25Var.b);
                    break;
                }
                break;
            case 16:
                ((m45) obj).h(i, i2);
                break;
            case 17:
                ((i75) obj).s.invalidate();
                break;
            case 18:
                oi5 oi5Var = (oi5) obj;
                bj1 bj1Var = oi5Var.A0;
                if (bj1Var == null) {
                    bj1Var = (bj1) oi5Var.D0(oi5Var.a0);
                    oi5Var.A0 = bj1Var;
                }
                int measuredHeight = bj1Var.getMeasuredHeight();
                aVar = ((e) oi5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = oi5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                oi5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(oi5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                oi5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                oi5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                oi5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                float f2 = oi5Var.B0;
                bj1 bj1Var2 = oi5Var.A0;
                if (f2 >= 1.0f) {
                    bj1Var2.setTranslationY(top - f);
                    break;
                } else {
                    bj1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                cj5 cj5Var = (cj5) obj;
                int K0 = cj5Var.r.K0();
                View childAt2 = cj5Var.n.getChildAt(0);
                ((on0) cj5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < cj5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = cj5Var.q0) != null) {
                    tt3Var.f(i, i2);
                    cj5Var.h0();
                    break;
                }
                break;
            case 22:
                ym5 ym5Var = (ym5) obj;
                if (ym5Var.a.J1) {
                    bm.w1(ym5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                ob6 ob6Var = (ob6) recyclerView.getLayoutManager();
                k77 k77Var = (k77) obj;
                b77 b77Var = k77Var.C;
                if (k77Var.x && !k77Var.w && ob6Var != null) {
                    if (k77Var.f.b() - ob6Var.M0() < 10) {
                        bm.r(b77Var);
                        bm.f3(b77Var);
                        break;
                    }
                }
                break;
            case 26:
                g87 g87Var = (g87) obj;
                qg9 layoutManager = g87Var.getLayoutManager();
                h87 h87Var = g87Var.k3;
                a87 a87Var = h87Var.d;
                int M0 = layoutManager == a87Var ? a87Var.M0() : h87Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    x77 x77Var = h87Var.f;
                    if (M0 > x77Var.N0 - 5 && x77Var.v0 == 0 && (str = x77Var.t0) != null && str.length() != 0 && (user = x77Var.x0) != null && (str2 = x77Var.s0) != null) {
                        x77Var.T(true, user, str2, x77Var.t0);
                    }
                }
                boolean z2 = !g87Var.canScrollVertically(-1);
                g87Var.canScrollVertically(1);
                h87Var.n(z2);
                h87Var.b();
                break;
            case 27:
                xb7 xb7Var = (xb7) obj;
                ka1 ka1Var = xb7Var.b;
                cv cvVar = xb7Var.f;
                for (int i9 = 0; i9 < cvVar.getChildCount(); i9++) {
                    View childAt3 = cvVar.getChildAt(i9);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).D3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                rb7 rb7Var = xb7Var.e;
                if (rb7Var != null) {
                    rb7Var.v();
                    break;
                }
                break;
            case 28:
                ((cd7) obj).K.invalidate();
                break;
            case 29:
                md7 md7Var = (md7) obj;
                int K02 = md7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(md7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !md7Var.W && !md7Var.F && !md7Var.y.isEmpty() && K02 + abs >= b2 - 5 && md7Var.E) {
                    md7Var.i0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
