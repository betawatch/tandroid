// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pq2 extends pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pf9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        qta qtaVar;
        qta qtaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                uq2 uq2Var = (uq2) obj;
                if (i == 0) {
                    uq2Var.e = !uq2Var.d.canScrollVertically(-1);
                    uq2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    am.w1(((o03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                zy3 zy3Var = (zy3) obj;
                if (i == 0 && zy3Var.n >= 0.0f && !zy3Var.b.canScrollVertically(-1)) {
                    zy3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                y04 y04Var = (y04) obj;
                y04Var.d0 = i == 1;
                if (i != 0) {
                    y04Var.b0 = System.currentTimeMillis() - y04.g0;
                }
                y04Var.invalidate();
                break;
            case 15:
                if (i == 0) {
                    d25 d25Var = (d25) obj;
                    if (d25Var.i2) {
                        d25Var.i2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((y35) obj).g++;
                break;
            case 17:
                p65 p65Var = (p65) obj;
                if (i == 0) {
                    int M = am.M(16.0f) + p65Var.q0().getBottom();
                    float f = p65Var.w;
                    ye9 ye9Var = p65Var.c;
                    if (f <= 0.5f) {
                        if ((ye9Var.getLayoutManager() != null ? p65Var.c.getLayoutManager().m(0) : null) != null) {
                            if (p65Var.r0() + r7.getTop() < 0.0f) {
                                p65Var.c.A0(0, Math.round(p65Var.r0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        ye9Var.A0(0, p65Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                qh5 qh5Var = (qh5) obj;
                if (i == 0) {
                    float f2 = qh5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) qh5Var).actionBar;
                        int bottom = aVar.getBottom();
                        kf9 layoutManager = qh5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            qh5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = qh5Var.N.getLayoutManager() != null ? qh5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            qh5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                ei5 ei5Var = (ei5) obj;
                if (i == 1) {
                    ei5Var.f.r.m();
                    am.w1(ei5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    am.w1(((ji5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    am.w1(((zi5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                ux5 ux5Var = (ux5) obj;
                if (i == 1) {
                    qtaVar = ((e) ux5Var).simpleActionBar;
                    if (qtaVar.N) {
                        qtaVar2 = ((e) ux5Var).simpleActionBar;
                        am.w1(qtaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 24:
                if (i == 1) {
                    am.w1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 26:
                h77 h77Var = (h77) obj;
                h77Var.g3 = i != 0;
                h77Var.h3 = i == 1;
                break;
        }
    }

    @Override // pf9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        dz3 dz3Var;
        int i3;
        dz3 dz3Var2;
        ti4 ti4Var;
        vv3 vv3Var;
        a aVar;
        ct3 ct3Var;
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
                wq2 wq2Var = (wq2) obj;
                if (wq2Var.w1.J1) {
                    am.w1(wq2Var.u1.r);
                    break;
                }
                break;
            case 1:
                wq2 wq2Var2 = ((uq2) obj).f;
                int i6 = wq2.L1;
                wq2Var2.b.invalidate();
                break;
            case 2:
                qq2 qq2Var = (qq2) obj;
                qq2Var.n.C1.b(qq2Var.d);
                break;
            case 4:
                ((v03) obj).U0();
                break;
            case 5:
                mh3 mh3Var = (mh3) obj;
                qz0 qz0Var = mh3Var.p1;
                if (qz0Var != null) {
                    rq7 rq7Var = qz0Var.V;
                    if (rq7Var != null && rq7Var.getTop() == qz0Var.a0) {
                        z = true;
                    }
                    mh3Var.r1 = !z;
                    qz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                pk3 pk3Var = (pk3) obj;
                pk3Var.invalidate();
                pk3Var.c();
                xl5 xl5Var = pk3Var.K;
                if (xl5Var != null) {
                    xl5Var.f(true);
                    break;
                }
                break;
            case 7:
                ty3 ty3Var = (ty3) obj;
                ry3 ry3Var = ty3Var.c;
                kz3 kz3Var = ty3Var.r;
                int i7 = kz3.y1;
                kz3Var.b.invalidate();
                if (kz3Var.d && ty3Var.b.J1 && (dz3Var = ty3Var.d) != null && dz3Var.e != null) {
                    kz3Var.B0();
                }
                if (ty3Var.e.L0() + 7 >= ry3Var.b() - 1) {
                    ry3Var.F();
                    break;
                }
                break;
            case 8:
                zy3 zy3Var = (zy3) obj;
                yy3 yy3Var = zy3Var.c;
                py3 py3Var = zy3Var.b;
                kz3 kz3Var2 = zy3Var.s;
                int i8 = kz3.y1;
                kz3Var2.b.invalidate();
                if (zy3Var.n < 0.0f) {
                    i3 = zy3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < py3Var.getChildCount()) {
                            View childAt = py3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > zy3Var.n + py3Var.getPaddingTop()) {
                                py3Var.getClass();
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
                int size = yy3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = yy3Var.E.keyAt(size);
                        int valueAt = yy3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    zy3Var.e.j(i4, true);
                }
                if (kz3Var2.d && py3Var.J1 && (dz3Var2 = zy3Var.f) != null && dz3Var2.e != null) {
                    kz3Var2.B0();
                    break;
                }
                break;
            case 9:
                w04 w04Var = (w04) obj;
                o04 o04Var = w04Var.l1;
                if (o04Var != null && w04Var.m1.J1 && o04Var.x) {
                    o04Var.x = false;
                    o04Var.invalidate();
                    break;
                }
                break;
            case 10:
                y04 y04Var = (y04) obj;
                if (i2 != 0) {
                    y04Var.b0 = System.currentTimeMillis() - y04.g0;
                    y04Var.invalidate();
                    break;
                }
                break;
            case 11:
                yi4 yi4Var = (yi4) obj;
                if (yi4Var.a.J1 && (ti4Var = yi4Var.L) != null && (vv3Var = ti4Var.b) != null) {
                    if (vv3Var.e) {
                        vv3Var.m(true);
                        break;
                    } else {
                        vv3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                rj4 rj4Var = (rj4) obj;
                rj4Var.G.invalidate();
                rj4Var.invalidate();
                break;
            case 13:
                ((mk4) obj).A0();
                break;
            case 14:
                ((g05) obj).G0();
                break;
            case 15:
                d25 d25Var = (d25) obj;
                d25Var.e1();
                if (d25Var.j1.J1 && !d25Var.i2) {
                    am.w1(d25Var.b);
                    break;
                }
                break;
            case 16:
                ((y35) obj).h(i, i2);
                break;
            case 17:
                ((p65) obj).s.invalidate();
                break;
            case 18:
                qh5 qh5Var = (qh5) obj;
                yi1 yi1Var = qh5Var.A0;
                if (yi1Var == null) {
                    yi1Var = (yi1) qh5Var.D0(qh5Var.a0);
                    qh5Var.A0 = yi1Var;
                }
                int measuredHeight = yi1Var.getMeasuredHeight();
                aVar = ((e) qh5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = qh5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                qh5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(qh5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                qh5Var.A0.b.setAlpha(am.U1(1.0f, 0.0f, min));
                qh5Var.A0.f.setAlpha(am.U1(1.0f, 0.0f, min));
                qh5Var.A0.c.setAlpha(am.U1(0.0f, 1.0f, min2));
                float f2 = qh5Var.B0;
                yi1 yi1Var2 = qh5Var.A0;
                if (f2 >= 1.0f) {
                    yi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    yi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                ei5 ei5Var = (ei5) obj;
                int K0 = ei5Var.r.K0();
                View childAt2 = ei5Var.n.getChildAt(0);
                ((on0) ei5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ei5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (ct3Var = ei5Var.q0) != null) {
                    ct3Var.f(i, i2);
                    ei5Var.h0();
                    break;
                }
                break;
            case 22:
                am5 am5Var = (am5) obj;
                if (am5Var.a.J1) {
                    am.w1(am5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                pa6 pa6Var = (pa6) recyclerView.getLayoutManager();
                l67 l67Var = (l67) obj;
                c67 c67Var = l67Var.C;
                if (l67Var.x && !l67Var.w && pa6Var != null) {
                    if (l67Var.f.b() - pa6Var.M0() < 10) {
                        am.r(c67Var);
                        am.f3(c67Var);
                        break;
                    }
                }
                break;
            case 26:
                h77 h77Var = (h77) obj;
                kf9 layoutManager = h77Var.getLayoutManager();
                i77 i77Var = h77Var.k3;
                b77 b77Var = i77Var.d;
                int M0 = layoutManager == b77Var ? b77Var.M0() : i77Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    y67 y67Var = i77Var.f;
                    if (M0 > y67Var.N0 - 5 && y67Var.v0 == 0 && (str = y67Var.t0) != null && str.length() != 0 && (user = y67Var.x0) != null && (str2 = y67Var.s0) != null) {
                        y67Var.T(true, user, str2, y67Var.t0);
                    }
                }
                boolean z2 = !h77Var.canScrollVertically(-1);
                h77Var.canScrollVertically(1);
                i77Var.n(z2);
                i77Var.b();
                break;
            case 27:
                ya7 ya7Var = (ya7) obj;
                ha1 ha1Var = ya7Var.b;
                bv bvVar = ya7Var.f;
                for (int i9 = 0; i9 < bvVar.getChildCount(); i9++) {
                    View childAt3 = bvVar.getChildAt(i9);
                    if (childAt3 instanceof td2) {
                        ((td2) childAt3).C3(ha1Var.getMeasuredWidth(), ha1Var.getBackgroundSizeY());
                    }
                }
                sa7 sa7Var = ya7Var.e;
                if (sa7Var != null) {
                    sa7Var.v();
                    break;
                }
                break;
            case 28:
                ((dc7) obj).K.invalidate();
                break;
            case 29:
                nc7 nc7Var = (nc7) obj;
                int K02 = nc7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(nc7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !nc7Var.W && !nc7Var.F && !nc7Var.y.isEmpty() && K02 + abs >= b2 - 5 && nc7Var.E) {
                    nc7Var.i0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
