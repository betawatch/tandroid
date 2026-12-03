// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hq2 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fd9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        bra braVar;
        bra braVar2;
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
                    pl.v1(((i03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                sy3 sy3Var = (sy3) obj;
                if (i == 0 && sy3Var.n >= 0.0f && !sy3Var.b.canScrollVertically(-1)) {
                    sy3Var.n = -1.0f;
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
                    l05 l05Var = (l05) obj;
                    if (l05Var.i2) {
                        l05Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((f25) obj).g++;
                break;
            case 16:
                x45 x45Var = (x45) obj;
                if (i == 0) {
                    int M = pl.M(16.0f) + x45Var.p0().getBottom();
                    float f = x45Var.w;
                    mc9 mc9Var = x45Var.c;
                    if (f <= 0.5f) {
                        if ((mc9Var.getLayoutManager() != null ? x45Var.c.getLayoutManager().m(0) : null) != null) {
                            if (x45Var.q0() + r7.getTop() < 0.0f) {
                                x45Var.c.A0(0, Math.round(x45Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        mc9Var.A0(0, x45Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                zf5 zf5Var = (zf5) obj;
                if (i == 0) {
                    float f2 = zf5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) zf5Var).actionBar;
                        int bottom = aVar.getBottom();
                        ad9 layoutManager = zf5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            zf5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = zf5Var.N.getLayoutManager() != null ? zf5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            zf5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                ng5 ng5Var = (ng5) obj;
                if (i == 1) {
                    ng5Var.f.r.m();
                    pl.v1(ng5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    pl.v1(((tg5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    pl.v1(((ih5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                ew5 ew5Var = (ew5) obj;
                if (i == 1) {
                    braVar = ((e) ew5Var).simpleActionBar;
                    if (braVar.N) {
                        braVar2 = ((e) ew5Var).simpleActionBar;
                        pl.v1(braVar2.getSearchField());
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
                z57 z57Var = (z57) obj;
                z57Var.f3 = i != 0;
                z57Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    pl.v1(((rm7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wy3 wy3Var;
        int i3;
        wy3 wy3Var2;
        ci4 ci4Var;
        ov3 ov3Var;
        a aVar;
        vs3 vs3Var;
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
                ((p03) obj).U0();
                break;
            case 5:
                ch3 ch3Var = (ch3) obj;
                gz0 gz0Var = ch3Var.p1;
                if (gz0Var != null) {
                    fp7 fp7Var = gz0Var.s0;
                    if (fp7Var != null && fp7Var.getTop() == gz0Var.u0) {
                        z = true;
                    }
                    ch3Var.r1 = !z;
                    gz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                hk3 hk3Var = (hk3) obj;
                hk3Var.invalidate();
                hk3Var.c();
                gk5 gk5Var = hk3Var.K;
                if (gk5Var != null) {
                    gk5Var.f(true);
                    break;
                }
                break;
            case 7:
                my3 my3Var = (my3) obj;
                ky3 ky3Var = my3Var.c;
                dz3 dz3Var = my3Var.r;
                int i7 = dz3.y1;
                dz3Var.b.invalidate();
                if (dz3Var.d && my3Var.b.J1 && (wy3Var = my3Var.d) != null && wy3Var.e != null) {
                    dz3Var.B0();
                }
                if (my3Var.e.L0() + 7 >= ky3Var.b() - 1) {
                    ky3Var.F();
                    break;
                }
                break;
            case 8:
                sy3 sy3Var = (sy3) obj;
                ry3 ry3Var = sy3Var.c;
                iy3 iy3Var = sy3Var.b;
                dz3 dz3Var2 = sy3Var.s;
                int i8 = dz3.y1;
                dz3Var2.b.invalidate();
                if (sy3Var.n < 0.0f) {
                    i3 = sy3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < iy3Var.getChildCount()) {
                            View childAt = iy3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > sy3Var.n + iy3Var.getPaddingTop()) {
                                iy3Var.getClass();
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
                int size = ry3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = ry3Var.E.keyAt(size);
                        int valueAt = ry3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    sy3Var.e.j(i4, true);
                }
                if (dz3Var2.d && iy3Var.J1 && (wy3Var2 = sy3Var.f) != null && wy3Var2.e != null) {
                    dz3Var2.B0();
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
                hi4 hi4Var = (hi4) obj;
                if (hi4Var.a.J1 && (ci4Var = hi4Var.L) != null && (ov3Var = ci4Var.b) != null) {
                    if (ov3Var.e) {
                        ov3Var.m(true);
                        break;
                    } else {
                        ov3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                aj4 aj4Var = (aj4) obj;
                aj4Var.G.invalidate();
                aj4Var.invalidate();
                break;
            case 13:
                ((wj4) obj).A0();
                break;
            case 14:
                l05 l05Var = (l05) obj;
                l05Var.e1();
                if (l05Var.j1.J1 && !l05Var.i2) {
                    pl.v1(l05Var.b);
                    break;
                }
                break;
            case 15:
                ((f25) obj).h(i, i2);
                break;
            case 16:
                ((x45) obj).s.invalidate();
                break;
            case 17:
                zf5 zf5Var = (zf5) obj;
                ri1 ri1Var = zf5Var.A0;
                if (ri1Var == null) {
                    ri1Var = (ri1) zf5Var.C0(zf5Var.a0);
                    zf5Var.A0 = ri1Var;
                }
                int measuredHeight = ri1Var.getMeasuredHeight();
                aVar = ((e) zf5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = zf5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                zf5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(zf5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                zf5Var.A0.b.setAlpha(pl.T1(1.0f, 0.0f, min));
                zf5Var.A0.f.setAlpha(pl.T1(1.0f, 0.0f, min));
                zf5Var.A0.c.setAlpha(pl.T1(0.0f, 1.0f, min2));
                float f2 = zf5Var.B0;
                ri1 ri1Var2 = zf5Var.A0;
                if (f2 >= 1.0f) {
                    ri1Var2.setTranslationY(top - f);
                    break;
                } else {
                    ri1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                ng5 ng5Var = (ng5) obj;
                int K0 = ng5Var.r.K0();
                View childAt2 = ng5Var.n.getChildAt(0);
                ((dn0) ng5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ng5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (vs3Var = ng5Var.q0) != null) {
                    vs3Var.f(i, i2);
                    ng5Var.g0();
                    break;
                }
                break;
            case 21:
                jk5 jk5Var = (jk5) obj;
                if (jk5Var.a.J1) {
                    pl.v1(jk5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                w86 w86Var = (w86) recyclerView.getLayoutManager();
                d57 d57Var = (d57) obj;
                u47 u47Var = d57Var.C;
                if (d57Var.x && !d57Var.w && w86Var != null) {
                    if (d57Var.f.b() - w86Var.M0() < 10) {
                        pl.r(u47Var);
                        pl.e3(u47Var);
                        break;
                    }
                }
                break;
            case 25:
                z57 z57Var = (z57) obj;
                ad9 layoutManager = z57Var.getLayoutManager();
                a67 a67Var = z57Var.j3;
                t57 t57Var = a67Var.d;
                int M0 = layoutManager == t57Var ? t57Var.M0() : a67Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    q57 q57Var = a67Var.f;
                    if (M0 > q57Var.N0 - 5 && q57Var.v0 == 0 && (str = q57Var.t0) != null && str.length() != 0 && (user = q57Var.x0) != null && (str2 = q57Var.s0) != null) {
                        q57Var.T(true, user, str2, q57Var.t0);
                    }
                }
                boolean z2 = !z57Var.canScrollVertically(-1);
                z57Var.canScrollVertically(1);
                a67Var.n(z2);
                a67Var.b();
                break;
            case 26:
                q97 q97Var = (q97) obj;
                x91 x91Var = q97Var.b;
                su suVar = q97Var.f;
                for (int i9 = 0; i9 < suVar.getChildCount(); i9++) {
                    View childAt3 = suVar.getChildAt(i9);
                    if (childAt3 instanceof md2) {
                        ((md2) childAt3).B3(x91Var.getMeasuredWidth(), x91Var.getBackgroundSizeY());
                    }
                }
                k97 k97Var = q97Var.e;
                if (k97Var != null) {
                    k97Var.v();
                    break;
                }
                break;
            case 27:
                ((ua7) obj).K.invalidate();
                break;
            case 28:
                db7 db7Var = (db7) obj;
                int K02 = db7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(db7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !db7Var.W && !db7Var.F && !db7Var.y.isEmpty() && K02 + abs >= b2 - 5 && db7Var.E) {
                    db7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
