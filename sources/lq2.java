// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lq2 extends ue9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        ata ataVar;
        ata ataVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                qq2 qq2Var = (qq2) obj;
                if (i == 0) {
                    qq2Var.e = !qq2Var.d.canScrollVertically(-1);
                    qq2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 3:
                if (i == 1) {
                    ul.v1(((m03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 8:
                xy3 xy3Var = (xy3) obj;
                if (i == 0 && xy3Var.n >= 0.0f && !xy3Var.b.canScrollVertically(-1)) {
                    xy3Var.n = -1.0f;
                    break;
                }
                break;
            case 10:
                v04 v04Var = (v04) obj;
                v04Var.d0 = i == 1;
                if (i != 0) {
                    v04Var.b0 = System.currentTimeMillis() - v04.g0;
                }
                v04Var.invalidate();
                break;
            case 14:
                if (i == 0) {
                    z05 z05Var = (z05) obj;
                    if (z05Var.i2) {
                        z05Var.i2 = false;
                        break;
                    }
                }
                break;
            case 15:
                ((t25) obj).g++;
                break;
            case 16:
                l55 l55Var = (l55) obj;
                if (i == 0) {
                    int M = ul.M(16.0f) + l55Var.p0().getBottom();
                    float f = l55Var.w;
                    ce9 ce9Var = l55Var.c;
                    if (f <= 0.5f) {
                        if ((ce9Var.getLayoutManager() != null ? l55Var.c.getLayoutManager().m(0) : null) != null) {
                            if (l55Var.q0() + r7.getTop() < 0.0f) {
                                l55Var.c.A0(0, Math.round(l55Var.q0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        ce9Var.A0(0, l55Var.r - M, null);
                        break;
                    }
                }
                break;
            case 17:
                mg5 mg5Var = (mg5) obj;
                if (i == 0) {
                    float f2 = mg5Var.B0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) mg5Var).actionBar;
                        int bottom = aVar.getBottom();
                        pe9 layoutManager = mg5Var.N.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            mg5Var.N.A0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = mg5Var.N.getLayoutManager() != null ? mg5Var.N.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            mg5Var.N.A0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 18:
                ah5 ah5Var = (ah5) obj;
                if (i == 1) {
                    ah5Var.f.r.m();
                    ul.v1(ah5Var.f.r);
                    break;
                }
                break;
            case 19:
                if (i == 1) {
                    ul.v1(((gh5) obj).c);
                    break;
                }
                break;
            case 20:
                if (i == 1) {
                    ul.v1(((wh5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 22:
                rw5 rw5Var = (rw5) obj;
                if (i == 1) {
                    ataVar = ((e) rw5Var).simpleActionBar;
                    if (ataVar.N) {
                        ataVar2 = ((e) rw5Var).simpleActionBar;
                        ul.v1(ataVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 23:
                if (i == 1) {
                    ul.v1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 25:
                p67 p67Var = (p67) obj;
                p67Var.g3 = i != 0;
                p67Var.h3 = i == 1;
                break;
            case 29:
                if (i == 1) {
                    ul.v1(((in7) obj).P1.getEditText());
                    break;
                }
                break;
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        bz3 bz3Var;
        int i3;
        bz3 bz3Var2;
        qi4 qi4Var;
        tv3 tv3Var;
        a aVar;
        at3 at3Var;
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
                sq2 sq2Var = (sq2) obj;
                if (sq2Var.w1.J1) {
                    ul.v1(sq2Var.u1.r);
                    break;
                }
                break;
            case 1:
                sq2 sq2Var2 = ((qq2) obj).f;
                int i6 = sq2.L1;
                sq2Var2.b.invalidate();
                break;
            case 2:
                mq2 mq2Var = (mq2) obj;
                mq2Var.n.C1.b(mq2Var.d);
                break;
            case 4:
                ((t03) obj).U0();
                break;
            case 5:
                hh3 hh3Var = (hh3) obj;
                lz0 lz0Var = hh3Var.p1;
                if (lz0Var != null) {
                    wp7 wp7Var = lz0Var.V;
                    if (wp7Var != null && wp7Var.getTop() == lz0Var.a0) {
                        z = true;
                    }
                    hh3Var.r1 = !z;
                    lz0Var.invalidate();
                    break;
                }
                break;
            case 6:
                mk3 mk3Var = (mk3) obj;
                mk3Var.invalidate();
                mk3Var.c();
                uk5 uk5Var = mk3Var.K;
                if (uk5Var != null) {
                    uk5Var.f(true);
                    break;
                }
                break;
            case 7:
                ry3 ry3Var = (ry3) obj;
                py3 py3Var = ry3Var.c;
                iz3 iz3Var = ry3Var.r;
                int i7 = iz3.y1;
                iz3Var.b.invalidate();
                if (iz3Var.d && ry3Var.b.J1 && (bz3Var = ry3Var.d) != null && bz3Var.e != null) {
                    iz3Var.B0();
                }
                if (ry3Var.e.L0() + 7 >= py3Var.b() - 1) {
                    py3Var.F();
                    break;
                }
                break;
            case 8:
                xy3 xy3Var = (xy3) obj;
                wy3 wy3Var = xy3Var.c;
                ny3 ny3Var = xy3Var.b;
                iz3 iz3Var2 = xy3Var.s;
                int i8 = iz3.y1;
                iz3Var2.b.invalidate();
                if (xy3Var.n < 0.0f) {
                    i3 = xy3Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < ny3Var.getChildCount()) {
                            View childAt = ny3Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > xy3Var.n + ny3Var.getPaddingTop()) {
                                ny3Var.getClass();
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
                int size = wy3Var.E.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = wy3Var.E.keyAt(size);
                        int valueAt = wy3Var.E.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    xy3Var.e.j(i4, true);
                }
                if (iz3Var2.d && ny3Var.J1 && (bz3Var2 = xy3Var.f) != null && bz3Var2.e != null) {
                    iz3Var2.B0();
                    break;
                }
                break;
            case 9:
                t04 t04Var = (t04) obj;
                l04 l04Var = t04Var.l1;
                if (l04Var != null && t04Var.m1.J1 && l04Var.x) {
                    l04Var.x = false;
                    l04Var.invalidate();
                    break;
                }
                break;
            case 10:
                v04 v04Var = (v04) obj;
                if (i2 != 0) {
                    v04Var.b0 = System.currentTimeMillis() - v04.g0;
                    v04Var.invalidate();
                    break;
                }
                break;
            case 11:
                vi4 vi4Var = (vi4) obj;
                if (vi4Var.a.J1 && (qi4Var = vi4Var.L) != null && (tv3Var = qi4Var.b) != null) {
                    if (tv3Var.e) {
                        tv3Var.m(true);
                        break;
                    } else {
                        tv3Var.l();
                        break;
                    }
                }
                break;
            case 12:
                nj4 nj4Var = (nj4) obj;
                nj4Var.G.invalidate();
                nj4Var.invalidate();
                break;
            case 13:
                ((ik4) obj).A0();
                break;
            case 14:
                z05 z05Var = (z05) obj;
                z05Var.e1();
                if (z05Var.j1.J1 && !z05Var.i2) {
                    ul.v1(z05Var.b);
                    break;
                }
                break;
            case 15:
                ((t25) obj).h(i, i2);
                break;
            case 16:
                ((l55) obj).s.invalidate();
                break;
            case 17:
                mg5 mg5Var = (mg5) obj;
                wi1 wi1Var = mg5Var.A0;
                if (wi1Var == null) {
                    wi1Var = (wi1) mg5Var.C0(mg5Var.a0);
                    mg5Var.A0 = wi1Var;
                }
                int measuredHeight = wi1Var.getMeasuredHeight();
                aVar = ((e) mg5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = mg5Var.A0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                mg5Var.B0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(mg5Var.B0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                mg5Var.A0.b.setAlpha(ul.T1(1.0f, 0.0f, min));
                mg5Var.A0.f.setAlpha(ul.T1(1.0f, 0.0f, min));
                mg5Var.A0.c.setAlpha(ul.T1(0.0f, 1.0f, min2));
                float f2 = mg5Var.B0;
                wi1 wi1Var2 = mg5Var.A0;
                if (f2 >= 1.0f) {
                    wi1Var2.setTranslationY(top - f);
                    break;
                } else {
                    wi1Var2.setTranslationY(0.0f);
                    break;
                }
            case 18:
                ah5 ah5Var = (ah5) obj;
                int K0 = ah5Var.r.K0();
                View childAt2 = ah5Var.n.getChildAt(0);
                ((in0) ah5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < ah5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (at3Var = ah5Var.q0) != null) {
                    at3Var.f(i, i2);
                    ah5Var.g0();
                    break;
                }
                break;
            case 21:
                xk5 xk5Var = (xk5) obj;
                if (xk5Var.a.J1) {
                    ul.v1(xk5Var.fragmentView);
                    break;
                }
                break;
            case 24:
                l96 l96Var = (l96) recyclerView.getLayoutManager();
                t57 t57Var = (t57) obj;
                k57 k57Var = t57Var.C;
                if (t57Var.x && !t57Var.w && l96Var != null) {
                    if (t57Var.f.b() - l96Var.M0() < 10) {
                        ul.r(k57Var);
                        ul.e3(k57Var);
                        break;
                    }
                }
                break;
            case 25:
                p67 p67Var = (p67) obj;
                pe9 layoutManager = p67Var.getLayoutManager();
                q67 q67Var = p67Var.k3;
                j67 j67Var = q67Var.d;
                int M0 = layoutManager == j67Var ? j67Var.M0() : q67Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    g67 g67Var = q67Var.f;
                    if (M0 > g67Var.N0 - 5 && g67Var.v0 == 0 && (str = g67Var.t0) != null && str.length() != 0 && (user = g67Var.x0) != null && (str2 = g67Var.s0) != null) {
                        g67Var.T(true, user, str2, g67Var.t0);
                    }
                }
                boolean z2 = !p67Var.canScrollVertically(-1);
                p67Var.canScrollVertically(1);
                q67Var.n(z2);
                q67Var.b();
                break;
            case 26:
                ga7 ga7Var = (ga7) obj;
                ca1 ca1Var = ga7Var.b;
                xu xuVar = ga7Var.f;
                for (int i9 = 0; i9 < xuVar.getChildCount(); i9++) {
                    View childAt3 = xuVar.getChildAt(i9);
                    if (childAt3 instanceof qd2) {
                        ((qd2) childAt3).y3(ca1Var.getMeasuredWidth(), ca1Var.getBackgroundSizeY());
                    }
                }
                aa7 aa7Var = ga7Var.e;
                if (aa7Var != null) {
                    aa7Var.v();
                    break;
                }
                break;
            case 27:
                ((kb7) obj).K.invalidate();
                break;
            case 28:
                tb7 tb7Var = (tb7) obj;
                int K02 = tb7Var.h.K0();
                int abs = K02 != -1 ? Math.abs(tb7Var.h.M0() - K02) + 1 : 0;
                int b2 = recyclerView.getAdapter().b();
                if (abs > 0 && !tb7Var.W && !tb7Var.F && !tb7Var.y.isEmpty() && K02 + abs >= b2 - 5 && tb7Var.E) {
                    tb7Var.h0();
                    break;
                }
                break;
        }
    }

    private final void c(RecyclerView recyclerView, int i) {
    }
}
