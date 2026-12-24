// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bt2 extends lp9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lp9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        v4b v4bVar;
        v4b v4bVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ot2 ot2Var = (ot2) obj;
                if (i == 0) {
                    ot2Var.e = !ot2Var.d.canScrollVertically(-1);
                    ot2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    cn.x1(((i33) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                s34 s34Var = (s34) obj;
                if (i == 0 && s34Var.n >= 0.0f && !s34Var.b.canScrollVertically(-1)) {
                    s34Var.n = -1.0f;
                    break;
                }
                break;
            case 11:
                q54 q54Var = (q54) obj;
                q54Var.g0 = i == 1;
                if (i != 0) {
                    q54Var.e0 = System.currentTimeMillis() - q54.j0;
                }
                q54Var.invalidate();
                break;
            case 16:
                if (i == 0) {
                    g85 g85Var = (g85) obj;
                    if (g85Var.l2) {
                        g85Var.l2 = false;
                        break;
                    }
                }
                break;
            case 17:
                ((ka5) obj).g++;
                break;
            case 18:
                hd5 hd5Var = (hd5) obj;
                if (i == 0) {
                    int M = cn.M(16.0f) + hd5Var.x0().getBottom();
                    float f = hd5Var.w;
                    uo9 uo9Var = hd5Var.c;
                    if (f <= 0.5f) {
                        if ((uo9Var.getLayoutManager() != null ? hd5Var.c.getLayoutManager().m(0) : null) != null) {
                            if (hd5Var.y0() + r7.getTop() < 0.0f) {
                                hd5Var.c.C0(0, Math.round(hd5Var.y0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        uo9Var.C0(0, hd5Var.r - M, null);
                        break;
                    }
                }
                break;
            case 19:
                qo5 qo5Var = (qo5) obj;
                if (i == 0) {
                    float f2 = qo5Var.E0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) qo5Var).actionBar;
                        int bottom = aVar.getBottom();
                        gp9 layoutManager = qo5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            qo5Var.Q.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = qo5Var.Q.getLayoutManager() != null ? qo5Var.Q.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            qo5Var.Q.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 20:
                ep5 ep5Var = (ep5) obj;
                if (i == 1) {
                    ep5Var.f.r.m();
                    cn.x1(ep5Var.f.r);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    cn.x1(((jp5) obj).c);
                    break;
                }
                break;
            case 22:
                if (i == 1) {
                    cn.x1(((yp5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 24:
                g56 g56Var = (g56) obj;
                if (i == 1) {
                    v4bVar = ((e) g56Var).simpleActionBar;
                    if (v4bVar.Q) {
                        v4bVar2 = ((e) g56Var).simpleActionBar;
                        cn.x1(v4bVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 25:
                if (i == 1) {
                    cn.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 27:
                lf7 lf7Var = (lf7) obj;
                lf7Var.i3 = i != 0;
                lf7Var.j3 = i == 1;
                break;
        }
    }

    @Override // lp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        w34 w34Var;
        int i3;
        w34 w34Var2;
        bo4 bo4Var;
        h04 h04Var;
        a aVar;
        qx3 qx3Var;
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
                ct2 ct2Var = (ct2) obj;
                ct2Var.w.b(ct2Var.d);
                break;
            case 1:
                qt2 qt2Var = (qt2) obj;
                if (qt2Var.z1.M1) {
                    cn.x1(qt2Var.x1.r);
                    break;
                }
                break;
            case 2:
                qt2 qt2Var2 = ((ot2) obj).f;
                int i6 = qt2.O1;
                qt2Var2.b.invalidate();
                break;
            case 3:
                kt2 kt2Var = (kt2) obj;
                kt2Var.n.F1.b(kt2Var.d);
                break;
            case 5:
                ((p33) obj).V0();
                break;
            case 6:
                rl3 rl3Var = (rl3) obj;
                e11 e11Var = rl3Var.s1;
                if (e11Var != null) {
                    hz7 hz7Var = e11Var.c0;
                    if (hz7Var != null && hz7Var.getTop() == e11Var.e0) {
                        z = true;
                    }
                    rl3Var.u1 = !z;
                    e11Var.invalidate();
                    break;
                }
                break;
            case 7:
                vo3 vo3Var = (vo3) obj;
                vo3Var.invalidate();
                vo3Var.c();
                ws5 ws5Var = vo3Var.N;
                if (ws5Var != null) {
                    ws5Var.f(true);
                    break;
                }
                break;
            case 8:
                m34 m34Var = (m34) obj;
                k34 k34Var = m34Var.c;
                d44 d44Var = m34Var.r;
                int i7 = d44.B1;
                d44Var.b.invalidate();
                if (d44Var.d && m34Var.b.M1 && (w34Var = m34Var.d) != null && w34Var.e != null) {
                    d44Var.C0();
                }
                if (m34Var.e.L0() + 7 >= k34Var.b() - 1) {
                    k34Var.F();
                    break;
                }
                break;
            case 9:
                s34 s34Var = (s34) obj;
                r34 r34Var = s34Var.c;
                h34 h34Var = s34Var.b;
                d44 d44Var2 = s34Var.s;
                int i8 = d44.B1;
                d44Var2.b.invalidate();
                if (s34Var.n < 0.0f) {
                    i3 = s34Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < h34Var.getChildCount()) {
                            View childAt = h34Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > s34Var.n + h34Var.getPaddingTop()) {
                                h34Var.getClass();
                                i3 = RecyclerView.U(childAt);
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
                int size = r34Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = r34Var.H.keyAt(size);
                        int valueAt = r34Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    s34Var.e.j(i4, true);
                }
                if (d44Var2.d && h34Var.M1 && (w34Var2 = s34Var.f) != null && w34Var2.e != null) {
                    d44Var2.C0();
                    break;
                }
                break;
            case 10:
                o54 o54Var = (o54) obj;
                g54 g54Var = o54Var.o1;
                if (g54Var != null && o54Var.p1.M1 && g54Var.s) {
                    g54Var.s = false;
                    g54Var.invalidate();
                    break;
                }
                break;
            case 11:
                q54 q54Var = (q54) obj;
                if (i2 != 0) {
                    q54Var.e0 = System.currentTimeMillis() - q54.j0;
                    q54Var.invalidate();
                    break;
                }
                break;
            case 12:
                go4 go4Var = (go4) obj;
                if (go4Var.a.M1 && (bo4Var = go4Var.O) != null && (h04Var = bo4Var.b) != null) {
                    if (h04Var.e) {
                        h04Var.m(true);
                        break;
                    } else {
                        h04Var.l();
                        break;
                    }
                }
                break;
            case 13:
                bp4 bp4Var = (bp4) obj;
                bp4Var.J.invalidate();
                bp4Var.invalidate();
                break;
            case 14:
                ((zp4) obj).B0();
                break;
            case 15:
                ((j65) obj).H0();
                break;
            case 16:
                g85 g85Var = (g85) obj;
                g85Var.g1();
                if (g85Var.m1.M1 && !g85Var.l2) {
                    cn.x1(g85Var.b);
                    break;
                }
                break;
            case 17:
                ((ka5) obj).h(i, i2);
                break;
            case 18:
                ((hd5) obj).s.invalidate();
                break;
            case 19:
                qo5 qo5Var = (qo5) obj;
                tk1 tk1Var = qo5Var.D0;
                if (tk1Var == null) {
                    tk1Var = (tk1) qo5Var.K0(qo5Var.d0);
                    qo5Var.D0 = tk1Var;
                }
                int measuredHeight = tk1Var.getMeasuredHeight();
                aVar = ((e) qo5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = qo5Var.D0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                qo5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(qo5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                qo5Var.D0.b.setAlpha(cn.V1(1.0f, 0.0f, min));
                qo5Var.D0.f.setAlpha(cn.V1(1.0f, 0.0f, min));
                qo5Var.D0.c.setAlpha(cn.V1(0.0f, 1.0f, min2));
                float f2 = qo5Var.E0;
                tk1 tk1Var2 = qo5Var.D0;
                if (f2 >= 1.0f) {
                    tk1Var2.setTranslationY(top - f);
                    break;
                } else {
                    tk1Var2.setTranslationY(0.0f);
                    break;
                }
            case 20:
                ep5 ep5Var = (ep5) obj;
                int K0 = ep5Var.r.K0();
                View childAt2 = ep5Var.n.getChildAt(0);
                ((fp0) ep5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ep5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (qx3Var = ep5Var.t0) != null) {
                    qx3Var.f(i, i2);
                    ep5Var.n0();
                    break;
                }
                break;
            case 23:
                zs5 zs5Var = (zs5) obj;
                if (zs5Var.a.M1) {
                    cn.x1(zs5Var.fragmentView);
                    break;
                }
                break;
            case 26:
                di6 di6Var = (di6) recyclerView.getLayoutManager();
                qe7 qe7Var = (qe7) obj;
                he7 he7Var = qe7Var.C;
                if (qe7Var.x && !qe7Var.w && di6Var != null) {
                    if (qe7Var.f.b() - di6Var.M0() < 10) {
                        cn.r(he7Var);
                        cn.g3(he7Var);
                        break;
                    }
                }
                break;
            case 27:
                lf7 lf7Var = (lf7) obj;
                gp9 layoutManager = lf7Var.getLayoutManager();
                mf7 mf7Var = lf7Var.m3;
                ff7 ff7Var = mf7Var.d;
                int M0 = layoutManager == ff7Var ? ff7Var.M0() : mf7Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    cf7 cf7Var = mf7Var.f;
                    if (M0 > cf7Var.Q0 - 5 && cf7Var.y0 == 0 && (str = cf7Var.w0) != null && str.length() != 0 && (user = cf7Var.A0) != null && (str2 = cf7Var.v0) != null) {
                        cf7Var.T(true, user, str2, cf7Var.w0);
                    }
                }
                boolean z2 = !lf7Var.canScrollVertically(-1);
                lf7Var.canScrollVertically(1);
                mf7Var.n(z2);
                mf7Var.b();
                break;
            case 28:
                aj7 aj7Var = (aj7) obj;
                ac1 ac1Var = aj7Var.b;
                ew ewVar = aj7Var.f;
                for (int i9 = 0; i9 < ewVar.getChildCount(); i9++) {
                    View childAt3 = ewVar.getChildAt(i9);
                    if (childAt3 instanceof eg2) {
                        ((eg2) childAt3).O3(ac1Var.getMeasuredWidth(), ac1Var.getBackgroundSizeY());
                    }
                }
                ui7 ui7Var = aj7Var.e;
                if (ui7Var != null) {
                    ui7Var.v();
                    break;
                }
                break;
            case 29:
                ((fk7) obj).N.invalidate();
                break;
        }
    }
}
