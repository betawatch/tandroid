// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class dz implements x21 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x21
    public final boolean a() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return true;
            case 7:
                return false;
        }
    }

    @Override // x21
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                ta1 ta1Var = (ta1) obj;
                ta1Var.R = Math.max(0.0f, (f - ta1Var.S) - ta1Var.Q);
                ta1Var.b0();
                break;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.d0();
                break;
            case 10:
                om3 om3Var = (om3) obj;
                UndoView undoView = om3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    om3Var.w1 = Math.max(0.0f, (f - om3Var.m4) - om3Var.p4);
                    om3Var.v5();
                    break;
                }
                break;
        }
    }

    @Override // x21
    public final void c(b41 b41Var) {
        rg8 rg8Var;
        switch (this.a) {
            case 16:
                if (b41Var.a == 2 && (rg8Var = ((cg8) this.b).y.r1) != null) {
                    qob qobVar = ((hob) rg8Var).d;
                    qobVar.Y0 = false;
                    qobVar.U();
                    break;
                }
                break;
        }
    }

    @Override // x21
    public final boolean d() {
        switch (this.a) {
            case 19:
                if (((ProfileActivity) this.b).z5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // x21
    public final int e(int i) {
        int i2;
        int i3;
        hx5 hx5Var;
        qn8 qn8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((d30) obj).e.t1.getHeight();
            case 2:
                vw0 vw0Var = (vw0) obj;
                if (!(vw0Var.getParent() instanceof o32)) {
                    return 0;
                }
                o32 o32Var = (o32) vw0Var.getParent();
                return (int) ((o32Var.getSwipeOffsetY() + o32Var.getOffsetY()) - o32Var.getTopActionBarOffsetY());
            case 3:
                return ((iy0) obj).I.K();
            case 4:
                return 0;
            case 5:
                ta1 ta1Var = (ta1) obj;
                i2 = ta1Var.S;
                i3 = ta1Var.Q;
                break;
            case 6:
                return ((fj1) obj).P.getMeasuredHeight();
            case 7:
                zv1 zv1Var = (zv1) obj;
                zy zyVar = zv1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || zv1Var.e1 == null) ? Math.round(zv1Var.V.getInputBubbleHeight() + bm.M(16.0f) + zv1Var.r7(gec.c) + zyVar.d()) : Math.round(zyVar.d() + bm.M(59.0f));
                }
                return 0;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 9:
                return (int) ((u73) ((k9a) obj).c).v;
            case 10:
                om3 om3Var = (om3) obj;
                return om3Var.a3 != 0 ? bm.M(60.0f) + om3Var.m4 : om3Var.F2();
            case 11:
                l61 l61Var = (l61) obj;
                if (l61Var.getVisibility() == 0) {
                    return bm.M(14.0f) + l61Var.getHeight();
                }
                return 0;
            case 12:
                return 0;
            case 13:
                i3 = ((qq6) obj).P;
                i2 = bm.M(64.0f);
                break;
            case 14:
                hx5Var = ((e) ((bu6) obj)).mSystemInsets;
                i3 = hx5Var.d;
                i2 = bm.M(72.0f);
                break;
            case 15:
                su7 su7Var = (su7) obj;
                return bm.M((su7Var.I0() != 0 ? 60 : 0) + 72) + su7Var.H;
            case 16:
                if (((cg8) obj).y.Y1) {
                    return 0;
                }
                return bm.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((mn8) obj).f0;
                if (!photoViewer.Q4) {
                    b6 b6Var = photoViewer.j0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                    }
                    tk5 tk5Var = photoViewer.m1;
                    return (tk5Var == null || !tk5Var.c()) ? r6 : (bm.S1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) ? (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + r6) : r6;
                }
                yl8 yl8Var = photoViewer.V1;
                if (yl8Var != null) {
                    r6 = yl8Var.M.l;
                    if (yl8Var.getVisibility() == 0 && ((qn8Var = photoViewer.d) == null || !qn8Var.z())) {
                        r6 = nu9.w(12.0f, photoViewer.V1.getEditTextHeight(), r6);
                    }
                }
                qp0 qp0Var = photoViewer.Q0;
                if (qp0Var == null || qp0Var.getVisibility() != 0) {
                    return r6;
                }
                yl8 yl8Var2 = photoViewer.V1;
                return (yl8Var2 == null || !yl8Var2.M.c()) ? r6 + photoViewer.Q0.getHeight() : r6;
            case 18:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.z5 == null ? profileActivity.W6 + profileActivity.V6 : ((int) (((bm.M(52.0f) - profileActivity.z5.getTranslationY()) - (((1.0f - profileActivity.A5[1].getAlpha()) * bm.M(72.0f)) * profileActivity.O.c0(9, false))) - (((1.0f - profileActivity.A5[0].getAlpha()) * bm.M(72.0f)) * profileActivity.O.c0(8, true)))) + profileActivity.W6 + profileActivity.V6;
                o09 o09Var = profileActivity.O;
                float c0 = (o09Var == null || o09Var.L == null) ? 0.0f : o09Var.c0(14, false);
                if (c0 <= 0.0f) {
                    return M;
                }
                mra mraVar = profileActivity.O.L;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = mraVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return bm.Y1(Math.min(1.0f, c0), M, Math.max(M, r6));
            case 20:
                return ((wea) obj).r.getPaddingBottom();
            case 21:
                n5b n5bVar = (n5b) obj;
                return bm.M(10.0f) + ((n5bVar.getHeight() - n5bVar.getPaddingBottom()) - n5bVar.H.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((ngb) obj).r1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 24:
                i3 = ((xnb) obj).d1.getEditTextHeight();
                i2 = bm.M(12.0f);
                break;
            default:
                scc sccVar = (scc) obj;
                y19 y19Var = sccVar.p0;
                if (y19Var == null || y19Var.getVisibility() != 0) {
                    return 0;
                }
                return sccVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // x21
    public final boolean f(int i) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            default:
                return false;
            case 4:
                return ((a00) this.b) != null;
            case 16:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // x21
    public final void g(b41 b41Var) {
        vm0 c;
        rg8 rg8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                f31 f31Var = b41Var.e;
                zv1 zv1Var = (zv1) obj;
                qm0 c2 = zv1Var.M.c(f31Var, null, true);
                boolean z = b41Var.l;
                xv1 xv1Var = zv1Var.Ia;
                if (z) {
                    c = new vm0(xv1Var);
                    c.e = new yn0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = bm.O(0.66f);
                    float O2 = bm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = bm.M(6.0f);
                    float M2 = bm.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = v7e.c(xv1Var);
                }
                c2.q(c);
                c2.s(bm.M(b41Var.l ? 24.0f : 16.0f));
                f31Var.setCustomBackground(c2);
                break;
            case 10:
                UndoView[] undoViewArr = ((om3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 12:
                f31 f31Var2 = b41Var.e;
                k25 k25Var = (k25) obj;
                qm0 c3 = k25Var.k1.c(f31Var2, null, true);
                c3.q(v7e.c(k25Var.H0));
                c3.s(bm.M(16.0f));
                f31Var2.setCustomBackground(c3);
                break;
            case 16:
                if (b41Var.a == 2 && (rg8Var = ((cg8) obj).y.r1) != null) {
                    qob qobVar = ((hob) rg8Var).d;
                    qobVar.Y0 = true;
                    qobVar.U();
                    break;
                }
                break;
        }
    }

    @Override // x21
    public final int h(int i) {
        a aVar;
        int max;
        int max2;
        a aVar2;
        a aVar3;
        a aVar4;
        int i2;
        a aVar5;
        byte b = this.a;
        Object obj = this.b;
        int i3 = 0;
        switch (b) {
            case 0:
                return ((ez) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return bm.m;
            case 4:
                if (((a00) obj) == null) {
                    return bm.m;
                }
                return 0;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.m;
                zv1 zv1Var = (zv1) obj;
                aVar = ((e) zv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zv1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) zv1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, zv1Var.U9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                om3 om3Var = (om3) obj;
                aVar4 = ((e) om3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) om3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                bm3 bm3Var = om3Var.A0;
                int measuredHeight2 = i2 + ((bm3Var == null || bm3Var.getVisibility() != 0) ? 0 : om3Var.A0.getMeasuredHeight());
                rm3 rm3Var = om3Var.L1;
                int height = measuredHeight2 + (rm3Var != null ? rm3Var.getHeight() : 0);
                cl3 cl3Var = om3Var.F0;
                if (cl3Var != null && om3Var.H0) {
                    i3 = (int) ((1.0f - cl3Var.getCollapsedProgress()) * bm.M(81.0f));
                }
                return bm.M(48.0f) + height + i3;
            case 11:
                return 0;
            case 12:
                return bm.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return bm.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + bm.m + ((int) (((mn8) obj).f0.W1.getAlpha() * r2.W1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = bm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((q15) obj).b + bm.M(58.0f));
            case 23:
            case 24:
            default:
                return 0;
        }
        return max + max2;
    }

    private final void A(float f) {
    }

    private final void B(float f) {
    }

    private final void C(float f) {
    }

    private final void D(float f) {
    }

    private final void E(float f) {
    }

    private final void F(b41 b41Var) {
    }

    private final void G(b41 b41Var) {
    }

    private final void H(b41 b41Var) {
    }

    private final void I(b41 b41Var) {
    }

    private final void J(b41 b41Var) {
    }

    private final void K(b41 b41Var) {
    }

    private final void L(b41 b41Var) {
    }

    private final void M(b41 b41Var) {
    }

    private final void N(b41 b41Var) {
    }

    private final void O(b41 b41Var) {
    }

    private final void P(b41 b41Var) {
    }

    private final void Q(b41 b41Var) {
    }

    private final void R(b41 b41Var) {
    }

    private final void S(b41 b41Var) {
    }

    private final void T(b41 b41Var) {
    }

    private final void U(b41 b41Var) {
    }

    private final void V(b41 b41Var) {
    }

    private final void W(b41 b41Var) {
    }

    private final void X(b41 b41Var) {
    }

    private final void Y(b41 b41Var) {
    }

    private final void Z(b41 b41Var) {
    }

    private final void a0(b41 b41Var) {
    }

    private final void b0(b41 b41Var) {
    }

    private final void c0(b41 b41Var) {
    }

    private final void d0(b41 b41Var) {
    }

    private final void e0(b41 b41Var) {
    }

    private final void f0(b41 b41Var) {
    }

    private final void g0(b41 b41Var) {
    }

    private final void h0(b41 b41Var) {
    }

    private final void i(float f) {
    }

    private final void i0(b41 b41Var) {
    }

    private final void j(float f) {
    }

    private final void j0(b41 b41Var) {
    }

    private final void k(float f) {
    }

    private final void k0(b41 b41Var) {
    }

    private final void l(float f) {
    }

    private final void l0(b41 b41Var) {
    }

    private final void m(float f) {
    }

    private final void m0(b41 b41Var) {
    }

    private final void n(float f) {
    }

    private final void n0(b41 b41Var) {
    }

    private final void o(float f) {
    }

    private final void o0(b41 b41Var) {
    }

    private final void p(float f) {
    }

    private final void p0(b41 b41Var) {
    }

    private final void q(float f) {
    }

    private final void q0(b41 b41Var) {
    }

    private final void r(float f) {
    }

    private final void r0(b41 b41Var) {
    }

    private final void s(float f) {
    }

    private final void s0(b41 b41Var) {
    }

    private final void t(float f) {
    }

    private final void t0(b41 b41Var) {
    }

    private final void u(float f) {
    }

    private final void u0(b41 b41Var) {
    }

    private final void v(float f) {
    }

    private final void v0(b41 b41Var) {
    }

    private final void w(float f) {
    }

    private final void w0(b41 b41Var) {
    }

    private final void x(float f) {
    }

    private final void x0(b41 b41Var) {
    }

    private final void y(float f) {
    }

    private final void y0(b41 b41Var) {
    }

    private final void z(float f) {
    }

    private final void z0(b41 b41Var) {
    }
}
