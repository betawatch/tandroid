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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class i00 implements m41 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m41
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

    @Override // m41
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                gc1 gc1Var = (gc1) obj;
                gc1Var.U = Math.max(0.0f, (f - gc1Var.V) - gc1Var.T);
                gc1Var.j0();
                break;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.l0();
                break;
            case 10:
                zp3 zp3Var = (zp3) obj;
                UndoView undoView = zp3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    zp3Var.z1 = Math.max(0.0f, (f - zp3Var.p4) - zp3Var.s4);
                    zp3Var.C5();
                    break;
                }
                break;
        }
    }

    @Override // m41
    public final void c(q51 q51Var) {
        bn8 bn8Var;
        switch (this.a) {
            case 16:
                if (q51Var.a == 2 && (bn8Var = ((mm8) this.b).y.u1) != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.b1 = false;
                    ewbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // m41
    public final boolean d() {
        switch (this.a) {
            case 19:
                if (((ProfileActivity) this.b).H5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // m41
    public final int e(int i) {
        int i2;
        int i3;
        t26 t26Var;
        yt8 yt8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((m40) obj).e.w1.getHeight();
            case 2:
                hy0 hy0Var = (hy0) obj;
                if (!(hy0Var.getParent() instanceof m52)) {
                    return 0;
                }
                m52 m52Var = (m52) hy0Var.getParent();
                return (int) ((m52Var.getSwipeOffsetY() + m52Var.getOffsetY()) - m52Var.getTopActionBarOffsetY());
            case 3:
                return ((uz0) obj).L.J();
            case 4:
                return 0;
            case 5:
                gc1 gc1Var = (gc1) obj;
                i2 = gc1Var.V;
                i3 = gc1Var.T;
                break;
            case 6:
                return ((uk1) obj).S.getMeasuredHeight();
            case 7:
                rx1 rx1Var = (rx1) obj;
                d00 d00Var = rx1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || rx1Var.h1 == null) ? Math.round(rx1Var.Y.getInputBubbleHeight() + an.M(16.0f) + rx1Var.C7(i5e.c) + d00Var.d()) : Math.round(d00Var.d() + an.M(59.0f));
                }
                return 0;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((x93) ((pga) obj).c).v;
            case 10:
                zp3 zp3Var = (zp3) obj;
                return zp3Var.d3 != 0 ? an.M(60.0f) + zp3Var.p4 : zp3Var.M2();
            case 11:
                z71 z71Var = (z71) obj;
                if (z71Var.getVisibility() == 0) {
                    return an.M(14.0f) + z71Var.getHeight();
                }
                return 0;
            case 12:
                return 0;
            case 13:
                i3 = ((lw6) obj).S;
                i2 = an.M(64.0f);
                break;
            case 14:
                t26Var = ((e) ((xz6) obj)).mSystemInsets;
                i3 = t26Var.d;
                i2 = an.M(72.0f);
                break;
            case 15:
                y08 y08Var = (y08) obj;
                return an.M((y08Var.P0() != 0 ? 60 : 0) + 72) + y08Var.K;
            case 16:
                if (((mm8) obj).y.b2) {
                    return 0;
                }
                return an.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((ut8) obj).i0;
                if (!photoViewer.T4) {
                    b6 b6Var = photoViewer.m0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                    }
                    yp5 yp5Var = photoViewer.p1;
                    return (yp5Var == null || !yp5Var.c()) ? r6 : (an.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) ? (int) ((photoViewer.p1.getAlpha() * photoViewer.p1.getHeight()) + r6) : r6;
                }
                hs8 hs8Var = photoViewer.Y1;
                if (hs8Var != null) {
                    r6 = hs8Var.P.l;
                    if (hs8Var.getVisibility() == 0 && ((yt8Var = photoViewer.d) == null || !yt8Var.z())) {
                        r6 = de9.v(12.0f, photoViewer.Y1.getEditTextHeight(), r6);
                    }
                }
                dr0 dr0Var = photoViewer.T0;
                if (dr0Var == null || dr0Var.getVisibility() != 0) {
                    return r6;
                }
                hs8 hs8Var2 = photoViewer.Y1;
                return (hs8Var2 == null || !hs8Var2.P.c()) ? r6 + photoViewer.T0.getHeight() : r6;
            case 18:
                return ((PremiumPreviewFragment) obj).s0.d;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.H5 == null ? profileActivity.e7 + profileActivity.d7 : ((int) (((an.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * an.M(72.0f)) * profileActivity.R.c0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * an.M(72.0f)) * profileActivity.R.c0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                a79 a79Var = profileActivity.R;
                float c0 = (a79Var == null || a79Var.O == null) ? 0.0f : a79Var.c0(14, false);
                if (c0 <= 0.0f) {
                    return M;
                }
                uya uyaVar = profileActivity.R.O;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = uyaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return an.Y1(Math.min(1.0f, c0), M, Math.max(M, r6));
            case 20:
                return ((ema) obj).r.getPaddingBottom();
            case 21:
                fdb fdbVar = (fdb) obj;
                return an.M(10.0f) + ((fdbVar.getHeight() - fdbVar.getPaddingBottom()) - fdbVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((bob) obj).u1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 24:
                i3 = ((lvb) obj).g1.getEditTextHeight();
                i2 = an.M(12.0f);
                break;
            default:
                u3e u3eVar = (u3e) obj;
                k79 k79Var = u3eVar.s0;
                if (k79Var == null || k79Var.getVisibility() != 0) {
                    return 0;
                }
                return u3eVar.s0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // m41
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
                return ((d10) this.b) != null;
            case 16:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // m41
    public final void g(q51 q51Var) {
        jo0 c;
        bn8 bn8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                u41 u41Var = q51Var.e;
                rx1 rx1Var = (rx1) obj;
                eo0 c2 = rx1Var.P.c(u41Var, null, true);
                boolean z = q51Var.l;
                px1 px1Var = rx1Var.Na;
                if (z) {
                    c = new jo0(px1Var);
                    c.e = new lo0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = an.O(0.66f);
                    float O2 = an.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = an.M(6.0f);
                    float M2 = an.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = r1g.c(px1Var);
                }
                c2.q(c);
                c2.s(an.M(q51Var.l ? 24.0f : 16.0f));
                u41Var.setCustomBackground(c2);
                break;
            case 10:
                UndoView[] undoViewArr = ((zp3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 12:
                u41 u41Var2 = q51Var.e;
                g75 g75Var = (g75) obj;
                eo0 c3 = g75Var.n1.c(u41Var2, null, true);
                c3.q(r1g.c(g75Var.K0));
                c3.s(an.M(16.0f));
                u41Var2.setCustomBackground(c3);
                break;
            case 16:
                if (q51Var.a == 2 && (bn8Var = ((mm8) obj).y.u1) != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.b1 = true;
                    ewbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // m41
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
                return ((j00) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return an.m;
            case 4:
                if (((d10) obj) == null) {
                    return an.m;
                }
                return 0;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + an.m;
                rx1 rx1Var = (rx1) obj;
                aVar = ((e) rx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) rx1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) rx1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, rx1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                zp3 zp3Var = (zp3) obj;
                aVar4 = ((e) zp3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) zp3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                np3 np3Var = zp3Var.D0;
                int measuredHeight2 = i2 + ((np3Var == null || np3Var.getVisibility() != 0) ? 0 : zp3Var.D0.getMeasuredHeight());
                cq3 cq3Var = zp3Var.O1;
                int height = measuredHeight2 + (cq3Var != null ? cq3Var.getHeight() : 0);
                oo3 oo3Var = zp3Var.I0;
                if (oo3Var != null && zp3Var.K0) {
                    i3 = (int) ((1.0f - oo3Var.getCollapsedProgress()) * an.M(81.0f));
                }
                return an.M(48.0f) + height + i3;
            case 11:
                return 0;
            case 12:
                return an.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return an.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + an.m + ((int) (((ut8) obj).i0.Z1.getAlpha() * r2.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = an.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((l65) obj).b + an.M(58.0f));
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

    private final void F(q51 q51Var) {
    }

    private final void G(q51 q51Var) {
    }

    private final void H(q51 q51Var) {
    }

    private final void I(q51 q51Var) {
    }

    private final void J(q51 q51Var) {
    }

    private final void K(q51 q51Var) {
    }

    private final void L(q51 q51Var) {
    }

    private final void M(q51 q51Var) {
    }

    private final void N(q51 q51Var) {
    }

    private final void O(q51 q51Var) {
    }

    private final void P(q51 q51Var) {
    }

    private final void Q(q51 q51Var) {
    }

    private final void R(q51 q51Var) {
    }

    private final void S(q51 q51Var) {
    }

    private final void T(q51 q51Var) {
    }

    private final void U(q51 q51Var) {
    }

    private final void V(q51 q51Var) {
    }

    private final void W(q51 q51Var) {
    }

    private final void X(q51 q51Var) {
    }

    private final void Y(q51 q51Var) {
    }

    private final void Z(q51 q51Var) {
    }

    private final void a0(q51 q51Var) {
    }

    private final void b0(q51 q51Var) {
    }

    private final void c0(q51 q51Var) {
    }

    private final void d0(q51 q51Var) {
    }

    private final void e0(q51 q51Var) {
    }

    private final void f0(q51 q51Var) {
    }

    private final void g0(q51 q51Var) {
    }

    private final void h0(q51 q51Var) {
    }

    private final void i(float f) {
    }

    private final void i0(q51 q51Var) {
    }

    private final void j(float f) {
    }

    private final void j0(q51 q51Var) {
    }

    private final void k(float f) {
    }

    private final void k0(q51 q51Var) {
    }

    private final void l(float f) {
    }

    private final void l0(q51 q51Var) {
    }

    private final void m(float f) {
    }

    private final void m0(q51 q51Var) {
    }

    private final void n(float f) {
    }

    private final void n0(q51 q51Var) {
    }

    private final void o(float f) {
    }

    private final void o0(q51 q51Var) {
    }

    private final void p(float f) {
    }

    private final void p0(q51 q51Var) {
    }

    private final void q(float f) {
    }

    private final void q0(q51 q51Var) {
    }

    private final void r(float f) {
    }

    private final void r0(q51 q51Var) {
    }

    private final void s(float f) {
    }

    private final void s0(q51 q51Var) {
    }

    private final void t(float f) {
    }

    private final void t0(q51 q51Var) {
    }

    private final void u(float f) {
    }

    private final void u0(q51 q51Var) {
    }

    private final void v(float f) {
    }

    private final void v0(q51 q51Var) {
    }

    private final void w(float f) {
    }

    private final void w0(q51 q51Var) {
    }

    private final void x(float f) {
    }

    private final void x0(q51 q51Var) {
    }

    private final void y(float f) {
    }

    private final void y0(q51 q51Var) {
    }

    private final void z(float f) {
    }

    private final void z0(q51 q51Var) {
    }
}
