// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tp2 extends pc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pc9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        lqa lqaVar;
        lqa lqaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                yp2 yp2Var = (yp2) obj;
                if (i == 0) {
                    yp2Var.e = !yp2Var.d.canScrollVertically(-1);
                    yp2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    gl.u1(((oz2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                xx3 xx3Var = (xx3) obj;
                if (i == 0 && xx3Var.n >= 0.0f && !xx3Var.b.canScrollVertically(-1)) {
                    xx3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                vz3 vz3Var = (vz3) obj;
                vz3Var.d0 = i == 1;
                if (i != 0) {
                    vz3Var.b0 = System.currentTimeMillis() - vz3.g0;
                }
                vz3Var.invalidate();
                break;
            case 14:
                if (i == 0) {
                    pz4 pz4Var = (pz4) obj;
                    if (pz4Var.i2) {
                        pz4Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((j15) obj).g++;
                break;
            case 16:
                b45 b45Var = (b45) obj;
                if (i == 0) {
                    int M = gl.M(16.0f) + b45Var.p0().getBottom();
                    float f = b45Var.w;
                    ub9 ub9Var = b45Var.c;
                    if (f <= 0.5f) {
                        if ((ub9Var.getLayoutManager() != null ? b45Var.c.getLayoutManager().m(0) : null) != null) {
                            if (b45Var.q0() + r7.getTop() < 0.0f) {
                                b45Var.c.A0(0, Math.round(b45Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        ub9Var.A0(0, b45Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                df5 df5Var = (df5) obj;
                if (i == 0) {
                    float f2 = df5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) df5Var).actionBar;
                        int bottom = aVar.getBottom();
                        kc9 layoutManager = df5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            df5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = df5Var.N.getLayoutManager() != null ? df5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            df5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                rf5 rf5Var = (rf5) obj;
                if (i == 1) {
                    rf5Var.f.r.m();
                    gl.u1(rf5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    gl.u1(((xf5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    gl.u1(((mg5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                iv5 iv5Var = (iv5) obj;
                if (i == 1) {
                    lqaVar = ((e) iv5Var).simpleActionBar;
                    if (lqaVar.N) {
                        lqaVar2 = ((e) iv5Var).simpleActionBar;
                        gl.u1(lqaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    gl.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 25:
                e57 e57Var = (e57) obj;
                e57Var.f3 = i != 0;
                e57Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    gl.u1(((bm7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // pc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        by3 by3Var;
        int i3;
        by3 by3Var2;
        gh4 gh4Var;
        tu3 tu3Var;
        a aVar;
        as3 as3Var;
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
                aq2 aq2Var = (aq2) obj;
                if (aq2Var.w1.J1) {
                    gl.u1(aq2Var.u1.r);
                    break;
                }
                break;
            case 1:
                aq2 aq2Var2 = ((yp2) obj).f;
                int i6 = aq2.L1;
                aq2Var2.b.invalidate();
                break;
            case 2:
                up2 up2Var = (up2) obj;
                up2Var.n.C1.b(up2Var.d);
                break;
            case 4:
                ((vz2) obj).U0();
                break;
            case 5:
                ig3 ig3Var = (ig3) obj;
                ty0 ty0Var = ig3Var.p1;
                if (ty0Var != null) {
                    po7 po7Var = ty0Var.o0;
                    if (po7Var != null && po7Var.getTop() == ty0Var.q0) {
                        z = true;
                    }
                    ig3Var.r1 = !z;
                    ty0Var.invalidate();
                    break;
                }
                break;
            case 6:
                nj3 nj3Var = (nj3) obj;
                nj3Var.invalidate();
                nj3Var.c();
                kj5 kj5Var = nj3Var.K;
                if (kj5Var != null) {
                    kj5Var.f(true);
                    break;
                }
                break;
            case 7:
                rx3 rx3Var = (rx3) obj;
                px3 px3Var = rx3Var.c;
                iy3 iy3Var = rx3Var.r;
                int i7 = iy3.y1;
                iy3Var.b.invalidate();
                if (iy3Var.d && rx3Var.b.J1 && (by3Var = rx3Var.d) != null && by3Var.e != null) {
                    iy3Var.B0();
                }
                if (rx3Var.e.L0() + 7 >= px3Var.b() - 1) {
                    px3Var.F();
                    break;
                }
                break;
            case 8:
                xx3 xx3Var = (xx3) obj;
                wx3 wx3Var = xx3Var.c;
                nx3 nx3Var = xx3Var.b;
                iy3 iy3Var2 = xx3Var.s;
                int i8 = iy3.y1;
                iy3Var2.b.invalidate();
                if (xx3Var.n < 0.0f) {
                    i3 = xx3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < nx3Var.getChildCount()) {
                            View childAt = nx3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > xx3Var.n + nx3Var.getPaddingTop()) {
                                nx3Var.getClass();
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
                int size = wx3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = wx3Var.E.keyAt(size);
                        int valueAt = wx3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    xx3Var.e.j(i4, true);
                }
                if (iy3Var2.d && nx3Var.J1 && (by3Var2 = xx3Var.f) != null && by3Var2.e != null) {
                    iy3Var2.B0();
                    break;
                }
                break;
            case 9:
                tz3 tz3Var = (tz3) obj;
                lz3 lz3Var = tz3Var.l1;
                if (lz3Var != null && tz3Var.m1.J1 && lz3Var.x) {
                    lz3Var.x = false;
                    lz3Var.invalidate();
                    break;
                }
                break;
            case 10:
                vz3 vz3Var = (vz3) obj;
                if (i2 != 0) {
                    vz3Var.b0 = System.currentTimeMillis() - vz3.g0;
                    vz3Var.invalidate();
                    break;
                }
                break;
            case 11:
                lh4 lh4Var = (lh4) obj;
                if (lh4Var.a.J1 && (gh4Var = lh4Var.L) != null && (tu3Var = gh4Var.b) != null) {
                    if (tu3Var.e) {
                        tu3Var.m(true);
                        break;
                    } else {
                        tu3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                fi4 fi4Var = (fi4) obj;
                fi4Var.G.invalidate();
                fi4Var.invalidate();
                break;
            case 13:
                ((bj4) obj).A0();
                break;
            case 14:
                pz4 pz4Var = (pz4) obj;
                pz4Var.e1();
                if (pz4Var.j1.J1 && !pz4Var.i2) {
                    gl.u1(pz4Var.b);
                    break;
                }
                break;
            case 15:
                ((j15) obj).h(i, i2);
                break;
            case 16:
                ((b45) obj).s.invalidate();
                break;
            case 17:
                df5 df5Var = (df5) obj;
                di1 di1Var = df5Var.A0;
                if (di1Var == null) {
                    di1Var = (di1) df5Var.C0(df5Var.a0);
                    df5Var.A0 = di1Var;
                }
                int measuredHeight = di1Var.getMeasuredHeight();
                aVar = ((e) df5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = df5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                df5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(df5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                df5Var.A0.b.setAlpha(gl.S1(1.0f, 0.0f, min));
                df5Var.A0.f.setAlpha(gl.S1(1.0f, 0.0f, min));
                df5Var.A0.c.setAlpha(gl.S1(0.0f, 1.0f, min2));
                float f2 = df5Var.B0;
                di1 di1Var2 = df5Var.A0;
                if (f2 >= 1.0f) {
                    di1Var2.setTranslationY(top - f);
                    break;
                } else {
                    di1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                rf5 rf5Var = (rf5) obj;
                int K0 = rf5Var.r.K0();
                View childAt2 = rf5Var.n.getChildAt(0);
                ((qm0) rf5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < rf5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (as3Var = rf5Var.q0) != null) {
                    as3Var.f(i, i2);
                    rf5Var.g0();
                    break;
                }
                break;
            case 21:
                nj5 nj5Var = (nj5) obj;
                if (nj5Var.a.J1) {
                    gl.u1(nj5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                a86 a86Var = (a86) recyclerView.getLayoutManager();
                i47 i47Var = (i47) obj;
                z37 z37Var = i47Var.C;
                if (i47Var.x && !i47Var.w && a86Var != null) {
                    if (i47Var.f.b() - a86Var.M0() < 10) {
                        gl.r(z37Var);
                        gl.d3(z37Var);
                        break;
                    }
                }
                break;
            case 25:
                e57 e57Var = (e57) obj;
                kc9 layoutManager = e57Var.getLayoutManager();
                f57 f57Var = e57Var.j3;
                y47 y47Var = f57Var.d;
                int M0 = layoutManager == y47Var ? y47Var.M0() : f57Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    v47 v47Var = f57Var.f;
                    if (M0 > v47Var.N0 - 5 && v47Var.v0 == 0 && (str = v47Var.t0) != null && str.length() != 0 && (user = v47Var.x0) != null && (str2 = v47Var.s0) != null) {
                        v47Var.T(true, user, str2, v47Var.t0);
                    }
                }
                boolean z2 = !e57Var.canScrollVertically(-1);
                e57Var.canScrollVertically(1);
                f57Var.n(z2);
                f57Var.b();
                break;
            case 26:
                v87 v87Var = (v87) obj;
                k91 k91Var = v87Var.b;
                eu euVar = v87Var.f;
                for (int i9 = 0; i9 < euVar.getChildCount(); i9++) {
                    View childAt3 = euVar.getChildAt(i9);
                    if (childAt3 instanceof yc2) {
                        ((yc2) childAt3).B3(k91Var.getMeasuredWidth(), k91Var.getBackgroundSizeY());
                    }
                }
                p87 p87Var = v87Var.e;
                if (p87Var != null) {
                    p87Var.v();
                    break;
                }
                break;
            case 27:
                ((z97) obj).K.invalidate();
                break;
            case 28:
                ia7 ia7Var = (ia7) obj;
                int K02 = ia7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(ia7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !ia7Var.W && !ia7Var.F && !ia7Var.y.isEmpty() && K02 + abs >= b2 - 5 && ia7Var.E) {
                    ia7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
