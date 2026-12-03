// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gq2 extends ed9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ed9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        ara araVar;
        ara araVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                lq2 lq2Var = (lq2) obj;
                if (i == 0) {
                    lq2Var.e = !lq2Var.d.canScrollVertically(-1);
                    lq2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ol.u1(((h03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                ry3 ry3Var = (ry3) obj;
                if (i == 0 && ry3Var.n >= 0.0f && !ry3Var.b.canScrollVertically(-1)) {
                    ry3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                q04 q04Var = (q04) obj;
                q04Var.d0 = i == 1;
                if (i != 0) {
                    q04Var.b0 = System.currentTimeMillis() - q04.g0;
                }
                q04Var.invalidate();
                break;
            case 14:
                if (i == 0) {
                    j05 j05Var = (j05) obj;
                    if (j05Var.i2) {
                        j05Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((d25) obj).g++;
                break;
            case 16:
                v45 v45Var = (v45) obj;
                if (i == 0) {
                    int M = ol.M(16.0f) + v45Var.p0().getBottom();
                    float f = v45Var.w;
                    lc9 lc9Var = v45Var.c;
                    if (f <= 0.5f) {
                        if ((lc9Var.getLayoutManager() != null ? v45Var.c.getLayoutManager().m(0) : null) != null) {
                            if (v45Var.q0() + r7.getTop() < 0.0f) {
                                v45Var.c.A0(0, Math.round(v45Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        lc9Var.A0(0, v45Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                xf5 xf5Var = (xf5) obj;
                if (i == 0) {
                    float f2 = xf5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) xf5Var).actionBar;
                        int bottom = aVar.getBottom();
                        zc9 layoutManager = xf5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            xf5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = xf5Var.N.getLayoutManager() != null ? xf5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            xf5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                lg5 lg5Var = (lg5) obj;
                if (i == 1) {
                    lg5Var.f.r.m();
                    ol.u1(lg5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    ol.u1(((rg5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    ol.u1(((gh5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                cw5 cw5Var = (cw5) obj;
                if (i == 1) {
                    araVar = ((e) cw5Var).simpleActionBar;
                    if (araVar.N) {
                        araVar2 = ((e) cw5Var).simpleActionBar;
                        ol.u1(araVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    ol.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 25:
                x57 x57Var = (x57) obj;
                x57Var.f3 = i != 0;
                x57Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    ol.u1(((qm7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // ed9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vy3 vy3Var;
        int i3;
        vy3 vy3Var2;
        bi4 bi4Var;
        nv3 nv3Var;
        a aVar;
        us3 us3Var;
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
                nq2 nq2Var = (nq2) obj;
                if (nq2Var.w1.J1) {
                    ol.u1(nq2Var.u1.r);
                    break;
                }
                break;
            case 1:
                nq2 nq2Var2 = ((lq2) obj).f;
                int i6 = nq2.L1;
                nq2Var2.b.invalidate();
                break;
            case 2:
                hq2 hq2Var = (hq2) obj;
                hq2Var.n.C1.b(hq2Var.d);
                break;
            case 4:
                ((o03) obj).U0();
                break;
            case 5:
                bh3 bh3Var = (bh3) obj;
                fz0 fz0Var = bh3Var.p1;
                if (fz0Var != null) {
                    ep7 ep7Var = fz0Var.s0;
                    if (ep7Var != null && ep7Var.getTop() == fz0Var.u0) {
                        z = true;
                    }
                    bh3Var.r1 = !z;
                    fz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                gk3 gk3Var = (gk3) obj;
                gk3Var.invalidate();
                gk3Var.c();
                ek5 ek5Var = gk3Var.K;
                if (ek5Var != null) {
                    ek5Var.f(true);
                    break;
                }
                break;
            case 7:
                ly3 ly3Var = (ly3) obj;
                jy3 jy3Var = ly3Var.c;
                cz3 cz3Var = ly3Var.r;
                int i7 = cz3.y1;
                cz3Var.b.invalidate();
                if (cz3Var.d && ly3Var.b.J1 && (vy3Var = ly3Var.d) != null && vy3Var.e != null) {
                    cz3Var.B0();
                }
                if (ly3Var.e.L0() + 7 >= jy3Var.b() - 1) {
                    jy3Var.F();
                    break;
                }
                break;
            case 8:
                ry3 ry3Var = (ry3) obj;
                qy3 qy3Var = ry3Var.c;
                hy3 hy3Var = ry3Var.b;
                cz3 cz3Var2 = ry3Var.s;
                int i8 = cz3.y1;
                cz3Var2.b.invalidate();
                if (ry3Var.n < 0.0f) {
                    i3 = ry3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < hy3Var.getChildCount()) {
                            View childAt = hy3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > ry3Var.n + hy3Var.getPaddingTop()) {
                                hy3Var.getClass();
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
                int size = qy3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = qy3Var.E.keyAt(size);
                        int valueAt = qy3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    ry3Var.e.j(i4, true);
                }
                if (cz3Var2.d && hy3Var.J1 && (vy3Var2 = ry3Var.f) != null && vy3Var2.e != null) {
                    cz3Var2.B0();
                    break;
                }
                break;
            case 9:
                o04 o04Var = (o04) obj;
                g04 g04Var = o04Var.l1;
                if (g04Var != null && o04Var.m1.J1 && g04Var.x) {
                    g04Var.x = false;
                    g04Var.invalidate();
                    break;
                }
                break;
            case 10:
                q04 q04Var = (q04) obj;
                if (i2 != 0) {
                    q04Var.b0 = System.currentTimeMillis() - q04.g0;
                    q04Var.invalidate();
                    break;
                }
                break;
            case 11:
                gi4 gi4Var = (gi4) obj;
                if (gi4Var.a.J1 && (bi4Var = gi4Var.L) != null && (nv3Var = bi4Var.b) != null) {
                    if (nv3Var.e) {
                        nv3Var.m(true);
                        break;
                    } else {
                        nv3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                zi4 zi4Var = (zi4) obj;
                zi4Var.G.invalidate();
                zi4Var.invalidate();
                break;
            case 13:
                ((vj4) obj).A0();
                break;
            case 14:
                j05 j05Var = (j05) obj;
                j05Var.e1();
                if (j05Var.j1.J1 && !j05Var.i2) {
                    ol.u1(j05Var.b);
                    break;
                }
                break;
            case 15:
                ((d25) obj).h(i, i2);
                break;
            case 16:
                ((v45) obj).s.invalidate();
                break;
            case 17:
                xf5 xf5Var = (xf5) obj;
                qi1 qi1Var = xf5Var.A0;
                if (qi1Var == null) {
                    qi1Var = (qi1) xf5Var.C0(xf5Var.a0);
                    xf5Var.A0 = qi1Var;
                }
                int measuredHeight = qi1Var.getMeasuredHeight();
                aVar = ((e) xf5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = xf5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                xf5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(xf5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                xf5Var.A0.b.setAlpha(ol.S1(1.0f, 0.0f, min));
                xf5Var.A0.f.setAlpha(ol.S1(1.0f, 0.0f, min));
                xf5Var.A0.c.setAlpha(ol.S1(0.0f, 1.0f, min2));
                float f2 = xf5Var.B0;
                qi1 qi1Var2 = xf5Var.A0;
                if (f2 >= 1.0f) {
                    qi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    qi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                lg5 lg5Var = (lg5) obj;
                int K0 = lg5Var.r.K0();
                View childAt2 = lg5Var.n.getChildAt(0);
                ((cn0) lg5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < lg5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = lg5Var.q0) != null) {
                    us3Var.f(i, i2);
                    lg5Var.g0();
                    break;
                }
                break;
            case 21:
                hk5 hk5Var = (hk5) obj;
                if (hk5Var.a.J1) {
                    ol.u1(hk5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                u86 u86Var = (u86) recyclerView.getLayoutManager();
                b57 b57Var = (b57) obj;
                s47 s47Var = b57Var.C;
                if (b57Var.x && !b57Var.w && u86Var != null) {
                    if (b57Var.f.b() - u86Var.M0() < 10) {
                        ol.r(s47Var);
                        ol.d3(s47Var);
                        break;
                    }
                }
                break;
            case 25:
                x57 x57Var = (x57) obj;
                zc9 layoutManager = x57Var.getLayoutManager();
                y57 y57Var = x57Var.j3;
                r57 r57Var = y57Var.d;
                int M0 = layoutManager == r57Var ? r57Var.M0() : y57Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    o57 o57Var = y57Var.f;
                    if (M0 > o57Var.N0 - 5 && o57Var.v0 == 0 && (str = o57Var.t0) != null && str.length() != 0 && (user = o57Var.x0) != null && (str2 = o57Var.s0) != null) {
                        o57Var.T(true, user, str2, o57Var.t0);
                    }
                }
                boolean z2 = !x57Var.canScrollVertically(-1);
                x57Var.canScrollVertically(1);
                y57Var.n(z2);
                y57Var.b();
                break;
            case 26:
                o97 o97Var = (o97) obj;
                w91 w91Var = o97Var.b;
                ru ruVar = o97Var.f;
                for (int i9 = 0; i9 < ruVar.getChildCount(); i9++) {
                    View childAt3 = ruVar.getChildAt(i9);
                    if (childAt3 instanceof ld2) {
                        ((ld2) childAt3).B3(w91Var.getMeasuredWidth(), w91Var.getBackgroundSizeY());
                    }
                }
                i97 i97Var = o97Var.e;
                if (i97Var != null) {
                    i97Var.v();
                    break;
                }
                break;
            case 27:
                ((sa7) obj).K.invalidate();
                break;
            case 28:
                bb7 bb7Var = (bb7) obj;
                int K02 = bb7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(bb7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !bb7Var.W && !bb7Var.F && !bb7Var.y.isEmpty() && K02 + abs >= b2 - 5 && bb7Var.E) {
                    bb7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
