// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ss2 extends go9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ss2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // go9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        o3b o3bVar;
        o3b o3bVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ft2 ft2Var = (ft2) obj;
                if (i == 0) {
                    ft2Var.e = !ft2Var.d.canScrollVertically(-1);
                    ft2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    an.x1(((z23) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                m34 m34Var = (m34) obj;
                if (i == 0 && m34Var.n >= 0.0f && !m34Var.b.canScrollVertically(-1)) {
                    m34Var.n = -1.0f;
                    break;
                }
                break;
            case 11:
                j54 j54Var = (j54) obj;
                j54Var.g0 = i == 1;
                if (i != 0) {
                    j54Var.e0 = System.currentTimeMillis() - j54.j0;
                }
                j54Var.invalidate();
                break;
            case 16:
                if (i == 0) {
                    a85 a85Var = (a85) obj;
                    if (a85Var.l2) {
                        a85Var.l2 = false;
                        break;
                    }
                }
                break;
            case 17:
                ((da5) obj).g++;
                break;
            case 18:
                ad5 ad5Var = (ad5) obj;
                if (i == 0) {
                    int M = an.M(16.0f) + ad5Var.x0().getBottom();
                    float f = ad5Var.w;
                    pn9 pn9Var = ad5Var.c;
                    if (f <= 0.5f) {
                        if ((pn9Var.getLayoutManager() != null ? ad5Var.c.getLayoutManager().m(0) : null) != null) {
                            if (ad5Var.y0() + r7.getTop() < 0.0f) {
                                ad5Var.c.C0(0, Math.round(ad5Var.y0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        pn9Var.C0(0, ad5Var.r - M, null);
                        break;
                    }
                }
                break;
            case 19:
                fo5 fo5Var = (fo5) obj;
                if (i == 0) {
                    float f2 = fo5Var.E0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) fo5Var).actionBar;
                        int bottom = aVar.getBottom();
                        bo9 layoutManager = fo5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            fo5Var.Q.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = fo5Var.Q.getLayoutManager() != null ? fo5Var.Q.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            fo5Var.Q.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 20:
                to5 to5Var = (to5) obj;
                if (i == 1) {
                    to5Var.f.r.m();
                    an.x1(to5Var.f.r);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    an.x1(((yo5) obj).c);
                    break;
                }
                break;
            case 22:
                if (i == 1) {
                    an.x1(((np5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 24:
                w46 w46Var = (w46) obj;
                if (i == 1) {
                    o3bVar = ((e) w46Var).simpleActionBar;
                    if (o3bVar.Q) {
                        o3bVar2 = ((e) w46Var).simpleActionBar;
                        an.x1(o3bVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 25:
                if (i == 1) {
                    an.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 27:
                oe7 oe7Var = (oe7) obj;
                oe7Var.i3 = i != 0;
                oe7Var.j3 = i == 1;
                break;
        }
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        q34 q34Var;
        int i3;
        q34 q34Var2;
        tn4 tn4Var;
        a04 a04Var;
        a aVar;
        jx3 jx3Var;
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
                ts2 ts2Var = (ts2) obj;
                ts2Var.w.b(ts2Var.d);
                break;
            case 1:
                ht2 ht2Var = (ht2) obj;
                if (ht2Var.z1.M1) {
                    an.x1(ht2Var.x1.r);
                    break;
                }
                break;
            case 2:
                ht2 ht2Var2 = ((ft2) obj).f;
                int i6 = ht2.O1;
                ht2Var2.b.invalidate();
                break;
            case 3:
                bt2 bt2Var = (bt2) obj;
                bt2Var.n.F1.b(bt2Var.d);
                break;
            case 5:
                ((g33) obj).V0();
                break;
            case 6:
                jl3 jl3Var = (jl3) obj;
                y01 y01Var = jl3Var.s1;
                if (y01Var != null) {
                    qy7 qy7Var = y01Var.c0;
                    if (qy7Var != null && qy7Var.getTop() == y01Var.e0) {
                        z = true;
                    }
                    jl3Var.u1 = !z;
                    y01Var.invalidate();
                    break;
                }
                break;
            case 7:
                no3 no3Var = (no3) obj;
                no3Var.invalidate();
                no3Var.c();
                ls5 ls5Var = no3Var.N;
                if (ls5Var != null) {
                    ls5Var.f(true);
                    break;
                }
                break;
            case 8:
                g34 g34Var = (g34) obj;
                e34 e34Var = g34Var.c;
                x34 x34Var = g34Var.r;
                int i7 = x34.B1;
                x34Var.b.invalidate();
                if (x34Var.d && g34Var.b.M1 && (q34Var = g34Var.d) != null && q34Var.e != null) {
                    x34Var.C0();
                }
                if (g34Var.e.L0() + 7 >= e34Var.b() - 1) {
                    e34Var.F();
                    break;
                }
                break;
            case 9:
                m34 m34Var = (m34) obj;
                l34 l34Var = m34Var.c;
                b34 b34Var = m34Var.b;
                x34 x34Var2 = m34Var.s;
                int i8 = x34.B1;
                x34Var2.b.invalidate();
                if (m34Var.n < 0.0f) {
                    i3 = m34Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < b34Var.getChildCount()) {
                            View childAt = b34Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > m34Var.n + b34Var.getPaddingTop()) {
                                b34Var.getClass();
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
                int size = l34Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = l34Var.H.keyAt(size);
                        int valueAt = l34Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    m34Var.e.j(i4, true);
                }
                if (x34Var2.d && b34Var.M1 && (q34Var2 = m34Var.f) != null && q34Var2.e != null) {
                    x34Var2.C0();
                    break;
                }
                break;
            case 10:
                h54 h54Var = (h54) obj;
                z44 z44Var = h54Var.o1;
                if (z44Var != null && h54Var.p1.M1 && z44Var.s) {
                    z44Var.s = false;
                    z44Var.invalidate();
                    break;
                }
                break;
            case 11:
                j54 j54Var = (j54) obj;
                if (i2 != 0) {
                    j54Var.e0 = System.currentTimeMillis() - j54.j0;
                    j54Var.invalidate();
                    break;
                }
                break;
            case 12:
                yn4 yn4Var = (yn4) obj;
                if (yn4Var.a.M1 && (tn4Var = yn4Var.O) != null && (a04Var = tn4Var.b) != null) {
                    if (a04Var.e) {
                        a04Var.m(true);
                        break;
                    } else {
                        a04Var.l();
                        break;
                    }
                }
                break;
            case 13:
                ro4 ro4Var = (ro4) obj;
                ro4Var.J.invalidate();
                ro4Var.invalidate();
                break;
            case 14:
                ((pp4) obj).B0();
                break;
            case 15:
                ((c65) obj).G0();
                break;
            case 16:
                a85 a85Var = (a85) obj;
                a85Var.g1();
                if (a85Var.m1.M1 && !a85Var.l2) {
                    an.x1(a85Var.b);
                    break;
                }
                break;
            case 17:
                ((da5) obj).h(i, i2);
                break;
            case 18:
                ((ad5) obj).s.invalidate();
                break;
            case 19:
                fo5 fo5Var = (fo5) obj;
                mk1 mk1Var = fo5Var.D0;
                if (mk1Var == null) {
                    mk1Var = (mk1) fo5Var.K0(fo5Var.d0);
                    fo5Var.D0 = mk1Var;
                }
                int measuredHeight = mk1Var.getMeasuredHeight();
                aVar = ((e) fo5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = fo5Var.D0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                fo5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(fo5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                fo5Var.D0.b.setAlpha(an.V1(1.0f, 0.0f, min));
                fo5Var.D0.f.setAlpha(an.V1(1.0f, 0.0f, min));
                fo5Var.D0.c.setAlpha(an.V1(0.0f, 1.0f, min2));
                float f2 = fo5Var.E0;
                mk1 mk1Var2 = fo5Var.D0;
                if (f2 >= 1.0f) {
                    mk1Var2.setTranslationY(top - f);
                    break;
                } else {
                    mk1Var2.setTranslationY(0.0f);
                    break;
                }
            case 20:
                to5 to5Var = (to5) obj;
                int K0 = to5Var.r.K0();
                View childAt2 = to5Var.n.getChildAt(0);
                ((bp0) to5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < to5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (jx3Var = to5Var.t0) != null) {
                    jx3Var.f(i, i2);
                    to5Var.o0();
                    break;
                }
                break;
            case 23:
                os5 os5Var = (os5) obj;
                if (os5Var.a.M1) {
                    an.x1(os5Var.fragmentView);
                    break;
                }
                break;
            case 26:
                vh6 vh6Var = (vh6) recyclerView.getLayoutManager();
                ud7 ud7Var = (ud7) obj;
                kd7 kd7Var = ud7Var.C;
                if (ud7Var.x && !ud7Var.w && vh6Var != null) {
                    if (ud7Var.f.b() - vh6Var.M0() < 10) {
                        an.r(kd7Var);
                        an.h3(kd7Var);
                        break;
                    }
                }
                break;
            case 27:
                oe7 oe7Var = (oe7) obj;
                bo9 layoutManager = oe7Var.getLayoutManager();
                pe7 pe7Var = oe7Var.m3;
                je7 je7Var = pe7Var.d;
                int M0 = layoutManager == je7Var ? je7Var.M0() : pe7Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    ge7 ge7Var = pe7Var.f;
                    if (M0 > ge7Var.Q0 - 5 && ge7Var.y0 == 0 && (str = ge7Var.w0) != null && str.length() != 0 && (user = ge7Var.A0) != null && (str2 = ge7Var.v0) != null) {
                        ge7Var.T(true, user, str2, ge7Var.w0);
                    }
                }
                boolean z2 = !oe7Var.canScrollVertically(-1);
                oe7Var.canScrollVertically(1);
                pe7Var.n(z2);
                pe7Var.b();
                break;
            case 28:
                di7 di7Var = (di7) obj;
                tb1 tb1Var = di7Var.b;
                cw cwVar = di7Var.f;
                for (int i9 = 0; i9 < cwVar.getChildCount(); i9++) {
                    View childAt3 = cwVar.getChildAt(i9);
                    if (childAt3 instanceof vf2) {
                        ((vf2) childAt3).P3(tb1Var.getMeasuredWidth(), tb1Var.getBackgroundSizeY());
                    }
                }
                xh7 xh7Var = di7Var.e;
                if (xh7Var != null) {
                    xh7Var.v();
                    break;
                }
                break;
            case 29:
                ((hj7) obj).N.invalidate();
                break;
        }
    }
}
