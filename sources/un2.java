// default package

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class un2 extends p89 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ un2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        sja sjaVar;
        sja sjaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ho2 ho2Var = (ho2) obj;
                if (i == 0) {
                    ho2Var.e = !ho2Var.d.canScrollVertically(-1);
                    ho2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    pm.x1(((sx2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                hx3 hx3Var = (hx3) obj;
                if (i == 0 && hx3Var.n >= 0.0f && !hx3Var.b.canScrollVertically(-1)) {
                    hx3Var.n = -1.0f;
                    break;
                }
                break;
            case 11:
                yy3 yy3Var = (yy3) obj;
                yy3Var.g0 = i == 1;
                if (i != 0) {
                    yy3Var.e0 = System.currentTimeMillis() - yy3.j0;
                }
                yy3Var.invalidate();
                break;
            case 14:
                if (i == 1) {
                    pm.x1(((oh4) obj).O.getCurrentFocus());
                    break;
                }
                break;
            case 17:
                if (i == 0) {
                    mz4 mz4Var = (mz4) obj;
                    if (mz4Var.l2) {
                        mz4Var.l2 = false;
                        break;
                    }
                }
                break;
            case 18:
                ((n15) obj).g++;
                break;
            case 19:
                i45 i45Var = (i45) obj;
                if (i == 0) {
                    int M = pm.M(16.0f) + i45Var.x0().getBottom();
                    float f = i45Var.w;
                    a89 a89Var = i45Var.c;
                    if (f <= 0.5f) {
                        if ((a89Var.getLayoutManager() != null ? i45Var.c.getLayoutManager().m(0) : null) != null) {
                            if (i45Var.y0() + r7.getTop() < 0.0f) {
                                i45Var.c.C0(0, Math.round(i45Var.y0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        a89Var.C0(0, i45Var.r - M, null);
                        break;
                    }
                }
                break;
            case 20:
                de5 de5Var = (de5) obj;
                if (i == 0) {
                    float f2 = de5Var.E0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) de5Var).actionBar;
                        int bottom = aVar.getBottom();
                        k89 layoutManager = de5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            de5Var.Q.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = de5Var.Q.getLayoutManager() != null ? de5Var.Q.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            de5Var.Q.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 21:
                qe5 qe5Var = (qe5) obj;
                if (i == 1) {
                    qe5Var.f.r.m();
                    pm.x1(qe5Var.f.r);
                    break;
                }
                break;
            case 22:
                if (i == 1) {
                    pm.x1(((ue5) obj).c);
                    break;
                }
                break;
            case 23:
                if (i == 1) {
                    pm.x1(((gf5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 25:
                zt5 zt5Var = (zt5) obj;
                if (i == 1) {
                    sjaVar = ((e) zt5Var).simpleActionBar;
                    if (sjaVar.Q) {
                        sjaVar2 = ((e) zt5Var).simpleActionBar;
                        pm.x1(sjaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 27:
                if (i == 1) {
                    pm.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 29:
                a37 a37Var = (a37) obj;
                a37Var.i3 = i != 0;
                a37Var.j3 = i == 1;
                break;
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        lx3 lx3Var;
        int i3;
        lx3 lx3Var2;
        cg4 cg4Var;
        bu3 bu3Var;
        a aVar;
        kr3 kr3Var;
        String str;
        w8d w8dVar;
        String str2;
        byte b = this.a;
        int i4 = -1;
        boolean z = false;
        int i5 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                vn2 vn2Var = (vn2) obj;
                vn2Var.w.b(vn2Var.d);
                break;
            case 1:
                jo2 jo2Var = (jo2) obj;
                if (jo2Var.z1.M1) {
                    pm.x1(jo2Var.x1.r);
                    break;
                }
                break;
            case 2:
                jo2 jo2Var2 = ((ho2) obj).f;
                int i6 = jo2.O1;
                jo2Var2.b.invalidate();
                break;
            case 3:
                do2 do2Var = (do2) obj;
                do2Var.n.F1.b(do2Var.d);
                break;
            case 5:
                ((zx2) obj).V0();
                break;
            case 6:
                vf3 vf3Var = (vf3) obj;
                iz0 iz0Var = vf3Var.s1;
                if (iz0Var != null) {
                    jm7 jm7Var = iz0Var.c0;
                    if (jm7Var != null && jm7Var.getTop() == iz0Var.e0) {
                        z = true;
                    }
                    vf3Var.u1 = !z;
                    iz0Var.invalidate();
                    break;
                }
                break;
            case 7:
                xi3 xi3Var = (xi3) obj;
                xi3Var.invalidate();
                xi3Var.c();
                yh5 yh5Var = xi3Var.N;
                if (yh5Var != null) {
                    yh5Var.f(true);
                    break;
                }
                break;
            case 8:
                bx3 bx3Var = (bx3) obj;
                zw3 zw3Var = bx3Var.c;
                sx3 sx3Var = bx3Var.r;
                int i7 = sx3.B1;
                sx3Var.b.invalidate();
                if (sx3Var.d && bx3Var.b.M1 && (lx3Var = bx3Var.d) != null && lx3Var.e != null) {
                    sx3Var.C0();
                }
                if (bx3Var.e.L0() + 7 >= zw3Var.b() - 1) {
                    zw3Var.F();
                    break;
                }
                break;
            case 9:
                hx3 hx3Var = (hx3) obj;
                gx3 gx3Var = hx3Var.c;
                xw3 xw3Var = hx3Var.b;
                sx3 sx3Var2 = hx3Var.s;
                int i8 = sx3.B1;
                sx3Var2.b.invalidate();
                if (hx3Var.n < 0.0f) {
                    i3 = hx3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < xw3Var.getChildCount()) {
                            View childAt = xw3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > hx3Var.n + xw3Var.getPaddingTop()) {
                                xw3Var.getClass();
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
                int size = gx3Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = gx3Var.H.keyAt(size);
                        int valueAt = gx3Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    hx3Var.e.j(i4, true);
                }
                if (sx3Var2.d && xw3Var.M1 && (lx3Var2 = hx3Var.f) != null && lx3Var2.e != null) {
                    sx3Var2.C0();
                    break;
                }
                break;
            case 10:
                wy3 wy3Var = (wy3) obj;
                py3 py3Var = wy3Var.o1;
                if (py3Var != null && wy3Var.p1.M1 && py3Var.s) {
                    py3Var.s = false;
                    py3Var.invalidate();
                    break;
                }
                break;
            case 11:
                yy3 yy3Var = (yy3) obj;
                if (i2 != 0) {
                    yy3Var.e0 = System.currentTimeMillis() - yy3.j0;
                    yy3Var.invalidate();
                    break;
                }
                break;
            case 12:
                fg4 fg4Var = (fg4) obj;
                if (fg4Var.a.M1 && (cg4Var = fg4Var.O) != null && (bu3Var = cg4Var.b) != null) {
                    if (!bu3Var.e) {
                        bu3Var.l();
                        break;
                    } else {
                        bu3Var.m(true);
                        break;
                    }
                }
                break;
            case 13:
                yg4 yg4Var = (yg4) obj;
                yg4Var.J.invalidate();
                yg4Var.invalidate();
                break;
            case 14:
                oh4 oh4Var = (oh4) obj;
                ih4 ih4Var = oh4Var.q0;
                h66 h66Var = oh4Var.n0;
                wn0 wn0Var = oh4Var.a;
                mw3 mw3Var = oh4Var.r0;
                if (recyclerView.getAdapter() != null && oh4Var.d != null) {
                    int K0 = h66Var.K0();
                    int M0 = h66Var.M0();
                    int abs = Math.abs(M0 - K0) + 1;
                    int b2 = recyclerView.getAdapter().b();
                    if (!oh4Var.Q && abs > 0 && M0 >= b2 - 10 && !oh4Var.R) {
                        pm.h3(new mw3((Object) this, (byte) 29));
                    }
                    if (oh4Var.d != oh4Var.b0) {
                        View pinnedHeader = oh4Var.b.getPinnedHeader();
                        if (pinnedHeader instanceof u85) {
                            u85 u85Var = (u85) pinnedHeader;
                            CharSequence text = u85Var.getText();
                            if (!TextUtils.isEmpty(text) && u85Var.getAlpha() > 0.0f) {
                                String charSequence = text.toString();
                                if (!TextUtils.equals(ih4Var.c, charSequence)) {
                                    ih4Var.c = charSequence;
                                    ih4Var.a.t(charSequence, true, true);
                                }
                                if (i2 != 0) {
                                    pm.r(mw3Var);
                                    pm.i3(mw3Var, 1650L);
                                    wn0Var.a(true, true);
                                    break;
                                }
                            }
                        }
                        pm.r(mw3Var);
                        wn0Var.a(false, true);
                        break;
                    } else {
                        if (i2 != 0 && !oh4Var.f.isEmpty() && TextUtils.isEmpty(oh4Var.U)) {
                            pm.r(mw3Var);
                            pm.i3(mw3Var, 1650L);
                            wn0Var.a(true, true);
                        }
                        z89 N = recyclerView.N(K0);
                        if (N != null && N.f == 0) {
                            View view = N.a;
                            if (view instanceof cha) {
                                cha chaVar = (cha) view;
                                n57 n57Var = chaVar.e <= 0 ? null : chaVar.b[0];
                                if (n57Var != null) {
                                    int i9 = n57Var.k.date;
                                    ih4Var.getClass();
                                    String u = md6.u(i9, false);
                                    if (!TextUtils.equals(ih4Var.c, u)) {
                                        ih4Var.c = u;
                                        ih4Var.a.t(u, true, true);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 15:
                ((qh4) obj).B0();
                break;
            case 16:
                ((sx4) obj).G0();
                break;
            case 17:
                mz4 mz4Var = (mz4) obj;
                mz4Var.g1();
                if (mz4Var.m1.M1 && !mz4Var.l2) {
                    pm.x1(mz4Var.b);
                    break;
                }
                break;
            case 18:
                ((n15) obj).h(i, i2);
                break;
            case 19:
                ((i45) obj).s.invalidate();
                break;
            case 20:
                de5 de5Var = (de5) obj;
                gi1 gi1Var = de5Var.D0;
                if (gi1Var == null) {
                    gi1Var = (gi1) de5Var.K0(de5Var.d0);
                    de5Var.D0 = gi1Var;
                }
                int measuredHeight = gi1Var.getMeasuredHeight();
                aVar = ((e) de5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = de5Var.D0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                de5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(de5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                de5Var.D0.b.setAlpha(pm.V1(1.0f, 0.0f, min));
                de5Var.D0.f.setAlpha(pm.V1(1.0f, 0.0f, min));
                de5Var.D0.c.setAlpha(pm.V1(0.0f, 1.0f, min2));
                float f2 = de5Var.E0;
                gi1 gi1Var2 = de5Var.D0;
                if (f2 < 1.0f) {
                    gi1Var2.setTranslationY(0.0f);
                    break;
                } else {
                    gi1Var2.setTranslationY(top - f);
                    break;
                }
            case 21:
                qe5 qe5Var = (qe5) obj;
                int K02 = qe5Var.r.K0();
                View childAt2 = qe5Var.n.getChildAt(0);
                ((wn0) qe5Var.e.c).a(K02 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < qe5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (kr3Var = qe5Var.t0) != null) {
                    kr3Var.f(i, i2);
                    qe5Var.m0();
                    break;
                }
                break;
            case 24:
                bi5 bi5Var = (bi5) obj;
                if (bi5Var.a.M1) {
                    pm.x1(bi5Var.fragmentView);
                    break;
                }
                break;
            case 26:
                ((mx5) obj).D0();
                break;
            case 28:
                h66 h66Var2 = (h66) recyclerView.getLayoutManager();
                a27 a27Var = (a27) obj;
                c27 c27Var = a27Var.C;
                if (a27Var.x && !a27Var.w && h66Var2 != null) {
                    if (a27Var.f.b() - h66Var2.M0() < 10) {
                        pm.r(c27Var);
                        pm.h3(c27Var);
                        break;
                    }
                }
                break;
            case 29:
                a37 a37Var = (a37) obj;
                k89 layoutManager = a37Var.getLayoutManager();
                b37 b37Var = a37Var.m3;
                x27 x27Var = b37Var.d;
                int M02 = layoutManager == x27Var ? x27Var.M0() : b37Var.c.M0();
                if ((M02 != -1 ? M02 : 0) > 0) {
                    u27 u27Var = b37Var.f;
                    if (M02 > u27Var.Q0 - 5 && u27Var.y0 == 0 && (str = u27Var.w0) != null && str.length() != 0 && (w8dVar = u27Var.A0) != null && (str2 = u27Var.v0) != null) {
                        u27Var.T(true, w8dVar, str2, u27Var.w0);
                    }
                }
                boolean z2 = !a37Var.canScrollVertically(-1);
                a37Var.canScrollVertically(1);
                b37Var.n(z2);
                b37Var.b();
                break;
        }
    }
}
