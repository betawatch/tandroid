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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class fy implements d21 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fy(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d21
    public final boolean a() {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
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
            default:
                return true;
            case 6:
                return false;
        }
    }

    @Override // d21
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                w91 w91Var = (w91) obj;
                w91Var.R = Math.max(0.0f, (f - w91Var.S) - w91Var.Q);
                w91Var.b0();
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.e0();
                break;
            case 9:
                yk3 yk3Var = (yk3) obj;
                UndoView undoView = yk3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    yk3Var.w1 = Math.max(0.0f, (f - yk3Var.m4) - yk3Var.p4);
                    yk3Var.u5();
                    break;
                }
                break;
        }
    }

    @Override // d21
    public final void c(h31 h31Var) {
        ta8 ta8Var;
        switch (this.a) {
            case 14:
                if (h31Var.a == 2 && (ta8Var = ((da8) this.b).y.G1) != null) {
                    ohb ohbVar = ((fhb) ta8Var).d;
                    ohbVar.Y0 = false;
                    ohbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // d21
    public final boolean d() {
        switch (this.a) {
            case 17:
                if (((ProfileActivity) this.b).y5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // d21
    public final int e(int i) {
        int i2;
        int i3;
        kt5 kt5Var;
        rh8 rh8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((g20) obj).e.t1.getHeight();
            case 2:
                cw0 cw0Var = (cw0) obj;
                if (!(cw0Var.getParent() instanceof d32)) {
                    return 0;
                }
                d32 d32Var = (d32) cw0Var.getParent();
                return (int) ((d32Var.getSwipeOffsetY() + d32Var.getOffsetY()) - d32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                w91 w91Var = (w91) obj;
                i2 = w91Var.S;
                i3 = w91Var.Q;
                break;
            case 5:
                return ((ki1) obj).P.getMeasuredHeight();
            case 6:
                ov1 ov1Var = (ov1) obj;
                ay ayVar = ov1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || ov1Var.d1 == null) ? Math.round(ov1Var.U.getInputBubbleHeight() + gl.M(16.0f) + ov1Var.t7(m6c.c) + ayVar.d()) : Math.round(ayVar.d() + gl.M(62.0f));
                }
                return 0;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((k63) ((rt) obj).c).v;
            case 9:
                yk3 yk3Var = (yk3) obj;
                return yk3Var.a3 != 0 ? gl.M(60.0f) + yk3Var.m4 : yk3Var.F2();
            case 10:
                return 0;
            case 11:
                i3 = ((lm6) obj).P;
                i2 = gl.M(64.0f);
                break;
            case 12:
                kt5Var = ((e) ((jp6) obj)).mSystemInsets;
                i3 = kt5Var.d;
                i2 = gl.M(72.0f);
                break;
            case 13:
                hq7 hq7Var = (hq7) obj;
                return gl.M((hq7Var.E0() ? 60 : 0) + 72) + hq7Var.G;
            case 14:
                if (((da8) obj).y.n2) {
                    return 0;
                }
                return gl.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((nh8) obj).u0;
                if (!photoViewer.Q4) {
                    b6 b6Var = photoViewer.j0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                    }
                    vg5 vg5Var = photoViewer.m1;
                    return (vg5Var == null || !vg5Var.c()) ? r6 : (gl.P1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) ? (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + r6) : r6;
                }
                bg8 bg8Var = photoViewer.V1;
                if (bg8Var != null) {
                    r6 = bg8Var.M.l;
                    if (bg8Var.getVisibility() == 0 && ((rh8Var = photoViewer.d) == null || !rh8Var.z())) {
                        r6 = nm9.v(12.0f, photoViewer.V1.getEditTextHeight(), r6);
                    }
                }
                uo0 uo0Var = photoViewer.Q0;
                if (uo0Var == null || uo0Var.getVisibility() != 0) {
                    return r6;
                }
                bg8 bg8Var2 = photoViewer.V1;
                return (bg8Var2 == null || !bg8Var2.M.c()) ? r6 + photoViewer.Q0.getHeight() : r6;
            case 16:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.y5 == null ? profileActivity.P6 + profileActivity.O6 : ((int) (((gl.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * gl.M(72.0f)) * profileActivity.O.b0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * gl.M(72.0f)) * profileActivity.O.b0(8, true)))) + profileActivity.P6 + profileActivity.O6;
                zv8 zv8Var = profileActivity.O;
                float b0 = (zv8Var == null || zv8Var.b0 == null) ? 0.0f : zv8Var.b0(14, false);
                if (b0 <= 0.0f) {
                    return M;
                }
                cla claVar = profileActivity.O.b0;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = claVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return gl.V1(Math.min(1.0f, b0), M, Math.max(M, r6));
            case 18:
                return ((v8a) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((u9b) obj).r1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 21:
                i3 = ((vgb) obj).d1.getEditTextHeight();
                i2 = gl.M(12.0f);
                break;
            default:
                y4c y4cVar = (y4c) obj;
                bw8 bw8Var = y4cVar.p0;
                if (bw8Var == null || bw8Var.getVisibility() != 0) {
                    return 0;
                }
                return y4cVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // d21
    public final boolean f(int i) {
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            default:
                return false;
            case 3:
                return ((az) this.b) != null;
            case 14:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // d21
    public final void g(h31 h31Var) {
        zl0 c;
        ta8 ta8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                l21 l21Var = h31Var.e;
                ov1 ov1Var = (ov1) obj;
                ul0 c2 = ov1Var.L.c(l21Var, null, true);
                boolean z = h31Var.l;
                mv1 mv1Var = ov1Var.Da;
                if (z) {
                    c = new zl0(mv1Var);
                    c.e = new cn0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = gl.O(0.66f);
                    float O2 = gl.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = gl.M(6.0f);
                    float M2 = gl.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = izd.c(mv1Var);
                }
                c2.q(c);
                c2.s(gl.M(h31Var.l ? 24.0f : 16.0f));
                l21Var.setCustomBackground(c2);
                break;
            case 9:
                UndoView[] undoViewArr = ((yk3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 10:
                l21 l21Var2 = h31Var.e;
                vy4 vy4Var = (vy4) obj;
                ul0 c3 = vy4Var.k1.c(l21Var2, null, true);
                c3.q(izd.c(vy4Var.H0));
                c3.s(gl.M(16.0f));
                l21Var2.setCustomBackground(c3);
                break;
            case 14:
                if (h31Var.a == 2 && (ta8Var = ((da8) obj).y.G1) != null) {
                    ohb ohbVar = ((fhb) ta8Var).d;
                    ohbVar.Y0 = true;
                    ohbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // d21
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
                return ((gy) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((az) obj) == null) {
                    return gl.m;
                }
                return 0;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + gl.m;
                ov1 ov1Var = (ov1) obj;
                aVar = ((e) ov1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) ov1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) ov1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, ov1Var.S9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                yk3 yk3Var = (yk3) obj;
                aVar4 = ((e) yk3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) yk3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                mk3 mk3Var = yk3Var.A0;
                int measuredHeight2 = i2 + ((mk3Var == null || mk3Var.getVisibility() != 0) ? 0 : yk3Var.A0.getMeasuredHeight());
                bl3 bl3Var = yk3Var.L1;
                int height = measuredHeight2 + (bl3Var != null ? bl3Var.getHeight() : 0);
                nj3 nj3Var = yk3Var.F0;
                if (nj3Var != null && yk3Var.H0) {
                    i3 = (int) ((1.0f - nj3Var.getCollapsedProgress()) * gl.M(81.0f));
                }
                return gl.M(48.0f) + height + i3;
            case 10:
                return gl.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return gl.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + gl.m + ((int) (((nh8) obj).u0.W1.getAlpha() * r2.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = gl.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((f7b) obj).a + gl.M(58.0f));
            case 20:
            case 21:
            default:
                return 0;
        }
        return max + max2;
    }

    private final void A(float f) {
    }

    private final void B(float f) {
    }

    private final void C(h31 h31Var) {
    }

    private final void D(h31 h31Var) {
    }

    private final void E(h31 h31Var) {
    }

    private final void F(h31 h31Var) {
    }

    private final void G(h31 h31Var) {
    }

    private final void H(h31 h31Var) {
    }

    private final void I(h31 h31Var) {
    }

    private final void J(h31 h31Var) {
    }

    private final void K(h31 h31Var) {
    }

    private final void L(h31 h31Var) {
    }

    private final void M(h31 h31Var) {
    }

    private final void N(h31 h31Var) {
    }

    private final void O(h31 h31Var) {
    }

    private final void P(h31 h31Var) {
    }

    private final void Q(h31 h31Var) {
    }

    private final void R(h31 h31Var) {
    }

    private final void S(h31 h31Var) {
    }

    private final void T(h31 h31Var) {
    }

    private final void U(h31 h31Var) {
    }

    private final void V(h31 h31Var) {
    }

    private final void W(h31 h31Var) {
    }

    private final void X(h31 h31Var) {
    }

    private final void Y(h31 h31Var) {
    }

    private final void Z(h31 h31Var) {
    }

    private final void a0(h31 h31Var) {
    }

    private final void b0(h31 h31Var) {
    }

    private final void c0(h31 h31Var) {
    }

    private final void d0(h31 h31Var) {
    }

    private final void e0(h31 h31Var) {
    }

    private final void f0(h31 h31Var) {
    }

    private final void g0(h31 h31Var) {
    }

    private final void h0(h31 h31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(h31 h31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(h31 h31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(h31 h31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(h31 h31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(h31 h31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(h31 h31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(h31 h31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(h31 h31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(h31 h31Var) {
    }

    private final void r(float f) {
    }

    private final void s(float f) {
    }

    private final void t(float f) {
    }

    private final void u(float f) {
    }

    private final void v(float f) {
    }

    private final void w(float f) {
    }

    private final void x(float f) {
    }

    private final void y(float f) {
    }

    private final void z(float f) {
    }
}
