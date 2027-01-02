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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oz implements u21 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u21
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

    @Override // u21
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                fa1 fa1Var = (fa1) obj;
                fa1Var.U = Math.max(0.0f, (f - fa1Var.V) - fa1Var.T);
                fa1Var.h0();
                break;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.j0();
                break;
            case 10:
                dk3 dk3Var = (dk3) obj;
                UndoView undoView = dk3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    dk3Var.z1 = Math.max(0.0f, (f - dk3Var.p4) - dk3Var.s4);
                    dk3Var.E5();
                    break;
                }
                break;
        }
    }

    @Override // u21
    public final void c(w31 w31Var) {
        b98 b98Var;
        switch (this.a) {
            case 16:
                if (w31Var.a == 2 && (b98Var = ((m88) this.b).y.u1) != null) {
                    v9b v9bVar = ((n9b) b98Var).d;
                    v9bVar.b1 = false;
                    v9bVar.U();
                    break;
                }
                break;
        }
    }

    @Override // u21
    public final boolean d() {
        switch (this.a) {
            case 19:
                if (((ProfileActivity) this.b).H5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // u21
    public final int e(int i) {
        int i2;
        int i3;
        wr5 wr5Var;
        qf8 qf8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((r30) obj).e.w1.getHeight();
            case 2:
                sw0 sw0Var = (sw0) obj;
                if (!(sw0Var.getParent() instanceof y12)) {
                    return 0;
                }
                y12 y12Var = (y12) sw0Var.getParent();
                return (int) ((y12Var.getSwipeOffsetY() + y12Var.getOffsetY()) - y12Var.getTopActionBarOffsetY());
            case 3:
                return ((ey0) obj).L.J();
            case 4:
                return 0;
            case 5:
                fa1 fa1Var = (fa1) obj;
                i2 = fa1Var.V;
                i3 = fa1Var.T;
                break;
            case 6:
                return ((mi1) obj).S.getMeasuredHeight();
            case 7:
                ku1 ku1Var = (ku1) obj;
                jz jzVar = ku1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || ku1Var.h1 == null) ? Math.round(ku1Var.Y.getInputBubbleHeight() + pm.M(16.0f) + ku1Var.C7(y7f.c) + jzVar.d()) : Math.round(jzVar.d() + pm.M(59.0f));
                }
                return 0;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((j43) ((ey9) obj).c).v;
            case 10:
                dk3 dk3Var = (dk3) obj;
                return dk3Var.d3 != 0 ? pm.M(60.0f) + dk3Var.p4 : dk3Var.M2();
            case 11:
                e61 e61Var = (e61) obj;
                if (e61Var.getVisibility() == 0) {
                    return pm.M(14.0f) + e61Var.getHeight();
                }
                return 0;
            case 12:
                return 0;
            case 13:
                i3 = ((dl6) obj).S;
                i2 = pm.M(64.0f);
                break;
            case 14:
                wr5Var = ((e) ((do6) obj)).mSystemInsets;
                i3 = wr5Var.d;
                i2 = pm.M(72.0f);
                break;
            case 15:
                eo7 eo7Var = (eo7) obj;
                return pm.M((eo7Var.P0() != 0 ? 60 : 0) + 72) + eo7Var.K;
            case 16:
                if (((m88) obj).y.b2) {
                    return 0;
                }
                return pm.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((mf8) obj).i0;
                if (!photoViewer.T4) {
                    c6 c6Var = photoViewer.m0;
                    if (c6Var != null && c6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                    }
                    of5 of5Var = photoViewer.p1;
                    return (of5Var == null || !of5Var.c()) ? r6 : (pm.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) ? (int) ((photoViewer.p1.getAlpha() * photoViewer.p1.getHeight()) + r6) : r6;
                }
                be8 be8Var = photoViewer.Y1;
                if (be8Var != null) {
                    r6 = be8Var.P.l;
                    if (be8Var.getVisibility() == 0 && ((qf8Var = photoViewer.d) == null || !qf8Var.z())) {
                        r6 = s98.u(12.0f, photoViewer.Y1.getEditTextHeight(), r6);
                    }
                }
                up0 up0Var = photoViewer.T0;
                if (up0Var == null || up0Var.getVisibility() != 0) {
                    return r6;
                }
                be8 be8Var2 = photoViewer.Y1;
                return (be8Var2 == null || !be8Var2.P.c()) ? r6 + photoViewer.T0.getHeight() : r6;
            case 18:
                return ((PremiumPreviewFragment) obj).s0.d;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.H5 == null ? profileActivity.e7 + profileActivity.d7 : ((int) (((pm.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * pm.M(72.0f)) * profileActivity.R.d0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * pm.M(72.0f)) * profileActivity.R.d0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                as8 as8Var = profileActivity.R;
                float d0 = (as8Var == null || as8Var.O == null) ? 0.0f : as8Var.d0(14, false);
                if (d0 <= 0.0f) {
                    return M;
                }
                cfa cfaVar = profileActivity.R.O;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = cfaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return pm.Y1(Math.min(1.0f, d0), M, Math.max(M, r6));
            case 20:
                return ((i3a) obj).r.getPaddingBottom();
            case 21:
                dsa dsaVar = (dsa) obj;
                return pm.M(10.0f) + ((dsaVar.getHeight() - dsaVar.getPaddingBottom()) - dsaVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((i2b) obj).u1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 24:
                i3 = ((e9b) obj).g1.getEditTextHeight();
                i2 = pm.M(12.0f);
                break;
            default:
                n6f n6fVar = (n6f) obj;
                eg8 eg8Var = n6fVar.s0;
                if (eg8Var == null || eg8Var.getVisibility() != 0) {
                    return 0;
                }
                return n6fVar.s0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // u21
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
                return ((j00) this.b) != null;
            case 16:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // u21
    public final void g(w31 w31Var) {
        en0 c;
        b98 b98Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                c31 c31Var = w31Var.e;
                ku1 ku1Var = (ku1) obj;
                zm0 c2 = ku1Var.P.c(c31Var, null, true);
                boolean z = w31Var.l;
                iu1 iu1Var = ku1Var.Na;
                if (z) {
                    c = new en0(iu1Var);
                    c.e = new gn0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = pm.O(0.66f);
                    float O2 = pm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = pm.M(6.0f);
                    float M2 = pm.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = n3h.c(iu1Var);
                }
                c2.q(c);
                c2.s(pm.M(w31Var.l ? 24.0f : 16.0f));
                c31Var.setCustomBackground(c2);
                break;
            case 10:
                UndoView[] undoViewArr = ((dk3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(true, 2);
                    break;
                }
                break;
            case 12:
                c31 c31Var2 = w31Var.e;
                uy4 uy4Var = (uy4) obj;
                zm0 c3 = uy4Var.n1.c(c31Var2, null, true);
                c3.q(n3h.c(uy4Var.K0));
                c3.s(pm.M(16.0f));
                c31Var2.setCustomBackground(c3);
                break;
            case 16:
                if (w31Var.a == 2 && (b98Var = ((m88) obj).y.u1) != null) {
                    v9b v9bVar = ((n9b) b98Var).d;
                    v9bVar.b1 = true;
                    v9bVar.U();
                    break;
                }
                break;
        }
    }

    @Override // u21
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
                return ((pz) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return pm.m;
            case 4:
                if (((j00) obj) == null) {
                    return pm.m;
                }
                return 0;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + pm.m;
                ku1 ku1Var = (ku1) obj;
                aVar = ((e) ku1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) ku1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) ku1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, ku1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                dk3 dk3Var = (dk3) obj;
                aVar4 = ((e) dk3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) dk3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                sj3 sj3Var = dk3Var.D0;
                int measuredHeight2 = i2 + ((sj3Var == null || sj3Var.getVisibility() != 0) ? 0 : dk3Var.D0.getMeasuredHeight());
                gk3 gk3Var = dk3Var.O1;
                int height = measuredHeight2 + (gk3Var != null ? gk3Var.getHeight() : 0);
                xi3 xi3Var = dk3Var.I0;
                if (xi3Var != null && dk3Var.K0) {
                    i3 = (int) ((1.0f - xi3Var.getCollapsedProgress()) * pm.M(81.0f));
                }
                return pm.M(48.0f) + height + i3;
            case 11:
                return 0;
            case 12:
                return pm.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return pm.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + pm.m + ((int) (((mf8) obj).i0.Z1.getAlpha() * r2.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = pm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((ay4) obj).b + pm.M(58.0f));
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

    private final void F(w31 w31Var) {
    }

    private final void G(w31 w31Var) {
    }

    private final void H(w31 w31Var) {
    }

    private final void I(w31 w31Var) {
    }

    private final void J(w31 w31Var) {
    }

    private final void K(w31 w31Var) {
    }

    private final void L(w31 w31Var) {
    }

    private final void M(w31 w31Var) {
    }

    private final void N(w31 w31Var) {
    }

    private final void O(w31 w31Var) {
    }

    private final void P(w31 w31Var) {
    }

    private final void Q(w31 w31Var) {
    }

    private final void R(w31 w31Var) {
    }

    private final void S(w31 w31Var) {
    }

    private final void T(w31 w31Var) {
    }

    private final void U(w31 w31Var) {
    }

    private final void V(w31 w31Var) {
    }

    private final void W(w31 w31Var) {
    }

    private final void X(w31 w31Var) {
    }

    private final void Y(w31 w31Var) {
    }

    private final void Z(w31 w31Var) {
    }

    private final void a0(w31 w31Var) {
    }

    private final void b0(w31 w31Var) {
    }

    private final void c0(w31 w31Var) {
    }

    private final void d0(w31 w31Var) {
    }

    private final void e0(w31 w31Var) {
    }

    private final void f0(w31 w31Var) {
    }

    private final void g0(w31 w31Var) {
    }

    private final void h0(w31 w31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(w31 w31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(w31 w31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(w31 w31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(w31 w31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(w31 w31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(w31 w31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(w31 w31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(w31 w31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(w31 w31Var) {
    }

    private final void r(float f) {
    }

    private final void r0(w31 w31Var) {
    }

    private final void s(float f) {
    }

    private final void s0(w31 w31Var) {
    }

    private final void t(float f) {
    }

    private final void t0(w31 w31Var) {
    }

    private final void u(float f) {
    }

    private final void u0(w31 w31Var) {
    }

    private final void v(float f) {
    }

    private final void v0(w31 w31Var) {
    }

    private final void w(float f) {
    }

    private final void w0(w31 w31Var) {
    }

    private final void x(float f) {
    }

    private final void x0(w31 w31Var) {
    }

    private final void y(float f) {
    }

    private final void y0(w31 w31Var) {
    }

    private final void z(float f) {
    }

    private final void z0(w31 w31Var) {
    }
}
