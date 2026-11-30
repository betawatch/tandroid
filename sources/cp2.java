// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cp2 extends da9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cp2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        vna vnaVar;
        vna vnaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ep2 ep2Var = (ep2) obj;
                if (i == 0) {
                    ep2Var.e = !ep2Var.d.canScrollVertically(-1);
                    ep2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 2:
                if (i == 1) {
                    gl.u1(((ty2) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 7:
                xw3 xw3Var = (xw3) obj;
                if (i == 0 && xw3Var.n >= 0.0f && !xw3Var.b.canScrollVertically(-1)) {
                    xw3Var.n = -1.0f;
                    break;
                }
                break;
            case 9:
                wy3 wy3Var = (wy3) obj;
                wy3Var.d0 = i == 1;
                if (i != 0) {
                    wy3Var.b0 = System.currentTimeMillis() - wy3.g0;
                }
                wy3Var.invalidate();
                break;
            case 13:
                if (i == 0) {
                    yx4 yx4Var = (yx4) obj;
                    if (yx4Var.m2) {
                        yx4Var.m2 = false;
                        break;
                    }
                }
                break;
            case 14:
                ((sz4) obj).g++;
                break;
            case 15:
                j25 j25Var = (j25) obj;
                if (i == 0) {
                    int M = gl.M(16.0f) + j25Var.n0().getBottom();
                    float f = j25Var.w;
                    l99 l99Var = j25Var.c;
                    if (f <= 0.5f) {
                        if ((l99Var.getLayoutManager() != null ? j25Var.c.getLayoutManager().m(0) : null) != null) {
                            if (j25Var.o0() + r7.getTop() < 0.0f) {
                                j25Var.c.z0(0, Math.round(j25Var.o0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        l99Var.z0(0, j25Var.r - M, null);
                        break;
                    }
                }
                break;
            case 16:
                bd5 bd5Var = (bd5) obj;
                if (i == 0) {
                    float f2 = bd5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) bd5Var).actionBar;
                        int bottom = aVar.getBottom();
                        y99 layoutManager = bd5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            bd5Var.N.z0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = bd5Var.N.getLayoutManager() != null ? bd5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            bd5Var.N.z0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 17:
                pd5 pd5Var = (pd5) obj;
                if (i == 1) {
                    pd5Var.f.r.m();
                    gl.u1(pd5Var.f.r);
                    break;
                }
                break;
            case 18:
                if (i == 1) {
                    gl.u1(((vd5) obj).c);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    gl.u1(((le5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 21:
                ht5 ht5Var = (ht5) obj;
                if (i == 1) {
                    vnaVar = ((e) ht5Var).simpleActionBar;
                    if (vnaVar.L) {
                        vnaVar2 = ((e) ht5Var).simpleActionBar;
                        gl.u1(vnaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 22:
                if (i == 1) {
                    gl.u1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 24:
                e37 e37Var = (e37) obj;
                e37Var.f3 = i != 0;
                e37Var.g3 = i == 1;
                break;
            case 28:
                if (i == 1) {
                    gl.u1(((zj7) obj).T1.getEditText());
                    break;
                }
                break;
            case 29:
                if (i == 1) {
                    gl.u1(((NotificationsCustomSettingsActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bx3 bx3Var;
        int i3;
        bx3 bx3Var2;
        fg4 fg4Var;
        vt3 vt3Var;
        a aVar;
        dr3 dr3Var;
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
                gp2 gp2Var = ((ep2) obj).f;
                int i6 = gp2.P1;
                gp2Var.b.invalidate();
                break;
            case 1:
                zo2 zo2Var = (zo2) obj;
                zo2Var.n.G1.b(zo2Var.d);
                break;
            case 3:
                ((az2) obj).a1();
                break;
            case 4:
                mf3 mf3Var = (mf3) obj;
                iy0 iy0Var = mf3Var.t1;
                if (iy0Var != null) {
                    nm7 nm7Var = iy0Var.i0;
                    if (nm7Var != null && nm7Var.getTop() == iy0Var.k0) {
                        z = true;
                    }
                    mf3Var.v1 = !z;
                    iy0Var.invalidate();
                    break;
                }
                break;
            case 5:
                ri3 ri3Var = (ri3) obj;
                ri3Var.invalidate();
                ri3Var.c();
                jh5 jh5Var = ri3Var.K;
                if (jh5Var != null) {
                    jh5Var.f(true);
                    break;
                }
                break;
            case 6:
                qw3 qw3Var = (qw3) obj;
                ow3 ow3Var = qw3Var.c;
                ix3 ix3Var = qw3Var.r;
                int i7 = ix3.C1;
                ix3Var.b.invalidate();
                if (ix3Var.d && qw3Var.b.J1 && (bx3Var = qw3Var.d) != null && bx3Var.e != null) {
                    ix3Var.H0();
                }
                if (qw3Var.e.L0() + 7 >= ow3Var.b() - 1) {
                    ow3Var.F();
                    break;
                }
                break;
            case 7:
                xw3 xw3Var = (xw3) obj;
                ww3 ww3Var = xw3Var.c;
                mw3 mw3Var = xw3Var.b;
                ix3 ix3Var2 = xw3Var.s;
                int i8 = ix3.C1;
                ix3Var2.b.invalidate();
                if (xw3Var.n < 0.0f) {
                    i3 = xw3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < mw3Var.getChildCount()) {
                            View childAt = mw3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > xw3Var.n + mw3Var.getPaddingTop()) {
                                mw3Var.getClass();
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
                int size = ww3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = ww3Var.E.keyAt(size);
                        int valueAt = ww3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    xw3Var.e.j(i4, true);
                }
                if (ix3Var2.d && mw3Var.J1 && (bx3Var2 = xw3Var.f) != null && bx3Var2.e != null) {
                    ix3Var2.H0();
                    break;
                }
                break;
            case 8:
                uy3 uy3Var = (uy3) obj;
                my3 my3Var = uy3Var.p1;
                if (my3Var != null && uy3Var.q1.J1 && my3Var.x) {
                    my3Var.x = false;
                    my3Var.invalidate();
                    break;
                }
                break;
            case 9:
                wy3 wy3Var = (wy3) obj;
                if (i2 != 0) {
                    wy3Var.b0 = System.currentTimeMillis() - wy3.g0;
                    wy3Var.invalidate();
                    break;
                }
                break;
            case 10:
                kg4 kg4Var = (kg4) obj;
                if (kg4Var.a.J1 && (fg4Var = kg4Var.L) != null && (vt3Var = fg4Var.b) != null) {
                    if (vt3Var.e) {
                        vt3Var.k(true);
                        break;
                    } else {
                        vt3Var.d();
                        break;
                    }
                }
                break;
            case 11:
                ch4 ch4Var = (ch4) obj;
                ch4Var.G.invalidate();
                ch4Var.invalidate();
                break;
            case 12:
                ((xh4) obj).G0();
                break;
            case 13:
                yx4 yx4Var = (yx4) obj;
                yx4Var.k1();
                if (yx4Var.n1.J1 && !yx4Var.m2) {
                    gl.u1(yx4Var.b);
                    break;
                }
                break;
            case 14:
                ((sz4) obj).h(i, i2);
                break;
            case 15:
                ((j25) obj).s.invalidate();
                break;
            case 16:
                bd5 bd5Var = (bd5) obj;
                rh1 rh1Var = bd5Var.A0;
                if (rh1Var == null) {
                    rh1Var = (rh1) bd5Var.B0(bd5Var.a0);
                    bd5Var.A0 = rh1Var;
                }
                int measuredHeight = rh1Var.getMeasuredHeight();
                aVar = ((e) bd5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = bd5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                bd5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(bd5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                bd5Var.A0.b.setAlpha(gl.S1(1.0f, 0.0f, min));
                bd5Var.A0.f.setAlpha(gl.S1(1.0f, 0.0f, min));
                bd5Var.A0.c.setAlpha(gl.S1(0.0f, 1.0f, min2));
                float f2 = bd5Var.B0;
                rh1 rh1Var2 = bd5Var.A0;
                if (f2 >= 1.0f) {
                    rh1Var2.setTranslationY(top - f);
                    break;
                } else {
                    rh1Var2.setTranslationY(0.0f);
                    break;
                }
            case 17:
                pd5 pd5Var = (pd5) obj;
                int K0 = pd5Var.r.K0();
                View childAt2 = pd5Var.n.getChildAt(0);
                ((fm0) pd5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < pd5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (dr3Var = pd5Var.q0) != null) {
                    dr3Var.f(i, i2);
                    pd5Var.e0();
                    break;
                }
                break;
            case 20:
                mh5 mh5Var = (mh5) obj;
                if (mh5Var.a.J1) {
                    gl.u1(mh5Var.fragmentView);
                    break;
                }
                break;
            case 23:
                a66 a66Var = (a66) recyclerView.getLayoutManager();
                i27 i27Var = (i27) obj;
                z17 z17Var = i27Var.C;
                if (i27Var.x && !i27Var.w && a66Var != null) {
                    if (i27Var.f.b() - a66Var.M0() < 10) {
                        gl.r(z17Var);
                        gl.d3(z17Var);
                        break;
                    }
                }
                break;
            case 24:
                e37 e37Var = (e37) obj;
                y99 layoutManager = e37Var.getLayoutManager();
                f37 f37Var = e37Var.j3;
                y27 y27Var = f37Var.d;
                int M0 = layoutManager == y27Var ? y27Var.M0() : f37Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    v27 v27Var = f37Var.f;
                    if (M0 > v27Var.N0 - 5 && v27Var.v0 == 0 && (str = v27Var.t0) != null && str.length() != 0 && (user = v27Var.x0) != null && (str2 = v27Var.s0) != null) {
                        v27Var.T(true, user, str2, v27Var.t0);
                    }
                }
                boolean z2 = !e37Var.canScrollVertically(-1);
                e37Var.canScrollVertically(1);
                f37Var.n(z2);
                f37Var.b();
                break;
            case 25:
                t67 t67Var = (t67) obj;
                y81 y81Var = t67Var.b;
                fu fuVar = t67Var.f;
                for (int i9 = 0; i9 < fuVar.getChildCount(); i9++) {
                    View childAt3 = fuVar.getChildAt(i9);
                    if (childAt3 instanceof ec2) {
                        ((ec2) childAt3).B3(y81Var.getMeasuredWidth(), y81Var.getBackgroundSizeY());
                    }
                }
                n67 n67Var = t67Var.e;
                if (n67Var != null) {
                    n67Var.v();
                    break;
                }
                break;
            case 26:
                ((x77) obj).K.invalidate();
                break;
            case 27:
                g87 g87Var = (g87) obj;
                int K02 = g87Var.h.K0();
                int abs = K02 != -1 ? Math.abs(g87Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !g87Var.W && !g87Var.F && !g87Var.y.isEmpty() && K02 + abs >= b2 - 5 && g87Var.E) {
                    g87Var.f0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }

    private final void d(RecyclerView recyclerView, int i, int i2) {
    }
}
