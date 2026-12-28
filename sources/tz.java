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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tz implements k31 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k31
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

    @Override // k31
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                za1 za1Var = (za1) obj;
                za1Var.U = Math.max(0.0f, (f - za1Var.V) - za1Var.T);
                za1Var.j0();
                break;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.n0 = Math.max(0.0f, (f - contactsActivity.o0) - contactsActivity.m0);
                contactsActivity.l0();
                break;
            case 10:
                zm3 zm3Var = (zm3) obj;
                UndoView undoView = zm3Var.C0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    zm3Var.z1 = Math.max(0.0f, (f - zm3Var.p4) - zm3Var.s4);
                    zm3Var.C5();
                    break;
                }
                break;
        }
    }

    @Override // k31
    public final void c(n41 n41Var) {
        xe8 xe8Var;
        switch (this.a) {
            case 16:
                if (n41Var.a == 2 && (xe8Var = ((ie8) this.b).y.u1) != null) {
                    qkb qkbVar = ((hkb) xe8Var).d;
                    qkbVar.b1 = false;
                    qkbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // k31
    public final boolean d() {
        switch (this.a) {
            case 19:
                if (((ProfileActivity) this.b).H5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // k31
    public final int e(int i) {
        int i2;
        int i3;
        dx5 dx5Var;
        nl8 nl8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((x30) obj).e.w1.getHeight();
            case 2:
                hx0 hx0Var = (hx0) obj;
                if (!(hx0Var.getParent() instanceof o32)) {
                    return 0;
                }
                o32 o32Var = (o32) hx0Var.getParent();
                return (int) ((o32Var.getSwipeOffsetY() + o32Var.getOffsetY()) - o32Var.getTopActionBarOffsetY());
            case 3:
                return ((uy0) obj).L.K();
            case 4:
                return 0;
            case 5:
                za1 za1Var = (za1) obj;
                i2 = za1Var.V;
                i3 = za1Var.T;
                break;
            case 6:
                return ((jj1) obj).S.getMeasuredHeight();
            case 7:
                yv1 yv1Var = (yv1) obj;
                oz ozVar = yv1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || yv1Var.h1 == null) ? Math.round(yv1Var.Y.getInputBubbleHeight() + nm.M(16.0f) + yv1Var.C7(jwe.c) + ozVar.d()) : Math.round(ozVar.d() + nm.M(59.0f));
                }
                return 0;
            case 8:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.o0;
                i3 = contactsActivity.m0;
                break;
            case 9:
                return (int) ((b73) ((u6a) obj).c).v;
            case 10:
                zm3 zm3Var = (zm3) obj;
                return zm3Var.d3 != 0 ? nm.M(60.0f) + zm3Var.p4 : zm3Var.M2();
            case 11:
                v61 v61Var = (v61) obj;
                if (v61Var.getVisibility() == 0) {
                    return nm.M(14.0f) + v61Var.getHeight();
                }
                return 0;
            case 12:
                return 0;
            case 13:
                i3 = ((dq6) obj).S;
                i2 = nm.M(64.0f);
                break;
            case 14:
                dx5Var = ((e) ((zs6) obj)).mSystemInsets;
                i3 = dx5Var.d;
                i2 = nm.M(72.0f);
                break;
            case 15:
                st7 st7Var = (st7) obj;
                return nm.M((st7Var.P0() != 0 ? 60 : 0) + 72) + st7Var.K;
            case 16:
                if (((ie8) obj).y.b2) {
                    return 0;
                }
                return nm.M(64.0f);
            case 17:
                PhotoViewer photoViewer = ((jl8) obj).i0;
                if (!photoViewer.T4) {
                    a6 a6Var = photoViewer.m0;
                    if (a6Var != null && a6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.m0.getAlpha() * photoViewer.m0.getHeight()) + 0.0f);
                    }
                    kk5 kk5Var = photoViewer.p1;
                    return (kk5Var == null || !kk5Var.c()) ? r6 : (nm.S1() || photoViewer.i0.getMeasuredHeight() > photoViewer.i0.getMeasuredWidth()) ? (int) ((photoViewer.p1.getAlpha() * photoViewer.p1.getHeight()) + r6) : r6;
                }
                yj8 yj8Var = photoViewer.Y1;
                if (yj8Var != null) {
                    r6 = yj8Var.P.l;
                    if (yj8Var.getVisibility() == 0 && ((nl8Var = photoViewer.d) == null || !nl8Var.z())) {
                        r6 = g59.v(12.0f, photoViewer.Y1.getEditTextHeight(), r6);
                    }
                }
                fq0 fq0Var = photoViewer.T0;
                if (fq0Var == null || fq0Var.getVisibility() != 0) {
                    return r6;
                }
                yj8 yj8Var2 = photoViewer.Y1;
                return (yj8Var2 == null || !yj8Var2.P.c()) ? r6 + photoViewer.T0.getHeight() : r6;
            case 18:
                return ((PremiumPreviewFragment) obj).s0.d;
            case 19:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.H5 == null ? profileActivity.e7 + profileActivity.d7 : ((int) (((nm.M(52.0f) - profileActivity.H5.getTranslationY()) - (((1.0f - profileActivity.I5[1].getAlpha()) * nm.M(72.0f)) * profileActivity.R.d0(9, false))) - (((1.0f - profileActivity.I5[0].getAlpha()) * nm.M(72.0f)) * profileActivity.R.d0(8, true)))) + profileActivity.e7 + profileActivity.d7;
                my8 my8Var = profileActivity.R;
                float d0 = (my8Var == null || my8Var.O == null) ? 0.0f : my8Var.d0(14, false);
                if (d0 <= 0.0f) {
                    return M;
                }
                loa loaVar = profileActivity.R.O;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = loaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return nm.Y1(Math.min(1.0f, d0), M, Math.max(M, r6));
            case 20:
                return ((cca) obj).r.getPaddingBottom();
            case 21:
                b2b b2bVar = (b2b) obj;
                return nm.M(10.0f) + ((b2bVar.getHeight() - b2bVar.getPaddingBottom()) - b2bVar.K.getTop());
            case 22:
                return 0;
            case 23:
                FrameLayout frameLayout2 = ((tcb) obj).u1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 24:
                i3 = ((xjb) obj).g1.getEditTextHeight();
                i2 = nm.M(12.0f);
                break;
            default:
                uue uueVar = (uue) obj;
                am8 am8Var = uueVar.s0;
                if (am8Var == null || am8Var.getVisibility() != 0) {
                    return 0;
                }
                return uueVar.s0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // k31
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
                return ((o00) this.b) != null;
            case 16:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // k31
    public final void g(n41 n41Var) {
        nn0 c;
        xe8 xe8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                s31 s31Var = n41Var.e;
                yv1 yv1Var = (yv1) obj;
                in0 c2 = yv1Var.P.c(s31Var, null, true);
                boolean z = n41Var.l;
                wv1 wv1Var = yv1Var.Na;
                if (z) {
                    c = new nn0(wv1Var);
                    c.e = new pn0((byte) 27);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = nm.O(0.66f);
                    float O2 = nm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = nm.M(6.0f);
                    float M2 = nm.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = ksg.c(wv1Var);
                }
                c2.q(c);
                c2.s(nm.M(n41Var.l ? 24.0f : 16.0f));
                s31Var.setCustomBackground(c2);
                break;
            case 10:
                UndoView[] undoViewArr = ((zm3) obj).C0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 12:
                s31 s31Var2 = n41Var.e;
                f35 f35Var = (f35) obj;
                in0 c3 = f35Var.n1.c(s31Var2, null, true);
                c3.q(ksg.c(f35Var.K0));
                c3.s(nm.M(16.0f));
                s31Var2.setCustomBackground(c3);
                break;
            case 16:
                if (n41Var.a == 2 && (xe8Var = ((ie8) obj).y.u1) != null) {
                    qkb qkbVar = ((hkb) xe8Var).d;
                    qkbVar.b1 = true;
                    qkbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // k31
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
                return ((uz) obj).w.W.c;
            case 1:
            case 2:
                return 0;
            case 3:
                return nm.m;
            case 4:
                if (((o00) obj) == null) {
                    return nm.m;
                }
                return 0;
            case 5:
            case 6:
                return 0;
            case 7:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + nm.m;
                yv1 yv1Var = (yv1) obj;
                aVar = ((e) yv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) yv1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) yv1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, yv1Var.Z9);
                break;
            case 8:
            case 9:
                return 0;
            case 10:
                zm3 zm3Var = (zm3) obj;
                aVar4 = ((e) zm3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) zm3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                nm3 nm3Var = zm3Var.D0;
                int measuredHeight2 = i2 + ((nm3Var == null || nm3Var.getVisibility() != 0) ? 0 : zm3Var.D0.getMeasuredHeight());
                cn3 cn3Var = zm3Var.O1;
                int height = measuredHeight2 + (cn3Var != null ? cn3Var.getHeight() : 0);
                ql3 ql3Var = zm3Var.I0;
                if (ql3Var != null && zm3Var.K0) {
                    i3 = (int) ((1.0f - ql3Var.getCollapsedProgress()) * nm.M(81.0f));
                }
                return nm.M(48.0f) + height + i3;
            case 11:
                return 0;
            case 12:
                return nm.m;
            case 13:
            case 14:
            case 15:
                return 0;
            case 16:
                return nm.M(58.0f);
            case 17:
                return a.getCurrentActionBarHeight() + nm.m + ((int) (((jl8) obj).i0.Z1.getAlpha() * r2.Z1.getEditTextHeight()));
            case 18:
                return 0;
            case 19:
                max2 = nm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 20:
            case 21:
                return 0;
            case 22:
                return (int) (((k25) obj).b + nm.M(58.0f));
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

    private final void F(n41 n41Var) {
    }

    private final void G(n41 n41Var) {
    }

    private final void H(n41 n41Var) {
    }

    private final void I(n41 n41Var) {
    }

    private final void J(n41 n41Var) {
    }

    private final void K(n41 n41Var) {
    }

    private final void L(n41 n41Var) {
    }

    private final void M(n41 n41Var) {
    }

    private final void N(n41 n41Var) {
    }

    private final void O(n41 n41Var) {
    }

    private final void P(n41 n41Var) {
    }

    private final void Q(n41 n41Var) {
    }

    private final void R(n41 n41Var) {
    }

    private final void S(n41 n41Var) {
    }

    private final void T(n41 n41Var) {
    }

    private final void U(n41 n41Var) {
    }

    private final void V(n41 n41Var) {
    }

    private final void W(n41 n41Var) {
    }

    private final void X(n41 n41Var) {
    }

    private final void Y(n41 n41Var) {
    }

    private final void Z(n41 n41Var) {
    }

    private final void a0(n41 n41Var) {
    }

    private final void b0(n41 n41Var) {
    }

    private final void c0(n41 n41Var) {
    }

    private final void d0(n41 n41Var) {
    }

    private final void e0(n41 n41Var) {
    }

    private final void f0(n41 n41Var) {
    }

    private final void g0(n41 n41Var) {
    }

    private final void h0(n41 n41Var) {
    }

    private final void i(float f) {
    }

    private final void i0(n41 n41Var) {
    }

    private final void j(float f) {
    }

    private final void j0(n41 n41Var) {
    }

    private final void k(float f) {
    }

    private final void k0(n41 n41Var) {
    }

    private final void l(float f) {
    }

    private final void l0(n41 n41Var) {
    }

    private final void m(float f) {
    }

    private final void m0(n41 n41Var) {
    }

    private final void n(float f) {
    }

    private final void n0(n41 n41Var) {
    }

    private final void o(float f) {
    }

    private final void o0(n41 n41Var) {
    }

    private final void p(float f) {
    }

    private final void p0(n41 n41Var) {
    }

    private final void q(float f) {
    }

    private final void q0(n41 n41Var) {
    }

    private final void r(float f) {
    }

    private final void r0(n41 n41Var) {
    }

    private final void s(float f) {
    }

    private final void s0(n41 n41Var) {
    }

    private final void t(float f) {
    }

    private final void t0(n41 n41Var) {
    }

    private final void u(float f) {
    }

    private final void u0(n41 n41Var) {
    }

    private final void v(float f) {
    }

    private final void v0(n41 n41Var) {
    }

    private final void w(float f) {
    }

    private final void w0(n41 n41Var) {
    }

    private final void x(float f) {
    }

    private final void x0(n41 n41Var) {
    }

    private final void y(float f) {
    }

    private final void y0(n41 n41Var) {
    }

    private final void z(float f) {
    }

    private final void z0(n41 n41Var) {
    }
}
