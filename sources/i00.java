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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i00 implements l41 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l41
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

    @Override // l41
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                fc1 fc1Var = (fc1) obj;
                fc1Var.U = Math.max(0.0f, (f - fc1Var.V) - fc1Var.T);
                fc1Var.j0();
                break;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.l0();
                break;
            case 10:
                yp3 yp3Var = (yp3) obj;
                UndoView undoView = yp3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    yp3Var.z1 = Math.max(0.0f, (f - yp3Var.p4) - yp3Var.s4);
                    yp3Var.C5();
                    break;
                }
                break;
        }
    }

    @Override // l41
    public final void c(p51 p51Var) {
        bm8 bm8Var;
        switch (this.a) {
            case 16:
                if (p51Var.a == 2 && (bm8Var = ((ml8) this.b).y.u1) != null) {
                    gvb gvbVar = ((xub) bm8Var).d;
                    gvbVar.b1 = false;
                    gvbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // l41
    public final boolean d() {
        switch (this.a) {
            case 19:
                if (((ProfileActivity) this.b).H5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // l41
    public final int e(int i) {
        int i2;
        int i3;
        r26 r26Var;
        ys8 ys8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((m40) obj).e.w1.getHeight();
            case 2:
                hy0 hy0Var = (hy0) obj;
                if (!(hy0Var.getParent() instanceof l52)) {
                    return 0;
                }
                l52 l52Var = (l52) hy0Var.getParent();
                return (int) ((l52Var.getSwipeOffsetY() + l52Var.getOffsetY()) - l52Var.getTopActionBarOffsetY());
            case 3:
                return ((uz0) obj).L.J();
            case 4:
                return 0;
            case 5:
                fc1 fc1Var = (fc1) obj;
                i2 = fc1Var.V;
                i3 = fc1Var.T;
                break;
            case 6:
                return ((tk1) obj).S.getMeasuredHeight();
            case 7:
                qx1 qx1Var = (qx1) obj;
                d00 d00Var = qx1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || qx1Var.h1 == null) ? Math.round(qx1Var.Y.getInputBubbleHeight() + an.M(16.0f) + qx1Var.C7(v3e.c) + d00Var.d()) : Math.round(d00Var.d() + an.M(59.0f));
                }
                return 0;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((w93) ((qfa) obj).c).v;
            case 10:
                yp3 yp3Var = (yp3) obj;
                return yp3Var.d3 != 0 ? an.M(60.0f) + yp3Var.p4 : yp3Var.M2();
            case 11:
                y71 y71Var = (y71) obj;
                if (y71Var.getVisibility() == 0) {
                    return an.M(14.0f) + y71Var.getHeight();
                }
                return 0;
            case 12:
                return 0;
            case 13:
                i3 = ((jw6) obj).S;
                i2 = an.M(64.0f);
                break;
            case 14:
                r26Var = ((e) ((jz6) obj)).mSystemInsets;
                i3 = r26Var.d;
                i2 = an.M(72.0f);
                break;
            case 15:
                k08 k08Var = (k08) obj;
                return an.M((k08Var.P0() != 0 ? 60 : 0) + 72) + k08Var.K;
            case 16:
                if (((ml8) obj).y.b2) {
                    return 0;
                }
                return an.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((us8) obj).i0;
                if (!photoViewer.T4) {
                    b6 b6Var = photoViewer.m0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                    }
                    wp5 wp5Var = photoViewer.p1;
                    return (wp5Var == null || !wp5Var.c()) ? r6 : (an.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) ? (int) ((photoViewer.p1.getAlpha() * photoViewer.p1.getHeight()) + r6) : r6;
                }
                hr8 hr8Var = photoViewer.Y1;
                if (hr8Var != null) {
                    r6 = hr8Var.P.l;
                    if (hr8Var.getVisibility() == 0 && ((ys8Var = photoViewer.d) == null || !ys8Var.z())) {
                        r6 = dd9.v(12.0f, photoViewer.Y1.getEditTextHeight(), r6);
                    }
                }
                dr0 dr0Var = photoViewer.T0;
                if (dr0Var == null || dr0Var.getVisibility() != 0) {
                    return r6;
                }
                hr8 hr8Var2 = photoViewer.Y1;
                return (hr8Var2 == null || !hr8Var2.P.c()) ? r6 + photoViewer.T0.getHeight() : r6;
            case 18:
                return ((PremiumPreviewFragment) obj).s0.d;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.H5 == null ? profileActivity.e7 + profileActivity.d7 : ((int) (((an.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * an.M(72.0f)) * profileActivity.R.c0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * an.M(72.0f)) * profileActivity.R.c0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                b69 b69Var = profileActivity.R;
                float c0 = (b69Var == null || b69Var.O == null) ? 0.0f : b69Var.c0(14, false);
                if (c0 <= 0.0f) {
                    return M;
                }
                vxa vxaVar = profileActivity.R.O;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = vxaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return an.Y1(Math.min(1.0f, c0), M, Math.max(M, r6));
            case 20:
                return ((ela) obj).r.getPaddingBottom();
            case 21:
                gcb gcbVar = (gcb) obj;
                return an.M(10.0f) + ((gcbVar.getHeight() - gcbVar.getPaddingBottom()) - gcbVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((cnb) obj).u1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 24:
                i3 = ((nub) obj).g1.getEditTextHeight();
                i2 = an.M(12.0f);
                break;
            default:
                h2e h2eVar = (h2e) obj;
                l69 l69Var = h2eVar.s0;
                if (l69Var == null || l69Var.getVisibility() != 0) {
                    return 0;
                }
                return h2eVar.s0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // l41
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

    @Override // l41
    public final void g(p51 p51Var) {
        jo0 c;
        bm8 bm8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                t41 t41Var = p51Var.e;
                qx1 qx1Var = (qx1) obj;
                eo0 c2 = qx1Var.P.c(t41Var, null, true);
                boolean z = p51Var.l;
                ox1 ox1Var = qx1Var.Na;
                if (z) {
                    c = new jo0(ox1Var);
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
                    c = d0g.c(ox1Var);
                }
                c2.q(c);
                c2.s(an.M(p51Var.l ? 24.0f : 16.0f));
                t41Var.setCustomBackground(c2);
                break;
            case 10:
                UndoView[] undoViewArr = ((yp3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 12:
                t41 t41Var2 = p51Var.e;
                f75 f75Var = (f75) obj;
                eo0 c3 = f75Var.n1.c(t41Var2, null, true);
                c3.q(d0g.c(f75Var.K0));
                c3.s(an.M(16.0f));
                t41Var2.setCustomBackground(c3);
                break;
            case 16:
                if (p51Var.a == 2 && (bm8Var = ((ml8) obj).y.u1) != null) {
                    gvb gvbVar = ((xub) bm8Var).d;
                    gvbVar.b1 = true;
                    gvbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // l41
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
                qx1 qx1Var = (qx1) obj;
                aVar = ((e) qx1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) qx1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) qx1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, qx1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                yp3 yp3Var = (yp3) obj;
                aVar4 = ((e) yp3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) yp3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                mp3 mp3Var = yp3Var.D0;
                int measuredHeight2 = i2 + ((mp3Var == null || mp3Var.getVisibility() != 0) ? 0 : yp3Var.D0.getMeasuredHeight());
                bq3 bq3Var = yp3Var.O1;
                int height = measuredHeight2 + (bq3Var != null ? bq3Var.getHeight() : 0);
                no3 no3Var = yp3Var.I0;
                if (no3Var != null && yp3Var.K0) {
                    i3 = (int) ((1.0f - no3Var.getCollapsedProgress()) * an.M(81.0f));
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
                return a.getCurrentActionBarHeight() + an.m + ((int) (((us8) obj).i0.Z1.getAlpha() * r2.Z1.getEditTextHeight()));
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
                return (int) (((k65) obj).b + an.M(58.0f));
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

    private final void F(p51 p51Var) {
    }

    private final void G(p51 p51Var) {
    }

    private final void H(p51 p51Var) {
    }

    private final void I(p51 p51Var) {
    }

    private final void J(p51 p51Var) {
    }

    private final void K(p51 p51Var) {
    }

    private final void L(p51 p51Var) {
    }

    private final void M(p51 p51Var) {
    }

    private final void N(p51 p51Var) {
    }

    private final void O(p51 p51Var) {
    }

    private final void P(p51 p51Var) {
    }

    private final void Q(p51 p51Var) {
    }

    private final void R(p51 p51Var) {
    }

    private final void S(p51 p51Var) {
    }

    private final void T(p51 p51Var) {
    }

    private final void U(p51 p51Var) {
    }

    private final void V(p51 p51Var) {
    }

    private final void W(p51 p51Var) {
    }

    private final void X(p51 p51Var) {
    }

    private final void Y(p51 p51Var) {
    }

    private final void Z(p51 p51Var) {
    }

    private final void a0(p51 p51Var) {
    }

    private final void b0(p51 p51Var) {
    }

    private final void c0(p51 p51Var) {
    }

    private final void d0(p51 p51Var) {
    }

    private final void e0(p51 p51Var) {
    }

    private final void f0(p51 p51Var) {
    }

    private final void g0(p51 p51Var) {
    }

    private final void h0(p51 p51Var) {
    }

    private final void i(float f) {
    }

    private final void i0(p51 p51Var) {
    }

    private final void j(float f) {
    }

    private final void j0(p51 p51Var) {
    }

    private final void k(float f) {
    }

    private final void k0(p51 p51Var) {
    }

    private final void l(float f) {
    }

    private final void l0(p51 p51Var) {
    }

    private final void m(float f) {
    }

    private final void m0(p51 p51Var) {
    }

    private final void n(float f) {
    }

    private final void n0(p51 p51Var) {
    }

    private final void o(float f) {
    }

    private final void o0(p51 p51Var) {
    }

    private final void p(float f) {
    }

    private final void p0(p51 p51Var) {
    }

    private final void q(float f) {
    }

    private final void q0(p51 p51Var) {
    }

    private final void r(float f) {
    }

    private final void r0(p51 p51Var) {
    }

    private final void s(float f) {
    }

    private final void s0(p51 p51Var) {
    }

    private final void t(float f) {
    }

    private final void t0(p51 p51Var) {
    }

    private final void u(float f) {
    }

    private final void u0(p51 p51Var) {
    }

    private final void v(float f) {
    }

    private final void v0(p51 p51Var) {
    }

    private final void w(float f) {
    }

    private final void w0(p51 p51Var) {
    }

    private final void x(float f) {
    }

    private final void x0(p51 p51Var) {
    }

    private final void y(float f) {
    }

    private final void y0(p51 p51Var) {
    }

    private final void z(float f) {
    }

    private final void z0(p51 p51Var) {
    }
}
