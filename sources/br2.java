// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class br2 extends rg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ br2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rg9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        yua yuaVar;
        yua yuaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                gr2 gr2Var = (gr2) obj;
                if (i == 0) {
                    gr2Var.e = !gr2Var.d.canScrollVertically(-1);
                    gr2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    bm.w1(((b13) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                nz3 nz3Var = (nz3) obj;
                if (i == 0 && nz3Var.n >= 0.0f && !nz3Var.b.canScrollVertically(-1)) {
                    nz3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                l14 l14Var = (l14) obj;
                l14Var.d0 = i == 1;
                if (i != 0) {
                    l14Var.b0 = System.currentTimeMillis() - l14.g0;
                }
                l14Var.invalidate();
                break;
            case 15:
                if (i == 0) {
                    r25 r25Var = (r25) obj;
                    if (r25Var.i2) {
                        r25Var.i2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((j45) obj).g++;
                break;
            case 17:
                f75 f75Var = (f75) obj;
                if (i == 0) {
                    int M = bm.M(16.0f) + f75Var.q0().getBottom();
                    float f = f75Var.w;
                    ag9 ag9Var = f75Var.c;
                    if (f <= 0.5f) {
                        if ((ag9Var.getLayoutManager() != null ? f75Var.c.getLayoutManager().m(0) : null) != null) {
                            if (f75Var.r0() + r7.getTop() < 0.0f) {
                                f75Var.c.B0(0, Math.round(f75Var.r0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        ag9Var.B0(0, f75Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                li5 li5Var = (li5) obj;
                if (i == 0) {
                    float f2 = li5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) li5Var).actionBar;
                        int bottom = aVar.getBottom();
                        mg9 layoutManager = li5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            li5Var.N.B0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = li5Var.N.getLayoutManager() != null ? li5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            li5Var.N.B0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                zi5 zi5Var = (zi5) obj;
                if (i == 1) {
                    zi5Var.f.r.m();
                    bm.w1(zi5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    bm.w1(((ej5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    bm.w1(((uj5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                qy5 qy5Var = (qy5) obj;
                if (i == 1) {
                    yuaVar = ((e) qy5Var).simpleActionBar;
                    if (yuaVar.N) {
                        yuaVar2 = ((e) qy5Var).simpleActionBar;
                        bm.w1(yuaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 24:
                if (i == 1) {
                    bm.w1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 26:
                c87 c87Var = (c87) obj;
                c87Var.g3 = i != 0;
                c87Var.h3 = i == 1;
                break;
        }
    }

    @Override // rg9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rz3 rz3Var;
        int i3;
        rz3 rz3Var2;
        fj4 fj4Var;
        jw3 jw3Var;
        a aVar;
        qt3 qt3Var;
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
                ir2 ir2Var = (ir2) obj;
                if (ir2Var.w1.J1) {
                    bm.w1(ir2Var.u1.r);
                    break;
                }
                break;
            case 1:
                ir2 ir2Var2 = ((gr2) obj).f;
                int i6 = ir2.L1;
                ir2Var2.b.invalidate();
                break;
            case 2:
                cr2 cr2Var = (cr2) obj;
                cr2Var.n.C1.b(cr2Var.d);
                break;
            case 4:
                ((i13) obj).U0();
                break;
            case 5:
                yh3 yh3Var = (yh3) obj;
                qz0 qz0Var = yh3Var.p1;
                if (qz0Var != null) {
                    nr7 nr7Var = qz0Var.W;
                    if (nr7Var != null && nr7Var.getTop() == qz0Var.b0) {
                        z = true;
                    }
                    yh3Var.r1 = !z;
                    qz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                cl3 cl3Var = (cl3) obj;
                cl3Var.invalidate();
                cl3Var.c();
                sm5 sm5Var = cl3Var.K;
                if (sm5Var != null) {
                    sm5Var.f(true);
                    break;
                }
                break;
            case 7:
                hz3 hz3Var = (hz3) obj;
                fz3 fz3Var = hz3Var.c;
                yz3 yz3Var = hz3Var.r;
                int i7 = yz3.y1;
                yz3Var.b.invalidate();
                if (yz3Var.d && hz3Var.b.J1 && (rz3Var = hz3Var.d) != null && rz3Var.e != null) {
                    yz3Var.B0();
                }
                if (hz3Var.e.L0() + 7 >= fz3Var.b() - 1) {
                    fz3Var.F();
                    break;
                }
                break;
            case 8:
                nz3 nz3Var = (nz3) obj;
                mz3 mz3Var = nz3Var.c;
                dz3 dz3Var = nz3Var.b;
                yz3 yz3Var2 = nz3Var.s;
                int i8 = yz3.y1;
                yz3Var2.b.invalidate();
                if (nz3Var.n < 0.0f) {
                    i3 = nz3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < dz3Var.getChildCount()) {
                            View childAt = dz3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > nz3Var.n + dz3Var.getPaddingTop()) {
                                dz3Var.getClass();
                                i3 = RecyclerView.T(childAt);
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
                int size = mz3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = mz3Var.E.keyAt(size);
                        int valueAt = mz3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    nz3Var.e.j(i4, true);
                }
                if (yz3Var2.d && dz3Var.J1 && (rz3Var2 = nz3Var.f) != null && rz3Var2.e != null) {
                    yz3Var2.B0();
                    break;
                }
                break;
            case 9:
                j14 j14Var = (j14) obj;
                b14 b14Var = j14Var.l1;
                if (b14Var != null && j14Var.m1.J1 && b14Var.x) {
                    b14Var.x = false;
                    b14Var.invalidate();
                    break;
                }
                break;
            case 10:
                l14 l14Var = (l14) obj;
                if (i2 != 0) {
                    l14Var.b0 = System.currentTimeMillis() - l14.g0;
                    l14Var.invalidate();
                    break;
                }
                break;
            case 11:
                kj4 kj4Var = (kj4) obj;
                if (kj4Var.a.J1 && (fj4Var = kj4Var.L) != null && (jw3Var = fj4Var.b) != null) {
                    if (jw3Var.e) {
                        jw3Var.m(true);
                        break;
                    } else {
                        jw3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                dk4 dk4Var = (dk4) obj;
                dk4Var.G.invalidate();
                dk4Var.invalidate();
                break;
            case 13:
                ((yk4) obj).A0();
                break;
            case 14:
                ((w05) obj).G0();
                break;
            case 15:
                r25 r25Var = (r25) obj;
                r25Var.e1();
                if (r25Var.j1.J1 && !r25Var.i2) {
                    bm.w1(r25Var.b);
                    break;
                }
                break;
            case 16:
                ((j45) obj).h(i, i2);
                break;
            case 17:
                ((f75) obj).s.invalidate();
                break;
            case 18:
                li5 li5Var = (li5) obj;
                bj1 bj1Var = li5Var.A0;
                if (bj1Var == null) {
                    bj1Var = (bj1) li5Var.D0(li5Var.a0);
                    li5Var.A0 = bj1Var;
                }
                int measuredHeight = bj1Var.getMeasuredHeight();
                aVar = ((e) li5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = li5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                li5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(li5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                li5Var.A0.b.setAlpha(bm.U1(1.0f, 0.0f, min));
                li5Var.A0.f.setAlpha(bm.U1(1.0f, 0.0f, min));
                li5Var.A0.c.setAlpha(bm.U1(0.0f, 1.0f, min2));
                float f2 = li5Var.B0;
                bj1 bj1Var2 = li5Var.A0;
                if (f2 >= 1.0f) {
                    bj1Var2.setTranslationY(top - f);
                    break;
                } else {
                    bj1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                zi5 zi5Var = (zi5) obj;
                int K0 = zi5Var.r.K0();
                View childAt2 = zi5Var.n.getChildAt(0);
                ((on0) zi5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < zi5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (qt3Var = zi5Var.q0) != null) {
                    qt3Var.f(i, i2);
                    zi5Var.h0();
                    break;
                }
                break;
            case 22:
                vm5 vm5Var = (vm5) obj;
                if (vm5Var.a.J1) {
                    bm.w1(vm5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                lb6 lb6Var = (lb6) recyclerView.getLayoutManager();
                g77 g77Var = (g77) obj;
                x67 x67Var = g77Var.C;
                if (g77Var.x && !g77Var.w && lb6Var != null) {
                    if (g77Var.f.b() - lb6Var.M0() < 10) {
                        bm.r(x67Var);
                        bm.f3(x67Var);
                        break;
                    }
                }
                break;
            case 26:
                c87 c87Var = (c87) obj;
                mg9 layoutManager = c87Var.getLayoutManager();
                d87 d87Var = c87Var.k3;
                w77 w77Var = d87Var.d;
                int M0 = layoutManager == w77Var ? w77Var.M0() : d87Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    t77 t77Var = d87Var.f;
                    if (M0 > t77Var.N0 - 5 && t77Var.v0 == 0 && (str = t77Var.t0) != null && str.length() != 0 && (user = t77Var.x0) != null && (str2 = t77Var.s0) != null) {
                        t77Var.T(true, user, str2, t77Var.t0);
                    }
                }
                boolean z2 = !c87Var.canScrollVertically(-1);
                c87Var.canScrollVertically(1);
                d87Var.n(z2);
                d87Var.b();
                break;
            case 27:
                sb7 sb7Var = (sb7) obj;
                ka1 ka1Var = sb7Var.b;
                cv cvVar = sb7Var.f;
                for (int i9 = 0; i9 < cvVar.getChildCount(); i9++) {
                    View childAt3 = cvVar.getChildAt(i9);
                    if (childAt3 instanceof yd2) {
                        ((yd2) childAt3).C3(ka1Var.getMeasuredWidth(), ka1Var.getBackgroundSizeY());
                    }
                }
                mb7 mb7Var = sb7Var.e;
                if (mb7Var != null) {
                    mb7Var.v();
                    break;
                }
                break;
            case 28:
                ((yc7) obj).K.invalidate();
                break;
            case 29:
                id7 id7Var = (id7) obj;
                int K02 = id7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(id7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !id7Var.W && !id7Var.F && !id7Var.y.isEmpty() && K02 + abs >= b2 - 5 && id7Var.E) {
                    id7Var.i0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
