// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gq2 extends fd9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gq2(Object obj, byte b) {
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
                    k05 k05Var = (k05) obj;
                    if (k05Var.i2) {
                        k05Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((e25) obj).g++;
                break;
            case 16:
                w45 w45Var = (w45) obj;
                if (i == 0) {
                    int M = ol.M(16.0f) + w45Var.p0().getBottom();
                    float f = w45Var.w;
                    mc9 mc9Var = w45Var.c;
                    if (f <= 0.5f) {
                        if ((mc9Var.getLayoutManager() != null ? w45Var.c.getLayoutManager().m(0) : null) != null) {
                            if (w45Var.q0() + r7.getTop() < 0.0f) {
                                w45Var.c.A0(0, Math.round(w45Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        mc9Var.A0(0, w45Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                yf5 yf5Var = (yf5) obj;
                if (i == 0) {
                    float f2 = yf5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) yf5Var).actionBar;
                        int bottom = aVar.getBottom();
                        ad9 layoutManager = yf5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            yf5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = yf5Var.N.getLayoutManager() != null ? yf5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            yf5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                mg5 mg5Var = (mg5) obj;
                if (i == 1) {
                    mg5Var.f.r.m();
                    ol.u1(mg5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    ol.u1(((sg5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    ol.u1(((hh5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                dw5 dw5Var = (dw5) obj;
                if (i == 1) {
                    braVar = ((e) dw5Var).simpleActionBar;
                    if (braVar.N) {
                        braVar2 = ((e) dw5Var).simpleActionBar;
                        ol.u1(braVar2.getSearchField());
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
                y57 y57Var = (y57) obj;
                y57Var.f3 = i != 0;
                y57Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    ol.u1(((rm7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // fd9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        vy3 vy3Var;
        int i3;
        vy3 vy3Var2;
        ci4 ci4Var;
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
                    fp7 fp7Var = fz0Var.s0;
                    if (fp7Var != null && fp7Var.getTop() == fz0Var.u0) {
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
                fk5 fk5Var = gk3Var.K;
                if (fk5Var != null) {
                    fk5Var.f(true);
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
                hi4 hi4Var = (hi4) obj;
                if (hi4Var.a.J1 && (ci4Var = hi4Var.L) != null && (nv3Var = ci4Var.b) != null) {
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
                aj4 aj4Var = (aj4) obj;
                aj4Var.G.invalidate();
                aj4Var.invalidate();
                break;
            case 13:
                ((wj4) obj).A0();
                break;
            case 14:
                k05 k05Var = (k05) obj;
                k05Var.e1();
                if (k05Var.j1.J1 && !k05Var.i2) {
                    ol.u1(k05Var.b);
                    break;
                }
                break;
            case 15:
                ((e25) obj).h(i, i2);
                break;
            case 16:
                ((w45) obj).s.invalidate();
                break;
            case 17:
                yf5 yf5Var = (yf5) obj;
                qi1 qi1Var = yf5Var.A0;
                if (qi1Var == null) {
                    qi1Var = (qi1) yf5Var.C0(yf5Var.a0);
                    yf5Var.A0 = qi1Var;
                }
                int measuredHeight = qi1Var.getMeasuredHeight();
                aVar = ((e) yf5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = yf5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                yf5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(yf5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                yf5Var.A0.b.setAlpha(ol.S1(1.0f, 0.0f, min));
                yf5Var.A0.f.setAlpha(ol.S1(1.0f, 0.0f, min));
                yf5Var.A0.c.setAlpha(ol.S1(0.0f, 1.0f, min2));
                float f2 = yf5Var.B0;
                qi1 qi1Var2 = yf5Var.A0;
                if (f2 >= 1.0f) {
                    qi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    qi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                mg5 mg5Var = (mg5) obj;
                int K0 = mg5Var.r.K0();
                View childAt2 = mg5Var.n.getChildAt(0);
                ((cn0) mg5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < mg5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (us3Var = mg5Var.q0) != null) {
                    us3Var.f(i, i2);
                    mg5Var.g0();
                    break;
                }
                break;
            case 21:
                ik5 ik5Var = (ik5) obj;
                if (ik5Var.a.J1) {
                    ol.u1(ik5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                v86 v86Var = (v86) recyclerView.getLayoutManager();
                c57 c57Var = (c57) obj;
                t47 t47Var = c57Var.C;
                if (c57Var.x && !c57Var.w && v86Var != null) {
                    if (c57Var.f.b() - v86Var.M0() < 10) {
                        ol.r(t47Var);
                        ol.d3(t47Var);
                        break;
                    }
                }
                break;
            case 25:
                y57 y57Var = (y57) obj;
                ad9 layoutManager = y57Var.getLayoutManager();
                z57 z57Var = y57Var.j3;
                s57 s57Var = z57Var.d;
                int M0 = layoutManager == s57Var ? s57Var.M0() : z57Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    p57 p57Var = z57Var.f;
                    if (M0 > p57Var.N0 - 5 && p57Var.v0 == 0 && (str = p57Var.t0) != null && str.length() != 0 && (user = p57Var.x0) != null && (str2 = p57Var.s0) != null) {
                        p57Var.T(true, user, str2, p57Var.t0);
                    }
                }
                boolean z2 = !y57Var.canScrollVertically(-1);
                y57Var.canScrollVertically(1);
                z57Var.n(z2);
                z57Var.b();
                break;
            case 26:
                p97 p97Var = (p97) obj;
                w91 w91Var = p97Var.b;
                ru ruVar = p97Var.f;
                for (int i9 = 0; i9 < ruVar.getChildCount(); i9++) {
                    View childAt3 = ruVar.getChildAt(i9);
                    if (childAt3 instanceof ld2) {
                        ((ld2) childAt3).B3(w91Var.getMeasuredWidth(), w91Var.getBackgroundSizeY());
                    }
                }
                j97 j97Var = p97Var.e;
                if (j97Var != null) {
                    j97Var.v();
                    break;
                }
                break;
            case 27:
                ((ta7) obj).K.invalidate();
                break;
            case 28:
                cb7 cb7Var = (cb7) obj;
                int K02 = cb7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(cb7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !cb7Var.W && !cb7Var.F && !cb7Var.y.isEmpty() && K02 + abs >= b2 - 5 && cb7Var.E) {
                    cb7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
