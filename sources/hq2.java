// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hq2 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ke9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        nsa nsaVar;
        nsa nsaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                mq2 mq2Var = (mq2) obj;
                if (i == 0) {
                    mq2Var.e = !mq2Var.d.canScrollVertically(-1);
                    mq2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    pl.v1(((h03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                ty3 ty3Var = (ty3) obj;
                if (i == 0 && ty3Var.n >= 0.0f && !ty3Var.b.canScrollVertically(-1)) {
                    ty3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                r04 r04Var = (r04) obj;
                r04Var.d0 = i == 1;
                if (i != 0) {
                    r04Var.b0 = System.currentTimeMillis() - r04.g0;
                }
                r04Var.invalidate();
                break;
            case 14:
                if (i == 0) {
                    t05 t05Var = (t05) obj;
                    if (t05Var.i2) {
                        t05Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((n25) obj).g++;
                break;
            case 16:
                f55 f55Var = (f55) obj;
                if (i == 0) {
                    int M = pl.M(16.0f) + f55Var.p0().getBottom();
                    float f = f55Var.w;
                    td9 td9Var = f55Var.c;
                    if (f <= 0.5f) {
                        if ((td9Var.getLayoutManager() != null ? f55Var.c.getLayoutManager().m(0) : null) != null) {
                            if (f55Var.q0() + r7.getTop() < 0.0f) {
                                f55Var.c.A0(0, Math.round(f55Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        td9Var.A0(0, f55Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                gg5 gg5Var = (gg5) obj;
                if (i == 0) {
                    float f2 = gg5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) gg5Var).actionBar;
                        int bottom = aVar.getBottom();
                        fe9 layoutManager = gg5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            gg5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = gg5Var.N.getLayoutManager() != null ? gg5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            gg5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                ug5 ug5Var = (ug5) obj;
                if (i == 1) {
                    ug5Var.f.r.m();
                    pl.v1(ug5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    pl.v1(((ah5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    pl.v1(((qh5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                mw5 mw5Var = (mw5) obj;
                if (i == 1) {
                    nsaVar = ((e) mw5Var).simpleActionBar;
                    if (nsaVar.N) {
                        nsaVar2 = ((e) mw5Var).simpleActionBar;
                        pl.v1(nsaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    pl.v1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 25:
                j67 j67Var = (j67) obj;
                j67Var.f3 = i != 0;
                j67Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    pl.v1(((cn7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // ke9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        xy3 xy3Var;
        int i3;
        xy3 xy3Var2;
        mi4 mi4Var;
        pv3 pv3Var;
        a aVar;
        ws3 ws3Var;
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
                oq2 oq2Var = (oq2) obj;
                if (oq2Var.w1.J1) {
                    pl.v1(oq2Var.u1.r);
                    break;
                }
                break;
            case 1:
                oq2 oq2Var2 = ((mq2) obj).f;
                int i6 = oq2.L1;
                oq2Var2.b.invalidate();
                break;
            case 2:
                iq2 iq2Var = (iq2) obj;
                iq2Var.n.C1.b(iq2Var.d);
                break;
            case 4:
                ((o03) obj).U0();
                break;
            case 5:
                bh3 bh3Var = (bh3) obj;
                gz0 gz0Var = bh3Var.p1;
                if (gz0Var != null) {
                    qp7 qp7Var = gz0Var.s0;
                    if (qp7Var != null && qp7Var.getTop() == gz0Var.u0) {
                        z = true;
                    }
                    bh3Var.r1 = !z;
                    gz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                gk3 gk3Var = (gk3) obj;
                gk3Var.invalidate();
                gk3Var.c();
                ok5 ok5Var = gk3Var.K;
                if (ok5Var != null) {
                    ok5Var.f(true);
                    break;
                }
                break;
            case 7:
                ny3 ny3Var = (ny3) obj;
                ly3 ly3Var = ny3Var.c;
                ez3 ez3Var = ny3Var.r;
                int i7 = ez3.y1;
                ez3Var.b.invalidate();
                if (ez3Var.d && ny3Var.b.J1 && (xy3Var = ny3Var.d) != null && xy3Var.e != null) {
                    ez3Var.B0();
                }
                if (ny3Var.e.L0() + 7 >= ly3Var.b() - 1) {
                    ly3Var.F();
                    break;
                }
                break;
            case 8:
                ty3 ty3Var = (ty3) obj;
                sy3 sy3Var = ty3Var.c;
                jy3 jy3Var = ty3Var.b;
                ez3 ez3Var2 = ty3Var.s;
                int i8 = ez3.y1;
                ez3Var2.b.invalidate();
                if (ty3Var.n < 0.0f) {
                    i3 = ty3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < jy3Var.getChildCount()) {
                            View childAt = jy3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > ty3Var.n + jy3Var.getPaddingTop()) {
                                jy3Var.getClass();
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
                int size = sy3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = sy3Var.E.keyAt(size);
                        int valueAt = sy3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    ty3Var.e.j(i4, true);
                }
                if (ez3Var2.d && jy3Var.J1 && (xy3Var2 = ty3Var.f) != null && xy3Var2.e != null) {
                    ez3Var2.B0();
                    break;
                }
                break;
            case 9:
                p04 p04Var = (p04) obj;
                h04 h04Var = p04Var.l1;
                if (h04Var != null && p04Var.m1.J1 && h04Var.x) {
                    h04Var.x = false;
                    h04Var.invalidate();
                    break;
                }
                break;
            case 10:
                r04 r04Var = (r04) obj;
                if (i2 != 0) {
                    r04Var.b0 = System.currentTimeMillis() - r04.g0;
                    r04Var.invalidate();
                    break;
                }
                break;
            case 11:
                ri4 ri4Var = (ri4) obj;
                if (ri4Var.a.J1 && (mi4Var = ri4Var.L) != null && (pv3Var = mi4Var.b) != null) {
                    if (pv3Var.e) {
                        pv3Var.m(true);
                        break;
                    } else {
                        pv3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                kj4 kj4Var = (kj4) obj;
                kj4Var.G.invalidate();
                kj4Var.invalidate();
                break;
            case 13:
                ((gk4) obj).A0();
                break;
            case 14:
                t05 t05Var = (t05) obj;
                t05Var.e1();
                if (t05Var.j1.J1 && !t05Var.i2) {
                    pl.v1(t05Var.b);
                    break;
                }
                break;
            case 15:
                ((n25) obj).h(i, i2);
                break;
            case 16:
                ((f55) obj).s.invalidate();
                break;
            case 17:
                gg5 gg5Var = (gg5) obj;
                qi1 qi1Var = gg5Var.A0;
                if (qi1Var == null) {
                    qi1Var = (qi1) gg5Var.C0(gg5Var.a0);
                    gg5Var.A0 = qi1Var;
                }
                int measuredHeight = qi1Var.getMeasuredHeight();
                aVar = ((e) gg5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = gg5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                gg5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(gg5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                gg5Var.A0.b.setAlpha(pl.T1(1.0f, 0.0f, min));
                gg5Var.A0.f.setAlpha(pl.T1(1.0f, 0.0f, min));
                gg5Var.A0.c.setAlpha(pl.T1(0.0f, 1.0f, min2));
                float f2 = gg5Var.B0;
                qi1 qi1Var2 = gg5Var.A0;
                if (f2 >= 1.0f) {
                    qi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    qi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                ug5 ug5Var = (ug5) obj;
                int K0 = ug5Var.r.K0();
                View childAt2 = ug5Var.n.getChildAt(0);
                ((dn0) ug5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ug5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (ws3Var = ug5Var.q0) != null) {
                    ws3Var.f(i, i2);
                    ug5Var.g0();
                    break;
                }
                break;
            case 21:
                rk5 rk5Var = (rk5) obj;
                if (rk5Var.a.J1) {
                    pl.v1(rk5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                g96 g96Var = (g96) recyclerView.getLayoutManager();
                n57 n57Var = (n57) obj;
                e57 e57Var = n57Var.C;
                if (n57Var.x && !n57Var.w && g96Var != null) {
                    if (n57Var.f.b() - g96Var.M0() < 10) {
                        pl.r(e57Var);
                        pl.e3(e57Var);
                        break;
                    }
                }
                break;
            case 25:
                j67 j67Var = (j67) obj;
                fe9 layoutManager = j67Var.getLayoutManager();
                k67 k67Var = j67Var.j3;
                d67 d67Var = k67Var.d;
                int M0 = layoutManager == d67Var ? d67Var.M0() : k67Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    a67 a67Var = k67Var.f;
                    if (M0 > a67Var.N0 - 5 && a67Var.v0 == 0 && (str = a67Var.t0) != null && str.length() != 0 && (user = a67Var.x0) != null && (str2 = a67Var.s0) != null) {
                        a67Var.T(true, user, str2, a67Var.t0);
                    }
                }
                boolean z2 = !j67Var.canScrollVertically(-1);
                j67Var.canScrollVertically(1);
                k67Var.n(z2);
                k67Var.b();
                break;
            case 26:
                aa7 aa7Var = (aa7) obj;
                x91 x91Var = aa7Var.b;
                su suVar = aa7Var.f;
                for (int i9 = 0; i9 < suVar.getChildCount(); i9++) {
                    View childAt3 = suVar.getChildAt(i9);
                    if (childAt3 instanceof ld2) {
                        ((ld2) childAt3).B3(x91Var.getMeasuredWidth(), x91Var.getBackgroundSizeY());
                    }
                }
                u97 u97Var = aa7Var.e;
                if (u97Var != null) {
                    u97Var.v();
                    break;
                }
                break;
            case 27:
                ((eb7) obj).K.invalidate();
                break;
            case 28:
                nb7 nb7Var = (nb7) obj;
                int K02 = nb7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(nb7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !nb7Var.W && !nb7Var.F && !nb7Var.y.isEmpty() && K02 + abs >= b2 - 5 && nb7Var.E) {
                    nb7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
