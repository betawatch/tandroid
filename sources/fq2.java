// default package

import android.os.Build;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fq2 extends sh9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sh9
    public final void a(RecyclerView recyclerView, int i) {
        a aVar;
        View m;
        gva gvaVar;
        gva gvaVar2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                sq2 sq2Var = (sq2) obj;
                if (i == 0) {
                    sq2Var.e = !sq2Var.d.canScrollVertically(-1);
                    sq2Var.d.canScrollVertically(1);
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    nm.x1(((h03) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 9:
                l04 l04Var = (l04) obj;
                if (i == 0 && l04Var.n >= 0.0f && !l04Var.b.canScrollVertically(-1)) {
                    l04Var.n = -1.0f;
                    break;
                }
                break;
            case 11:
                h24 h24Var = (h24) obj;
                h24Var.g0 = i == 1;
                if (i != 0) {
                    h24Var.e0 = System.currentTimeMillis() - h24.j0;
                }
                h24Var.invalidate();
                break;
            case 16:
                if (i == 0) {
                    a45 a45Var = (a45) obj;
                    if (a45Var.l2) {
                        a45Var.l2 = false;
                        break;
                    }
                }
                break;
            case 17:
                ((d65) obj).g++;
                break;
            case 18:
                z85 z85Var = (z85) obj;
                if (i == 0) {
                    int M = nm.M(16.0f) + z85Var.x0().getBottom();
                    float f = z85Var.w;
                    ch9 ch9Var = z85Var.c;
                    if (f <= 0.5f) {
                        if ((ch9Var.getLayoutManager() != null ? z85Var.c.getLayoutManager().m(0) : null) != null) {
                            if (z85Var.y0() + r7.getTop() < 0.0f) {
                                z85Var.c.C0(0, Math.round(z85Var.y0() + r7.getTop()), null);
                                break;
                            }
                        }
                    } else {
                        ch9Var.C0(0, z85Var.r - M, null);
                        break;
                    }
                }
                break;
            case 19:
                yi5 yi5Var = (yi5) obj;
                if (i == 0) {
                    float f2 = yi5Var.E0;
                    if (f2 >= 0.5f && f2 < 1.0f) {
                        aVar = ((e) yi5Var).actionBar;
                        int bottom = aVar.getBottom();
                        nh9 layoutManager = yi5Var.Q.getLayoutManager();
                        if (layoutManager != null && (m = layoutManager.m(0)) != null) {
                            yi5Var.Q.C0(0, m.getBottom() - bottom, null);
                            break;
                        }
                    } else if (f2 < 0.5f) {
                        View m2 = yi5Var.Q.getLayoutManager() != null ? yi5Var.Q.getLayoutManager().m(0) : null;
                        if (m2 != null && m2.getTop() < 0) {
                            yi5Var.Q.C0(0, m2.getTop(), null);
                            break;
                        }
                    }
                }
                break;
            case 20:
                lj5 lj5Var = (lj5) obj;
                if (i == 1) {
                    lj5Var.f.r.m();
                    nm.x1(lj5Var.f.r);
                    break;
                }
                break;
            case 21:
                if (i == 1) {
                    nm.x1(((pj5) obj).c);
                    break;
                }
                break;
            case 22:
                if (i == 1) {
                    nm.x1(((ek5) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 24:
                mz5 mz5Var = (mz5) obj;
                if (i == 1) {
                    gvaVar = ((e) mz5Var).simpleActionBar;
                    if (gvaVar.Q) {
                        gvaVar2 = ((e) mz5Var).simpleActionBar;
                        nm.x1(gvaVar2.getSearchField());
                        break;
                    }
                }
                break;
            case 26:
                if (i == 1) {
                    nm.x1(((LanguageSelectActivity) obj).getParentActivity().getCurrentFocus());
                    break;
                }
                break;
            case 28:
                k97 k97Var = (k97) obj;
                k97Var.i3 = i != 0;
                k97Var.j3 = i == 1;
                break;
        }
    }

    @Override // sh9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        p04 p04Var;
        int i3;
        p04 p04Var2;
        dk4 dk4Var;
        bx3 bx3Var;
        a aVar;
        ju3 ju3Var;
        String str;
        k2d k2dVar;
        String str2;
        byte b = this.a;
        int i4 = -1;
        boolean z = false;
        int i5 = 0;
        z = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                gq2 gq2Var = (gq2) obj;
                gq2Var.w.b(gq2Var.d);
                break;
            case 1:
                uq2 uq2Var = (uq2) obj;
                if (uq2Var.z1.M1) {
                    nm.x1(uq2Var.x1.r);
                    break;
                }
                break;
            case 2:
                uq2 uq2Var2 = ((sq2) obj).f;
                int i6 = uq2.O1;
                uq2Var2.b.invalidate();
                break;
            case 3:
                oq2 oq2Var = (oq2) obj;
                oq2Var.n.F1.b(oq2Var.d);
                break;
            case 5:
                ((o03) obj).V0();
                break;
            case 6:
                oi3 oi3Var = (oi3) obj;
                yz0 yz0Var = oi3Var.s1;
                if (yz0Var != null) {
                    dt7 dt7Var = yz0Var.c0;
                    if (dt7Var != null && dt7Var.getTop() == yz0Var.e0) {
                        z = true;
                    }
                    oi3Var.u1 = !z;
                    yz0Var.invalidate();
                    break;
                }
                break;
            case 7:
                rl3 rl3Var = (rl3) obj;
                rl3Var.invalidate();
                rl3Var.c();
                an5 an5Var = rl3Var.N;
                if (an5Var != null) {
                    an5Var.f(true);
                    break;
                }
                break;
            case 8:
                f04 f04Var = (f04) obj;
                d04 d04Var = f04Var.c;
                w04 w04Var = f04Var.r;
                int i7 = w04.B1;
                w04Var.b.invalidate();
                if (w04Var.d && f04Var.b.M1 && (p04Var = f04Var.d) != null && p04Var.e != null) {
                    w04Var.C0();
                }
                if (f04Var.e.L0() + 7 >= d04Var.b() - 1) {
                    d04Var.F();
                    break;
                }
                break;
            case 9:
                l04 l04Var = (l04) obj;
                k04 k04Var = l04Var.c;
                b04 b04Var = l04Var.b;
                w04 w04Var2 = l04Var.s;
                int i8 = w04.B1;
                w04Var2.b.invalidate();
                if (l04Var.n < 0.0f) {
                    i3 = l04Var.d.H0();
                } else {
                    while (true) {
                        if (i5 < b04Var.getChildCount()) {
                            View childAt = b04Var.getChildAt(i5);
                            if (childAt.getY() + childAt.getHeight() > l04Var.n + b04Var.getPaddingTop()) {
                                b04Var.getClass();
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
                int size = k04Var.H.size() - 1;
                while (true) {
                    if (size >= 0) {
                        int keyAt = k04Var.H.keyAt(size);
                        int valueAt = k04Var.H.valueAt(size);
                        if (i3 >= keyAt) {
                            i4 = valueAt;
                        } else {
                            size--;
                        }
                    }
                }
                if (i4 >= 0) {
                    l04Var.e.j(i4, true);
                }
                if (w04Var2.d && b04Var.M1 && (p04Var2 = l04Var.f) != null && p04Var2.e != null) {
                    w04Var2.C0();
                    break;
                }
                break;
            case 10:
                f24 f24Var = (f24) obj;
                x14 x14Var = f24Var.o1;
                if (x14Var != null && f24Var.p1.M1 && x14Var.s) {
                    x14Var.s = false;
                    x14Var.invalidate();
                    break;
                }
                break;
            case 11:
                h24 h24Var = (h24) obj;
                if (i2 != 0) {
                    h24Var.e0 = System.currentTimeMillis() - h24.j0;
                    h24Var.invalidate();
                    break;
                }
                break;
            case 12:
                ik4 ik4Var = (ik4) obj;
                if (ik4Var.a.M1 && (dk4Var = ik4Var.O) != null && (bx3Var = dk4Var.b) != null) {
                    if (bx3Var.e) {
                        bx3Var.m(true);
                        break;
                    } else {
                        bx3Var.l();
                        break;
                    }
                }
                break;
            case 13:
                cl4 cl4Var = (cl4) obj;
                cl4Var.J.invalidate();
                cl4Var.invalidate();
                break;
            case 14:
                ((xl4) obj).B0();
                break;
            case 15:
                ((c25) obj).G0();
                break;
            case 16:
                a45 a45Var = (a45) obj;
                a45Var.g1();
                if (a45Var.m1.M1 && !a45Var.l2) {
                    nm.x1(a45Var.b);
                    break;
                }
                break;
            case 17:
                ((d65) obj).h(i, i2);
                break;
            case 18:
                ((z85) obj).s.invalidate();
                break;
            case 19:
                yi5 yi5Var = (yi5) obj;
                dj1 dj1Var = yi5Var.D0;
                if (dj1Var == null) {
                    dj1Var = (dj1) yi5Var.K0(yi5Var.d0);
                    yi5Var.D0 = dj1Var;
                }
                int measuredHeight = dj1Var.getMeasuredHeight();
                aVar = ((e) yi5Var).actionBar;
                int measuredHeight2 = measuredHeight - aVar.getMeasuredHeight();
                float top = yi5Var.D0.getTop() * (-1);
                float f = measuredHeight2;
                float max = Math.max(Math.min(1.0f, top / f), 0.0f);
                yi5Var.E0 = max;
                float min = Math.min(max * 2.0f, 1.0f);
                float min2 = Math.min(Math.max(yi5Var.E0 - 0.45f, 0.0f) * 2.0f, 1.0f);
                yi5Var.D0.b.setAlpha(nm.V1(1.0f, 0.0f, min));
                yi5Var.D0.f.setAlpha(nm.V1(1.0f, 0.0f, min));
                yi5Var.D0.c.setAlpha(nm.V1(0.0f, 1.0f, min2));
                float f2 = yi5Var.E0;
                dj1 dj1Var2 = yi5Var.D0;
                if (f2 >= 1.0f) {
                    dj1Var2.setTranslationY(top - f);
                    break;
                } else {
                    dj1Var2.setTranslationY(0.0f);
                    break;
                }
            case 20:
                lj5 lj5Var = (lj5) obj;
                int K0 = lj5Var.r.K0();
                View childAt2 = lj5Var.n.getChildAt(0);
                ((fo0) lj5Var.e.c).a(K0 != 0 || (childAt2 != null ? childAt2.getTop() : 0) < lj5Var.n.getPaddingTop(), true);
                if (Build.VERSION.SDK_INT >= 31 && (ju3Var = lj5Var.t0) != null) {
                    ju3Var.f(i, i2);
                    lj5Var.o0();
                    break;
                }
                break;
            case 23:
                dn5 dn5Var = (dn5) obj;
                if (dn5Var.a.M1) {
                    nm.x1(dn5Var.fragmentView);
                    break;
                }
                break;
            case 25:
                ((z26) obj).D0();
                break;
            case 27:
                xb6 xb6Var = (xb6) recyclerView.getLayoutManager();
                q87 q87Var = (q87) obj;
                i87 i87Var = q87Var.C;
                if (q87Var.x && !q87Var.w && xb6Var != null) {
                    if (q87Var.f.b() - xb6Var.M0() < 10) {
                        nm.r(i87Var);
                        nm.h3(i87Var);
                        break;
                    }
                }
                break;
            case 28:
                k97 k97Var = (k97) obj;
                nh9 layoutManager = k97Var.getLayoutManager();
                l97 l97Var = k97Var.m3;
                g97 g97Var = l97Var.d;
                int M0 = layoutManager == g97Var ? g97Var.M0() : l97Var.c.M0();
                if ((M0 != -1 ? M0 : 0) > 0) {
                    d97 d97Var = l97Var.f;
                    if (M0 > d97Var.Q0 - 5 && d97Var.y0 == 0 && (str = d97Var.w0) != null && str.length() != 0 && (k2dVar = d97Var.A0) != null && (str2 = d97Var.v0) != null) {
                        d97Var.T(true, k2dVar, str2, d97Var.w0);
                    }
                }
                boolean z2 = !k97Var.canScrollVertically(-1);
                k97Var.canScrollVertically(1);
                l97Var.n(z2);
                l97Var.b();
                break;
            case 29:
                wc7 wc7Var = (wc7) obj;
                qa1 qa1Var = wc7Var.b;
                ov ovVar = wc7Var.f;
                for (int i9 = 0; i9 < ovVar.getChildCount(); i9++) {
                    View childAt3 = ovVar.getChildAt(i9);
                    if (childAt3 instanceof pd2) {
                        ((pd2) childAt3).R3(qa1Var.getMeasuredWidth(), qa1Var.getBackgroundSizeY());
                    }
                }
                rc7 rc7Var = wc7Var.e;
                if (rc7Var != null) {
                    rc7Var.v();
                    break;
                }
                break;
        }
    }
}
