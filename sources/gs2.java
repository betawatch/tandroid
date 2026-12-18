// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gs2 extends sn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gs2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        z2b z2bVar;
        z2b z2bVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ls2 ls2Var = (ls2) obj;
                if (i == 0) {
                    ls2Var.e = !ls2Var.d.canScrollVertically(-1);
                    ls2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    cm.w1(((g23) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                k24 k24Var = (k24) obj;
                if (i == 0 && k24Var.n >= 0.0f && !k24Var.b.canScrollVertically(-1)) {
                    k24Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                j44 j44Var = (j44) obj;
                j44Var.g0 = i == 1;
                if (i != 0) {
                    j44Var.e0 = System.currentTimeMillis() - j44.j0;
                }
                j44Var.invalidate();
                break;
            case 15:
                if (i == 0) {
                    y65 y65Var = (y65) obj;
                    if (y65Var.l2) {
                        y65Var.l2 = false;
                        break;
                    }
                }
                break;
            case 16:
                ((b95) obj).g++;
                break;
            case 17:
                yb5 yb5Var = (yb5) obj;
                if (i == 0) {
                    int M = cm.M(16.0f) + yb5Var.w0().getBottom();
                    float f = yb5Var.w;
                    bn9 bn9Var = yb5Var.c;
                    if (f <= 0.5f) {
                        if ((bn9Var.getLayoutManager() != null ? yb5Var.c.getLayoutManager().m(0) : null) != null) {
                            if (yb5Var.x0() + r7.getTop() < 0.0f) {
                                yb5Var.c.C0(0, Math.round(yb5Var.x0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        bn9Var.C0(0, yb5Var.r - M, null);
                        break;
                    }
                }
                break;
            case 18:
                jn5 jn5Var = (jn5) obj;
                if (i == 0) {
                    float f2 = jn5Var.E0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) jn5Var).actionBar;
                        int bottom = aVar.getBottom();
                        nn9 layoutManager = jn5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            jn5Var.Q.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = jn5Var.Q.getLayoutManager() != null ? jn5Var.Q.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            jn5Var.Q.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 19:
                xn5 xn5Var = (xn5) obj;
                if (i == 1) {
                    xn5Var.f.r.m();
                    cm.w1(xn5Var.f.r);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    cm.w1(((co5) obj).c);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    cm.w1(((ro5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 23:
                y36 y36Var = (y36) obj;
                if (i == 1) {
                    z2bVar = ((e) y36Var).simpleActionBar;
                    if (z2bVar.Q) {
                        z2bVar2 = ((e) y36Var).simpleActionBar;
                        cm.w1(z2bVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 24:
                if (i == 1) {
                    cm.w1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 26:
                yd7 yd7Var = (yd7) obj;
                yd7Var.j3 = i != 0;
                yd7Var.k3 = i == 1;
                break;
        }
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        o24 o24Var;
        int i3;
        o24 o24Var2;
        wm4 wm4Var;
        zy3 zy3Var;
        a aVar;
        jw3 jw3Var;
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
                ns2 ns2Var = (ns2) obj;
                if (ns2Var.z1.M1) {
                    cm.w1(ns2Var.x1.r);
                    break;
                }
                break;
            case 1:
                ns2 ns2Var2 = ((ls2) obj).f;
                int i6 = ns2.O1;
                ns2Var2.b.invalidate();
                break;
            case 2:
                hs2 hs2Var = (hs2) obj;
                hs2Var.n.F1.b(hs2Var.d);
                break;
            case 4:
                ((n23) obj).U0();
                break;
            case 5:
                nk3 nk3Var = (nk3) obj;
                e01 e01Var = nk3Var.s1;
                if (e01Var != null) {
                    wx7 wx7Var = e01Var.c0;
                    if (wx7Var != null && wx7Var.getTop() == e01Var.e0) {
                        z = true;
                    }
                    nk3Var.u1 = !z;
                    e01Var.invalidate();
                    break;
                }
                break;
            case 6:
                qn3 qn3Var = (qn3) obj;
                qn3Var.invalidate();
                qn3Var.c();
                pr5 pr5Var = qn3Var.N;
                if (pr5Var != null) {
                    pr5Var.f(true);
                    break;
                }
                break;
            case 7:
                e24 e24Var = (e24) obj;
                c24 c24Var = e24Var.c;
                v24 v24Var = e24Var.r;
                int i7 = v24.B1;
                v24Var.b.invalidate();
                if (v24Var.d && e24Var.b.M1 && (o24Var = e24Var.d) != null && o24Var.e != null) {
                    v24Var.B0();
                }
                if (e24Var.e.L0() + 7 >= c24Var.b() - 1) {
                    c24Var.F();
                    break;
                }
                break;
            case 8:
                k24 k24Var = (k24) obj;
                j24 j24Var = k24Var.c;
                z14 z14Var = k24Var.b;
                v24 v24Var2 = k24Var.s;
                int i8 = v24.B1;
                v24Var2.b.invalidate();
                if (k24Var.n < 0.0f) {
                    i3 = k24Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < z14Var.getChildCount()) {
                            View childAt = z14Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > k24Var.n + z14Var.getPaddingTop()) {
                                z14Var.getClass();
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
                int size = j24Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = j24Var.H.keyAt(size);
                        int valueAt = j24Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    k24Var.e.j(i4, true);
                }
                if (v24Var2.d && z14Var.M1 && (o24Var2 = k24Var.f) != null && o24Var2.e != null) {
                    v24Var2.B0();
                    break;
                }
                break;
            case 9:
                h44 h44Var = (h44) obj;
                z34 z34Var = h44Var.o1;
                if (z34Var != null && h44Var.p1.M1 && z34Var.s) {
                    z34Var.s = false;
                    z34Var.invalidate();
                    break;
                }
                break;
            case 10:
                j44 j44Var = (j44) obj;
                if (i2 != 0) {
                    j44Var.e0 = System.currentTimeMillis() - j44.j0;
                    j44Var.invalidate();
                    break;
                }
                break;
            case 11:
                bn4 bn4Var = (bn4) obj;
                if (bn4Var.a.M1 && (wm4Var = bn4Var.O) != null && (zy3Var = wm4Var.b) != null) {
                    if (zy3Var.e) {
                        zy3Var.m(true);
                        break;
                    } else {
                        zy3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                wn4 wn4Var = (wn4) obj;
                wn4Var.J.invalidate();
                wn4Var.invalidate();
                break;
            case 13:
                ((so4) obj).A0();
                break;
            case 14:
                ((c55) obj).G0();
                break;
            case 15:
                y65 y65Var = (y65) obj;
                y65Var.f1();
                if (y65Var.m1.M1 && !y65Var.l2) {
                    cm.w1(y65Var.b);
                    break;
                }
                break;
            case 16:
                ((b95) obj).h(i, i2);
                break;
            case 17:
                ((yb5) obj).s.invalidate();
                break;
            case 18:
                jn5 jn5Var = (jn5) obj;
                vj1 vj1Var = jn5Var.D0;
                if (vj1Var == null) {
                    vj1Var = (vj1) jn5Var.K0(jn5Var.d0);
                    jn5Var.D0 = vj1Var;
                }
                int measuredHeight = vj1Var.getMeasuredHeight();
                aVar = ((e) jn5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = jn5Var.D0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                jn5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(jn5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                jn5Var.D0.b.setAlpha(cm.U1(1.0f, 0.0f, min));
                jn5Var.D0.f.setAlpha(cm.U1(1.0f, 0.0f, min));
                jn5Var.D0.c.setAlpha(cm.U1(0.0f, 1.0f, min2));
                float f2 = jn5Var.E0;
                vj1 vj1Var2 = jn5Var.D0;
                if (f2 >= 1.0f) {
                    vj1Var2.setTranslationY(top - f);
                    break;
                } else {
                    vj1Var2.setTranslationY(0.0f);
                    break;
                }
            case 19:
                xn5 xn5Var = (xn5) obj;
                int K0 = xn5Var.r.K0();
                View childAt2 = xn5Var.n.getChildAt(0);
                ((fo0) xn5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < xn5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (jw3Var = xn5Var.t0) != null) {
                    jw3Var.f(i, i2);
                    xn5Var.n0();
                    break;
                }
                break;
            case 22:
                sr5 sr5Var = (sr5) obj;
                if (sr5Var.a.M1) {
                    cm.w1(sr5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                ug6 ug6Var = (ug6) recyclerView.getLayoutManager();
                cd7 cd7Var = (cd7) obj;
                tc7 tc7Var = cd7Var.C;
                if (cd7Var.x && !cd7Var.w && ug6Var != null) {
                    if (cd7Var.f.b() - ug6Var.M0() < 10) {
                        cm.r(tc7Var);
                        cm.f3(tc7Var);
                        break;
                    }
                }
                break;
            case 26:
                yd7 yd7Var = (yd7) obj;
                nn9 layoutManager = yd7Var.getLayoutManager();
                zd7 zd7Var = yd7Var.n3;
                sd7 sd7Var = zd7Var.d;
                int M0 = layoutManager == sd7Var ? sd7Var.M0() : zd7Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    pd7 pd7Var = zd7Var.f;
                    if (M0 > pd7Var.Q0 - 5 && pd7Var.y0 == 0 && (str = pd7Var.w0) != null && str.length() != 0 && (user = pd7Var.A0) != null && (str2 = pd7Var.v0) != null) {
                        pd7Var.T(true, user, str2, pd7Var.w0);
                    }
                }
                boolean z2 = !yd7Var.canScrollVertically(-1);
                yd7Var.canScrollVertically(1);
                zd7Var.n(z2);
                zd7Var.b();
                break;
            case 27:
                ph7 ph7Var = (ph7) obj;
                bb1 bb1Var = ph7Var.b;
                ev evVar = ph7Var.f;
                for (int i9 = 0; i9 < evVar.getChildCount(); i9++) {
                    View childAt3 = evVar.getChildAt(i9);
                    if (childAt3 instanceof bf2) {
                        ((bf2) childAt3).F3(bb1Var.getMeasuredWidth(), bb1Var.getBackgroundSizeY());
                    }
                }
                jh7 jh7Var = ph7Var.e;
                if (jh7Var != null) {
                    jh7Var.v();
                    break;
                }
                break;
            case 28:
                ((ui7) obj).N.invalidate();
                break;
            case 29:
                ej7 ej7Var = (ej7) obj;
                int K02 = ej7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(ej7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !ej7Var.Z && !ej7Var.I && !ej7Var.y.isEmpty() && K02 + abs >= b2 - 5 && ej7Var.H) {
                    ej7Var.o0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
