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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sy implements p21 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sy(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // p21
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

    @Override // p21
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ia1 ia1Var = (ia1) obj;
                ia1Var.R = Math.max(0.0f, (f - ia1Var.S) - ia1Var.Q);
                ia1Var.b0();
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.e0();
                break;
            case 9:
                rl3 rl3Var = (rl3) obj;
                UndoView undoView = rl3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    rl3Var.w1 = Math.max(0.0f, (f - rl3Var.m4) - rl3Var.p4);
                    rl3Var.u5();
                    break;
                }
                break;
        }
    }

    @Override // p21
    public final void c(t31 t31Var) {
        jb8 jb8Var;
        switch (this.a) {
            case 14:
                if (t31Var.a == 2 && (jb8Var = ((ta8) this.b).y.K1) != null) {
                    hib hibVar = ((yhb) jb8Var).d;
                    hibVar.Y0 = false;
                    hibVar.U();
                    break;
                }
                break;
        }
    }

    @Override // p21
    public final boolean d() {
        switch (this.a) {
            case 17:
                if (((ProfileActivity) this.b).y5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // p21
    public final int e(int i) {
        int i2;
        int i3;
        fu5 fu5Var;
        hi8 hi8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((t20) obj).e.t1.getHeight();
            case 2:
                ow0 ow0Var = (ow0) obj;
                if (!(ow0Var.getParent() instanceof q32)) {
                    return 0;
                }
                q32 q32Var = (q32) ow0Var.getParent();
                return (int) ((q32Var.getSwipeOffsetY() + q32Var.getOffsetY()) - q32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                ia1 ia1Var = (ia1) obj;
                i2 = ia1Var.S;
                i3 = ia1Var.Q;
                break;
            case 5:
                return ((xi1) obj).P.getMeasuredHeight();
            case 6:
                bw1 bw1Var = (bw1) obj;
                oy oyVar = bw1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || bw1Var.d1 == null) ? Math.round(bw1Var.U.getInputBubbleHeight() + ol.M(16.0f) + bw1Var.t7(f7c.c) + oyVar.d()) : Math.round(oyVar.d() + ol.M(62.0f));
                }
                return 0;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((d73) ((eu) obj).c).v;
            case 9:
                rl3 rl3Var = (rl3) obj;
                return rl3Var.a3 != 0 ? ol.M(60.0f) + rl3Var.m4 : rl3Var.F2();
            case 10:
                return 0;
            case 11:
                i3 = ((fn6) obj).P;
                i2 = ol.M(64.0f);
                break;
            case 12:
                fu5Var = ((e) ((dq6) obj)).mSystemInsets;
                i3 = fu5Var.d;
                i2 = ol.M(72.0f);
                break;
            case 13:
                xq7 xq7Var = (xq7) obj;
                return ol.M((xq7Var.G0() ? 60 : 0) + 72) + xq7Var.H;
            case 14:
                if (((ta8) obj).y.r2) {
                    return 0;
                }
                return ol.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((di8) obj).y0;
                if (!photoViewer.Q4) {
                    b6 b6Var = photoViewer.j0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                    }
                    qh5 qh5Var = photoViewer.m1;
                    return (qh5Var == null || !qh5Var.c()) ? r6 : (ol.P1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) ? (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + r6) : r6;
                }
                rg8 rg8Var = photoViewer.V1;
                if (rg8Var != null) {
                    r6 = rg8Var.M.l;
                    if (rg8Var.getVisibility() == 0 && ((hi8Var = photoViewer.d) == null || !hi8Var.z())) {
                        r6 = dn9.w(12.0f, photoViewer.V1.getEditTextHeight(), r6);
                    }
                }
                gp0 gp0Var = photoViewer.Q0;
                if (gp0Var == null || gp0Var.getVisibility() != 0) {
                    return r6;
                }
                rg8 rg8Var2 = photoViewer.V1;
                return (rg8Var2 == null || !rg8Var2.M.c()) ? r6 + photoViewer.Q0.getHeight() : r6;
            case 16:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.y5 == null ? profileActivity.P6 + profileActivity.O6 : ((int) (((ol.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * ol.M(72.0f)) * profileActivity.O.b0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * ol.M(72.0f)) * profileActivity.O.b0(8, true)))) + profileActivity.P6 + profileActivity.O6;
                qw8 qw8Var = profileActivity.O;
                float b0 = (qw8Var == null || qw8Var.b0 == null) ? 0.0f : qw8Var.b0(14, false);
                if (b0 <= 0.0f) {
                    return M;
                }
                rla rlaVar = profileActivity.O.b0;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = rlaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return ol.V1(Math.min(1.0f, b0), M, Math.max(M, r6));
            case 18:
                return ((k9a) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((nab) obj).r1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 21:
                i3 = ((ohb) obj).d1.getEditTextHeight();
                i2 = ol.M(12.0f);
                break;
            default:
                r5c r5cVar = (r5c) obj;
                sw8 sw8Var = r5cVar.p0;
                if (sw8Var == null || sw8Var.getVisibility() != 0) {
                    return 0;
                }
                return r5cVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // p21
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
                return ((nz) this.b) != null;
            case 14:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // p21
    public final void g(t31 t31Var) {
        lm0 c;
        jb8 jb8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                x21 x21Var = t31Var.e;
                bw1 bw1Var = (bw1) obj;
                gm0 c2 = bw1Var.L.c(x21Var, null, true);
                boolean z = t31Var.l;
                zv1 zv1Var = bw1Var.Da;
                if (z) {
                    c = new lm0(zv1Var);
                    c.e = new on0((byte) 25);
                    c.f(536870911, 536870911);
                    c.e(536870911, 536870911);
                    float O = ol.O(0.66f);
                    float O2 = ol.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.d(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = ol.M(6.0f);
                    float M2 = ol.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = i0e.c(zv1Var);
                }
                c2.q(c);
                c2.s(ol.M(t31Var.l ? 24.0f : 16.0f));
                x21Var.setCustomBackground(c2);
                break;
            case 9:
                UndoView[] undoViewArr = ((rl3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 10:
                x21 x21Var2 = t31Var.e;
                qz4 qz4Var = (qz4) obj;
                gm0 c3 = qz4Var.k1.c(x21Var2, null, true);
                c3.q(i0e.c(qz4Var.H0));
                c3.s(ol.M(16.0f));
                x21Var2.setCustomBackground(c3);
                break;
            case 14:
                if (t31Var.a == 2 && (jb8Var = ((ta8) obj).y.K1) != null) {
                    hib hibVar = ((yhb) jb8Var).d;
                    hibVar.Y0 = true;
                    hibVar.U();
                    break;
                }
                break;
        }
    }

    @Override // p21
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
                return ((ty) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((nz) obj) == null) {
                    return ol.m;
                }
                return 0;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + ol.m;
                bw1 bw1Var = (bw1) obj;
                aVar = ((e) bw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) bw1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) bw1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, bw1Var.S9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                rl3 rl3Var = (rl3) obj;
                aVar4 = ((e) rl3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) rl3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                fl3 fl3Var = rl3Var.A0;
                int measuredHeight2 = i2 + ((fl3Var == null || fl3Var.getVisibility() != 0) ? 0 : rl3Var.A0.getMeasuredHeight());
                ul3 ul3Var = rl3Var.L1;
                int height = measuredHeight2 + (ul3Var != null ? ul3Var.getHeight() : 0);
                gk3 gk3Var = rl3Var.F0;
                if (gk3Var != null && rl3Var.H0) {
                    i3 = (int) ((1.0f - gk3Var.getCollapsedProgress()) * ol.M(81.0f));
                }
                return ol.M(48.0f) + height + i3;
            case 10:
                return ol.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return ol.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + ol.m + ((int) (((di8) obj).y0.W1.getAlpha() * r2.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = ol.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((y7b) obj).a + ol.M(58.0f));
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

    private final void C(t31 t31Var) {
    }

    private final void D(t31 t31Var) {
    }

    private final void E(t31 t31Var) {
    }

    private final void F(t31 t31Var) {
    }

    private final void G(t31 t31Var) {
    }

    private final void H(t31 t31Var) {
    }

    private final void I(t31 t31Var) {
    }

    private final void J(t31 t31Var) {
    }

    private final void K(t31 t31Var) {
    }

    private final void L(t31 t31Var) {
    }

    private final void M(t31 t31Var) {
    }

    private final void N(t31 t31Var) {
    }

    private final void O(t31 t31Var) {
    }

    private final void P(t31 t31Var) {
    }

    private final void Q(t31 t31Var) {
    }

    private final void R(t31 t31Var) {
    }

    private final void S(t31 t31Var) {
    }

    private final void T(t31 t31Var) {
    }

    private final void U(t31 t31Var) {
    }

    private final void V(t31 t31Var) {
    }

    private final void W(t31 t31Var) {
    }

    private final void X(t31 t31Var) {
    }

    private final void Y(t31 t31Var) {
    }

    private final void Z(t31 t31Var) {
    }

    private final void a0(t31 t31Var) {
    }

    private final void b0(t31 t31Var) {
    }

    private final void c0(t31 t31Var) {
    }

    private final void d0(t31 t31Var) {
    }

    private final void e0(t31 t31Var) {
    }

    private final void f0(t31 t31Var) {
    }

    private final void g0(t31 t31Var) {
    }

    private final void h0(t31 t31Var) {
    }

    private final void i(float f) {
    }

    private final void i0(t31 t31Var) {
    }

    private final void j(float f) {
    }

    private final void j0(t31 t31Var) {
    }

    private final void k(float f) {
    }

    private final void k0(t31 t31Var) {
    }

    private final void l(float f) {
    }

    private final void l0(t31 t31Var) {
    }

    private final void m(float f) {
    }

    private final void m0(t31 t31Var) {
    }

    private final void n(float f) {
    }

    private final void n0(t31 t31Var) {
    }

    private final void o(float f) {
    }

    private final void o0(t31 t31Var) {
    }

    private final void p(float f) {
    }

    private final void p0(t31 t31Var) {
    }

    private final void q(float f) {
    }

    private final void q0(t31 t31Var) {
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
