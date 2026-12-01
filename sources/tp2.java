// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class tp2 extends oc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oc9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        kqa kqaVar;
        kqa kqaVar2;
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
                yx3 yx3Var = (yx3) obj;
                if (i == 0 && yx3Var.n >= 0.0f && !yx3Var.b.canScrollVertically(-1)) {
                    yx3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                wz3 wz3Var = (wz3) obj;
                wz3Var.d0 = i == 1;
                if (i != 0) {
                    wz3Var.b0 = System.currentTimeMillis() - wz3.g0;
                }
                wz3Var.invalidate();
                break;
            case 14:
                if (i == 0) {
                    qz4 qz4Var = (qz4) obj;
                    if (qz4Var.i2) {
                        qz4Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((k15) obj).g++;
                break;
            case 16:
                c45 c45Var = (c45) obj;
                if (i == 0) {
                    int M = gl.M(16.0f) + c45Var.o0().getBottom();
                    float f = c45Var.w;
                    tb9 tb9Var = c45Var.c;
                    if (f <= 0.5f) {
                        if ((tb9Var.getLayoutManager() != null ? c45Var.c.getLayoutManager().m(0) : null) != null) {
                            if (c45Var.p0() + r7.getTop() < 0.0f) {
                                c45Var.c.A0(0, Math.round(c45Var.p0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        tb9Var.A0(0, c45Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                ef5 ef5Var = (ef5) obj;
                if (i == 0) {
                    float f2 = ef5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) ef5Var).actionBar;
                        int bottom = aVar.getBottom();
                        jc9 layoutManager = ef5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            ef5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = ef5Var.N.getLayoutManager() != null ? ef5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            ef5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                sf5 sf5Var = (sf5) obj;
                if (i == 1) {
                    sf5Var.f.r.m();
                    gl.u1(sf5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    gl.u1(((yf5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    gl.u1(((ng5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                jv5 jv5Var = (jv5) obj;
                if (i == 1) {
                    kqaVar = ((e) jv5Var).simpleActionBar;
                    if (kqaVar.N) {
                        kqaVar2 = ((e) jv5Var).simpleActionBar;
                        gl.u1(kqaVar2.getSearchField());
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
                f57 f57Var = (f57) obj;
                f57Var.f3 = i != 0;
                f57Var.g3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    gl.u1(((bm7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        cy3 cy3Var;
        int i3;
        cy3 cy3Var2;
        hh4 hh4Var;
        uu3 uu3Var;
        a aVar;
        bs3 bs3Var;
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
                lj5 lj5Var = nj3Var.K;
                if (lj5Var != null) {
                    lj5Var.f(true);
                    break;
                }
                break;
            case 7:
                sx3 sx3Var = (sx3) obj;
                qx3 qx3Var = sx3Var.c;
                jy3 jy3Var = sx3Var.r;
                int i7 = jy3.y1;
                jy3Var.b.invalidate();
                if (jy3Var.d && sx3Var.b.J1 && (cy3Var = sx3Var.d) != null && cy3Var.e != null) {
                    jy3Var.B0();
                }
                if (sx3Var.e.L0() + 7 >= qx3Var.b() - 1) {
                    qx3Var.F();
                    break;
                }
                break;
            case 8:
                yx3 yx3Var = (yx3) obj;
                xx3 xx3Var = yx3Var.c;
                nx3 nx3Var = yx3Var.b;
                jy3 jy3Var2 = yx3Var.s;
                int i8 = jy3.y1;
                jy3Var2.b.invalidate();
                if (yx3Var.n < 0.0f) {
                    i3 = yx3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < nx3Var.getChildCount()) {
                            View childAt = nx3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > yx3Var.n + nx3Var.getPaddingTop()) {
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
                int size = xx3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = xx3Var.E.keyAt(size);
                        int valueAt = xx3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    yx3Var.e.j(i4, true);
                }
                if (jy3Var2.d && nx3Var.J1 && (cy3Var2 = yx3Var.f) != null && cy3Var2.e != null) {
                    jy3Var2.B0();
                    break;
                }
                break;
            case 9:
                uz3 uz3Var = (uz3) obj;
                mz3 mz3Var = uz3Var.l1;
                if (mz3Var != null && uz3Var.m1.J1 && mz3Var.x) {
                    mz3Var.x = false;
                    mz3Var.invalidate();
                    break;
                }
                break;
            case 10:
                wz3 wz3Var = (wz3) obj;
                if (i2 != 0) {
                    wz3Var.b0 = System.currentTimeMillis() - wz3.g0;
                    wz3Var.invalidate();
                    break;
                }
                break;
            case 11:
                mh4 mh4Var = (mh4) obj;
                if (mh4Var.a.J1 && (hh4Var = mh4Var.L) != null && (uu3Var = hh4Var.b) != null) {
                    if (uu3Var.e) {
                        uu3Var.m(true);
                        break;
                    } else {
                        uu3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                gi4 gi4Var = (gi4) obj;
                gi4Var.G.invalidate();
                gi4Var.invalidate();
                break;
            case 13:
                ((cj4) obj).A0();
                break;
            case 14:
                qz4 qz4Var = (qz4) obj;
                qz4Var.e1();
                if (qz4Var.j1.J1 && !qz4Var.i2) {
                    gl.u1(qz4Var.b);
                    break;
                }
                break;
            case 15:
                ((k15) obj).h(i, i2);
                break;
            case 16:
                ((c45) obj).s.invalidate();
                break;
            case 17:
                ef5 ef5Var = (ef5) obj;
                di1 di1Var = ef5Var.A0;
                if (di1Var == null) {
                    di1Var = (di1) ef5Var.B0(ef5Var.a0);
                    ef5Var.A0 = di1Var;
                }
                int measuredHeight = di1Var.getMeasuredHeight();
                aVar = ((e) ef5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = ef5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                ef5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(ef5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                ef5Var.A0.b.setAlpha(gl.S1(1.0f, 0.0f, min));
                ef5Var.A0.f.setAlpha(gl.S1(1.0f, 0.0f, min));
                ef5Var.A0.c.setAlpha(gl.S1(0.0f, 1.0f, min2));
                float f2 = ef5Var.B0;
                di1 di1Var2 = ef5Var.A0;
                if (f2 >= 1.0f) {
                    di1Var2.setTranslationY(top - f);
                    break;
                } else {
                    di1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                sf5 sf5Var = (sf5) obj;
                int K0 = sf5Var.r.K0();
                View childAt2 = sf5Var.n.getChildAt(0);
                ((qm0) sf5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < sf5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (bs3Var = sf5Var.q0) != null) {
                    bs3Var.f(i, i2);
                    sf5Var.f0();
                    break;
                }
                break;
            case 21:
                oj5 oj5Var = (oj5) obj;
                if (oj5Var.a.J1) {
                    gl.u1(oj5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                b86 b86Var = (b86) recyclerView.getLayoutManager();
                j47 j47Var = (j47) obj;
                a47 a47Var = j47Var.C;
                if (j47Var.x && !j47Var.w && b86Var != null) {
                    if (j47Var.f.b() - b86Var.M0() < 10) {
                        gl.r(a47Var);
                        gl.d3(a47Var);
                        break;
                    }
                }
                break;
            case 25:
                f57 f57Var = (f57) obj;
                jc9 layoutManager = f57Var.getLayoutManager();
                g57 g57Var = f57Var.j3;
                z47 z47Var = g57Var.d;
                int M0 = layoutManager == z47Var ? z47Var.M0() : g57Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    w47 w47Var = g57Var.f;
                    if (M0 > w47Var.N0 - 5 && w47Var.v0 == 0 && (str = w47Var.t0) != null && str.length() != 0 && (user = w47Var.x0) != null && (str2 = w47Var.s0) != null) {
                        w47Var.T(true, user, str2, w47Var.t0);
                    }
                }
                boolean z2 = !f57Var.canScrollVertically(-1);
                f57Var.canScrollVertically(1);
                g57Var.n(z2);
                g57Var.b();
                break;
            case 26:
                w87 w87Var = (w87) obj;
                k91 k91Var = w87Var.b;
                eu euVar = w87Var.f;
                for (int i9 = 0; i9 < euVar.getChildCount(); i9++) {
                    View childAt3 = euVar.getChildAt(i9);
                    if (childAt3 instanceof yc2) {
                        ((yc2) childAt3).B3(k91Var.getMeasuredWidth(), k91Var.getBackgroundSizeY());
                    }
                }
                q87 q87Var = w87Var.e;
                if (q87Var != null) {
                    q87Var.v();
                    break;
                }
                break;
            case 27:
                ((aa7) obj).K.invalidate();
                break;
            case 28:
                ja7 ja7Var = (ja7) obj;
                int K02 = ja7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(ja7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !ja7Var.W && !ja7Var.F && !ja7Var.y.isEmpty() && K02 + abs >= b2 - 5 && ja7Var.E) {
                    ja7Var.g0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
