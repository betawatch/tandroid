// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class br2 extends ug9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ br2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ug9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        bva bvaVar;
        bva bvaVar2;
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
                pz3 pz3Var = (pz3) obj;
                if (i == 0 && pz3Var.n >= 0.0f && !pz3Var.b.canScrollVertically(-1)) {
                    pz3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                n14 n14Var = (n14) obj;
                n14Var.d0 = i == 1;
                if (i != 0) {
                    n14Var.b0 = System.currentTimeMillis() - n14.g0;
                }
                n14Var.invalidate();
                break;
            case 15:
                if (i == 0) {
                    t25 t25Var = (t25) obj;
                    if (t25Var.i2) {
                        t25Var.i2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((l45) obj).g++;
                break;
            case 17:
                h75 h75Var = (h75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + h75Var.q0().getBottom();
                    float f = h75Var.w;
                    dg9 dg9Var = h75Var.c;
                    if (f <= 0.5f) {
                        if ((dg9Var.getLayoutManager() != null ? h75Var.c.getLayoutManager().m(0) : null) != null) {
                            if (h75Var.r0() + r7.getTop() < 0.0f) {
                                h75Var.c.B0(0, Math.round(h75Var.r0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        dg9Var.B0(0, h75Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                ni5 ni5Var = (ni5) obj;
                if (i == 0) {
                    float f2 = ni5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) ni5Var).actionBar;
                        int bottom = aVar.getBottom();
                        pg9 layoutManager = ni5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            ni5Var.N.B0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = ni5Var.N.getLayoutManager() != null ? ni5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            ni5Var.N.B0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                bj5 bj5Var = (bj5) obj;
                if (i == 1) {
                    bj5Var.f.r.m();
                    bm.w1(bj5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    bm.w1(((gj5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    bm.w1(((wj5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                sy5 sy5Var = (sy5) obj;
                if (i == 1) {
                    bvaVar = ((e) sy5Var).simpleActionBar;
                    if (bvaVar.N) {
                        bvaVar2 = ((e) sy5Var).simpleActionBar;
                        bm.w1(bvaVar2.getSearchField());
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
                f87 f87Var = (f87) obj;
                f87Var.g3 = i != 0;
                f87Var.h3 = i == 1;
                break;
        }
    }

    @Override // ug9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        tz3 tz3Var;
        int i3;
        tz3 tz3Var2;
        hj4 hj4Var;
        lw3 lw3Var;
        a aVar;
        st3 st3Var;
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
                    qr7 qr7Var = qz0Var.W;
                    if (qr7Var != null && qr7Var.getTop() == qz0Var.b0) {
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
                um5 um5Var = dl3Var.K;
                if (um5Var != null) {
                    um5Var.f(true);
                    break;
                }
                break;
            case 7:
                jz3 jz3Var = (jz3) obj;
                hz3 hz3Var = jz3Var.c;
                a04 a04Var = jz3Var.r;
                int i7 = a04.y1;
                a04Var.b.invalidate();
                if (a04Var.d && jz3Var.b.J1 && (tz3Var = jz3Var.d) != null && tz3Var.e != null) {
                    a04Var.B0();
                }
                if (jz3Var.e.L0() + 7 >= hz3Var.b() - 1) {
                    hz3Var.F();
                    break;
                }
                break;
            case 8:
                pz3 pz3Var = (pz3) obj;
                oz3 oz3Var = pz3Var.c;
                fz3 fz3Var = pz3Var.b;
                a04 a04Var2 = pz3Var.s;
                int i8 = a04.y1;
                a04Var2.b.invalidate();
                if (pz3Var.n < 0.0f) {
                    i3 = pz3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < fz3Var.getChildCount()) {
                            View childAt = fz3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > pz3Var.n + fz3Var.getPaddingTop()) {
                                fz3Var.getClass();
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
                int size = oz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = oz3Var.E.keyAt(size);
                        int valueAt = oz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    pz3Var.e.j(i4, true);
                }
                if (a04Var2.d && fz3Var.J1 && (tz3Var2 = pz3Var.f) != null && tz3Var2.e != null) {
                    a04Var2.B0();
                    break;
                }
                break;
            case 9:
                l14 l14Var = (l14) obj;
                d14 d14Var = l14Var.l1;
                if (d14Var != null && l14Var.m1.J1 && d14Var.x) {
                    d14Var.x = false;
                    d14Var.invalidate();
                    break;
                }
                break;
            case 10:
                n14 n14Var = (n14) obj;
                if (i2 != 0) {
                    n14Var.b0 = System.currentTimeMillis() - n14.g0;
                    n14Var.invalidate();
                    break;
                }
                break;
            case 11:
                mj4 mj4Var = (mj4) obj;
                if (mj4Var.a.J1 && (hj4Var = mj4Var.L) != null && (lw3Var = hj4Var.b) != null) {
                    if (lw3Var.e) {
                        lw3Var.m(true);
                        break;
                    } else {
                        lw3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                fk4 fk4Var = (fk4) obj;
                fk4Var.G.invalidate();
                fk4Var.invalidate();
                break;
            case 13:
                ((al4) obj).A0();
                break;
            case 14:
                ((y05) obj).G0();
                break;
            case 15:
                t25 t25Var = (t25) obj;
                t25Var.e1();
                if (t25Var.j1.J1 && !t25Var.i2) {
                    bm.w1(t25Var.b);
                    break;
                }
                break;
            case 16:
                ((l45) obj).h(i, i2);
                break;
            case 17:
                ((h75) obj).s.invalidate();
                break;
            case 18:
                ni5 ni5Var = (ni5) obj;
                bj1 bj1Var = ni5Var.A0;
                if (bj1Var == null) {
                    bj1Var = (bj1) ni5Var.D0(ni5Var.a0);
                    ni5Var.A0 = bj1Var;
                }
                int measuredHeight = bj1Var.getMeasuredHeight();
                aVar = ((e) ni5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = ni5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                ni5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(ni5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                ni5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                ni5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                ni5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                float f2 = ni5Var.B0;
                bj1 bj1Var2 = ni5Var.A0;
                if (f2 >= 1.0f) {
                    bj1Var2.setTranslationY(top - f);
                    break;
                } else {
                    bj1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                bj5 bj5Var = (bj5) obj;
                int K0 = bj5Var.r.K0();
                View childAt2 = bj5Var.n.getChildAt(0);
                ((on0) bj5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < bj5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (st3Var = bj5Var.q0) != null) {
                    st3Var.f(i, i2);
                    bj5Var.h0();
                    break;
                }
                break;
            case 22:
                xm5 xm5Var = (xm5) obj;
                if (xm5Var.a.J1) {
                    bm.w1(xm5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                nb6 nb6Var = (nb6) recyclerView.getLayoutManager();
                j77 j77Var = (j77) obj;
                a77 a77Var = j77Var.C;
                if (j77Var.x && !j77Var.w && nb6Var != null) {
                    if (j77Var.f.b() - nb6Var.M0() < 10) {
                        bm.r(a77Var);
                        bm.f3(a77Var);
                        break;
                    }
                }
                break;
            case 26:
                f87 f87Var = (f87) obj;
                pg9 layoutManager = f87Var.getLayoutManager();
                g87 g87Var = f87Var.k3;
                z77 z77Var = g87Var.d;
                int M0 = layoutManager == z77Var ? z77Var.M0() : g87Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    w77 w77Var = g87Var.f;
                    if (M0 > w77Var.N0 - 5 && w77Var.v0 == 0 && (str = w77Var.t0) != null && str.length() != 0 && (user = w77Var.x0) != null && (str2 = w77Var.s0) != null) {
                        w77Var.T(true, user, str2, w77Var.t0);
                    }
                }
                boolean z2 = !f87Var.canScrollVertically(-1);
                f87Var.canScrollVertically(1);
                g87Var.n(z2);
                g87Var.b();
                break;
            case 27:
                wb7 wb7Var = (wb7) obj;
                ka1 ka1Var = wb7Var.b;
                cv cvVar = wb7Var.f;
                for (int i9 = 0; i9 < cvVar.getChildCount(); i9++) {
                    View childAt3 = cvVar.getChildAt(i9);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).D3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                qb7 qb7Var = wb7Var.e;
                if (qb7Var != null) {
                    qb7Var.v();
                    break;
                }
                break;
            case 28:
                ((bd7) obj).K.invalidate();
                break;
            case 29:
                ld7 ld7Var = (ld7) obj;
                int K02 = ld7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(ld7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !ld7Var.W && !ld7Var.F && !ld7Var.y.isEmpty() && K02 + abs >= b2 - 5 && ld7Var.E) {
                    ld7Var.i0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
