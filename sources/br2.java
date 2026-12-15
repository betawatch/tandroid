// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class br2 extends xg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ br2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xg9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        eva evaVar;
        eva evaVar2;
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
                    w25 w25Var = (w25) obj;
                    if (w25Var.i2) {
                        w25Var.i2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((o45) obj).g++;
                break;
            case 17:
                k75 k75Var = (k75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + k75Var.q0().getBottom();
                    float f = k75Var.w;
                    gg9 gg9Var = k75Var.c;
                    if (f <= 0.5f) {
                        if ((gg9Var.getLayoutManager() != null ? k75Var.c.getLayoutManager().m(0) : null) != null) {
                            if (k75Var.r0() + r7.getTop() < 0.0f) {
                                k75Var.c.B0(0, Math.round(k75Var.r0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        gg9Var.B0(0, k75Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                qi5 qi5Var = (qi5) obj;
                if (i == 0) {
                    float f2 = qi5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) qi5Var).actionBar;
                        int bottom = aVar.getBottom();
                        sg9 layoutManager = qi5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            qi5Var.N.B0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = qi5Var.N.getLayoutManager() != null ? qi5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            qi5Var.N.B0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                ej5 ej5Var = (ej5) obj;
                if (i == 1) {
                    ej5Var.f.r.m();
                    bm.w1(ej5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    bm.w1(((jj5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    bm.w1(((zj5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                vy5 vy5Var = (vy5) obj;
                if (i == 1) {
                    evaVar = ((e) vy5Var).simpleActionBar;
                    if (evaVar.N) {
                        evaVar2 = ((e) vy5Var).simpleActionBar;
                        bm.w1(evaVar2.getSearchField());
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
                i87 i87Var = (i87) obj;
                i87Var.g3 = i != 0;
                i87Var.h3 = i == 1;
                break;
        }
    }

    @Override // xg9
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
                    tr7 tr7Var = qz0Var.W;
                    if (tr7Var != null && tr7Var.getTop() == qz0Var.b0) {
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
                xm5 xm5Var = dl3Var.K;
                if (xm5Var != null) {
                    xm5Var.f(true);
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
                ((b15) obj).G0();
                break;
            case 15:
                w25 w25Var = (w25) obj;
                w25Var.e1();
                if (w25Var.j1.J1 && !w25Var.i2) {
                    bm.w1(w25Var.b);
                    break;
                }
                break;
            case 16:
                ((o45) obj).h(i, i2);
                break;
            case 17:
                ((k75) obj).s.invalidate();
                break;
            case 18:
                qi5 qi5Var = (qi5) obj;
                bj1 bj1Var = qi5Var.A0;
                if (bj1Var == null) {
                    bj1Var = (bj1) qi5Var.D0(qi5Var.a0);
                    qi5Var.A0 = bj1Var;
                }
                int measuredHeight = bj1Var.getMeasuredHeight();
                aVar = ((e) qi5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = qi5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                qi5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(qi5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                qi5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                qi5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                qi5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                float f2 = qi5Var.B0;
                bj1 bj1Var2 = qi5Var.A0;
                if (f2 >= 1.0f) {
                    bj1Var2.setTranslationY(top - f);
                    break;
                } else {
                    bj1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                ej5 ej5Var = (ej5) obj;
                int K0 = ej5Var.r.K0();
                View childAt2 = ej5Var.n.getChildAt(0);
                ((on0) ej5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ej5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (tt3Var = ej5Var.q0) != null) {
                    tt3Var.f(i, i2);
                    ej5Var.h0();
                    break;
                }
                break;
            case 22:
                an5 an5Var = (an5) obj;
                if (an5Var.a.J1) {
                    bm.w1(an5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                qb6 qb6Var = (qb6) recyclerView.getLayoutManager();
                m77 m77Var = (m77) obj;
                d77 d77Var = m77Var.C;
                if (m77Var.x && !m77Var.w && qb6Var != null) {
                    if (m77Var.f.b() - qb6Var.M0() < 10) {
                        bm.r(d77Var);
                        bm.f3(d77Var);
                        break;
                    }
                }
                break;
            case 26:
                i87 i87Var = (i87) obj;
                sg9 layoutManager = i87Var.getLayoutManager();
                j87 j87Var = i87Var.k3;
                c87 c87Var = j87Var.d;
                int M0 = layoutManager == c87Var ? c87Var.M0() : j87Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    z77 z77Var = j87Var.f;
                    if (M0 > z77Var.N0 - 5 && z77Var.v0 == 0 && (str = z77Var.t0) != null && str.length() != 0 && (user = z77Var.x0) != null && (str2 = z77Var.s0) != null) {
                        z77Var.T(true, user, str2, z77Var.t0);
                    }
                }
                boolean z2 = !i87Var.canScrollVertically(-1);
                i87Var.canScrollVertically(1);
                j87Var.n(z2);
                j87Var.b();
                break;
            case 27:
                zb7 zb7Var = (zb7) obj;
                ka1 ka1Var = zb7Var.b;
                cv cvVar = zb7Var.f;
                for (int i9 = 0; i9 < cvVar.getChildCount(); i9++) {
                    View childAt3 = cvVar.getChildAt(i9);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).D3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                tb7 tb7Var = zb7Var.e;
                if (tb7Var != null) {
                    tb7Var.v();
                    break;
                }
                break;
            case 28:
                ((ed7) obj).K.invalidate();
                break;
            case 29:
                od7 od7Var = (od7) obj;
                int K02 = od7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(od7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !od7Var.W && !od7Var.F && !od7Var.y.isEmpty() && K02 + abs >= b2 - 5 && od7Var.E) {
                    od7Var.i0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
