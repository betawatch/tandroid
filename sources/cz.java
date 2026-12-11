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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cz implements a31 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a31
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
            case 22:
            default:
                return true;
            case 6:
                return false;
        }
    }

    @Override // a31
    public final void b(float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ta1 ta1Var = (ta1) obj;
                ta1Var.R = Math.max(0.0f, (f - ta1Var.S) - ta1Var.Q);
                ta1Var.c0();
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.e0();
                break;
            case 9:
                am3 am3Var = (am3) obj;
                UndoView undoView = am3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    am3Var.w1 = Math.max(0.0f, (f - am3Var.m4) - am3Var.p4);
                    am3Var.v5();
                    break;
                }
                break;
        }
    }

    @Override // a31
    public final void c(e41 e41Var) {
        vd8 vd8Var;
        switch (this.a) {
            case 15:
                if (e41Var.a == 2 && (vd8Var = ((fd8) this.b).y.q1) != null) {
                    ukb ukbVar = ((lkb) vd8Var).d;
                    ukbVar.Y0 = false;
                    ukbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // a31
    public final boolean d() {
        switch (this.a) {
            case 18:
                if (((ProfileActivity) this.b).y5 != null) {
                }
                break;
        }
        return true;
    }

    @Override // a31
    public final int e(int i) {
        int i2;
        int i3;
        xv5 xv5Var;
        uk8 uk8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((d30) obj).e.t1.getHeight();
            case 2:
                zw0 zw0Var = (zw0) obj;
                if (!(zw0Var.getParent() instanceof v32)) {
                    return 0;
                }
                v32 v32Var = (v32) zw0Var.getParent();
                return (int) ((v32Var.getSwipeOffsetY() + v32Var.getOffsetY()) - v32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                ta1 ta1Var = (ta1) obj;
                i2 = ta1Var.S;
                i3 = ta1Var.Q;
                break;
            case 5:
                return ((fj1) obj).P.getMeasuredHeight();
            case 6:
                hw1 hw1Var = (hw1) obj;
                yy yyVar = hw1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || hw1Var.d1 == null) ? Math.round(hw1Var.U.getInputBubbleHeight() + am.M(16.0f) + hw1Var.u7(n9c.c) + yyVar.d()) : Math.round(yyVar.d() + am.M(59.0f));
                }
                return 0;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((l73) ((f6a) obj).c).v;
            case 9:
                am3 am3Var = (am3) obj;
                return am3Var.a3 != 0 ? am.M(60.0f) + am3Var.m4 : am3Var.F2();
            case 10:
                l61 l61Var = (l61) obj;
                if (l61Var.getVisibility() == 0) {
                    return am.M(14.0f) + l61Var.getHeight();
                }
                return 0;
            case 11:
                return 0;
            case 12:
                i3 = ((bp6) obj).P;
                i2 = am.M(64.0f);
                break;
            case 13:
                xv5Var = ((e) ((zr6) obj)).mSystemInsets;
                i3 = xv5Var.d;
                i2 = am.M(72.0f);
                break;
            case 14:
                ms7 ms7Var = (ms7) obj;
                return am.M((ms7Var.L0() != 0 ? 60 : 0) + 72) + ms7Var.H;
            case 15:
                if (((fd8) obj).y.X1) {
                    return 0;
                }
                return am.M(64.0f);
            case 16:
                PhotoViewer photoViewer = ((qk8) obj).e0;
                if (!photoViewer.Q4) {
                    b6 b6Var = photoViewer.j0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                    }
                    ij5 ij5Var = photoViewer.m1;
                    return (ij5Var == null || !ij5Var.c()) ? r6 : (am.R1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) ? (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + r6) : r6;
                }
                bj8 bj8Var = photoViewer.V1;
                if (bj8Var != null) {
                    r6 = bj8Var.M.l;
                    if (bj8Var.getVisibility() == 0 && ((uk8Var = photoViewer.d) == null || !uk8Var.z())) {
                        r6 = gp9.w(12.0f, photoViewer.V1.getEditTextHeight(), r6);
                    }
                }
                sp0 sp0Var = photoViewer.Q0;
                if (sp0Var == null || sp0Var.getVisibility() != 0) {
                    return r6;
                }
                bj8 bj8Var2 = photoViewer.V1;
                return (bj8Var2 == null || !bj8Var2.M.c()) ? r6 + photoViewer.Q0.getHeight() : r6;
            case 17:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 18:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.y5 == null ? profileActivity.i7 + profileActivity.h7 : ((int) (((am.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * am.M(72.0f)) * profileActivity.O.d0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * am.M(72.0f)) * profileActivity.O.d0(8, true)))) + profileActivity.i7 + profileActivity.h7;
                sx8 sx8Var = profileActivity.O;
                float d0 = (sx8Var == null || sx8Var.b0 == null) ? 0.0f : sx8Var.d0(14, false);
                if (d0 <= 0.0f) {
                    return M;
                }
                aoa aoaVar = profileActivity.O.b0;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = aoaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return am.X1(Math.min(1.0f, d0), M, Math.max(M, r6));
            case 19:
                return ((qba) obj).r.getPaddingBottom();
            case 20:
                return 0;
            case 21:
                FrameLayout frameLayout2 = ((adb) obj).r1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 22:
                i3 = ((bkb) obj).d1.getEditTextHeight();
                i2 = am.M(12.0f);
                break;
            default:
                z7c z7cVar = (z7c) obj;
                dz8 dz8Var = z7cVar.p0;
                if (dz8Var == null || dz8Var.getVisibility() != 0) {
                    return 0;
                }
                return z7cVar.p0.getMeasuredHeight();
        }
        return i2 + i3;
    }

    @Override // a31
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
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            default:
                return false;
            case 3:
                return ((yz) this.b) != null;
            case 15:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // a31
    public final void g(e41 e41Var) {
        xm0 c;
        vd8 vd8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                i31 i31Var = e41Var.e;
                hw1 hw1Var = (hw1) obj;
                rm0 c2 = hw1Var.L.c(i31Var, null, true);
                boolean z = e41Var.l;
                fw1 fw1Var = hw1Var.Ha;
                if (z) {
                    c = new xm0(fw1Var);
                    c.e = new ao0((byte) 25);
                    c.d(536870911, 536870911);
                    c.c(536870911, 536870911);
                    float O = am.O(0.66f);
                    float O2 = am.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.b(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = am.M(6.0f);
                    float M2 = am.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = o2e.c(fw1Var);
                }
                c2.q(c);
                c2.s(am.M(e41Var.l ? 24.0f : 16.0f));
                i31Var.setCustomBackground(c2);
                break;
            case 9:
                UndoView[] undoViewArr = ((am3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 11:
                i31 i31Var2 = e41Var.e;
                j15 j15Var = (j15) obj;
                rm0 c3 = j15Var.k1.c(i31Var2, null, true);
                c3.q(o2e.c(j15Var.H0));
                c3.s(am.M(16.0f));
                i31Var2.setCustomBackground(c3);
                break;
            case 15:
                if (e41Var.a == 2 && (vd8Var = ((fd8) obj).y.q1) != null) {
                    ukb ukbVar = ((lkb) vd8Var).d;
                    ukbVar.Y0 = true;
                    ukbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // a31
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
                return ((dz) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((yz) obj) == null) {
                    return am.m;
                }
                return 0;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + am.m;
                hw1 hw1Var = (hw1) obj;
                aVar = ((e) hw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) hw1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) hw1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, hw1Var.S9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                am3 am3Var = (am3) obj;
                aVar4 = ((e) am3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) am3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                ol3 ol3Var = am3Var.A0;
                int measuredHeight2 = i2 + ((ol3Var == null || ol3Var.getVisibility() != 0) ? 0 : am3Var.A0.getMeasuredHeight());
                dm3 dm3Var = am3Var.L1;
                int height = measuredHeight2 + (dm3Var != null ? dm3Var.getHeight() : 0);
                pk3 pk3Var = am3Var.F0;
                if (pk3Var != null && am3Var.H0) {
                    i3 = (int) ((1.0f - pk3Var.getCollapsedProgress()) * am.M(81.0f));
                }
                return am.M(48.0f) + height + i3;
            case 10:
                return 0;
            case 11:
                return am.m;
            case 12:
            case 13:
            case 14:
                return 0;
            case 15:
                return am.M(58.0f);
            case 16:
                return a.getCurrentActionBarHeight() + am.m + ((int) (((qk8) obj).e0.W1.getAlpha() * r2.W1.getEditTextHeight()));
            case 17:
                return 0;
            case 18:
                max2 = am.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 19:
                return 0;
            case 20:
                return (int) (((o05) obj).b + am.M(58.0f));
            case 21:
            case 22:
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

    private final void D(e41 e41Var) {
    }

    private final void E(e41 e41Var) {
    }

    private final void F(e41 e41Var) {
    }

    private final void G(e41 e41Var) {
    }

    private final void H(e41 e41Var) {
    }

    private final void I(e41 e41Var) {
    }

    private final void J(e41 e41Var) {
    }

    private final void K(e41 e41Var) {
    }

    private final void L(e41 e41Var) {
    }

    private final void M(e41 e41Var) {
    }

    private final void N(e41 e41Var) {
    }

    private final void O(e41 e41Var) {
    }

    private final void P(e41 e41Var) {
    }

    private final void Q(e41 e41Var) {
    }

    private final void R(e41 e41Var) {
    }

    private final void S(e41 e41Var) {
    }

    private final void T(e41 e41Var) {
    }

    private final void U(e41 e41Var) {
    }

    private final void V(e41 e41Var) {
    }

    private final void W(e41 e41Var) {
    }

    private final void X(e41 e41Var) {
    }

    private final void Y(e41 e41Var) {
    }

    private final void Z(e41 e41Var) {
    }

    private final void a0(e41 e41Var) {
    }

    private final void b0(e41 e41Var) {
    }

    private final void c0(e41 e41Var) {
    }

    private final void d0(e41 e41Var) {
    }

    private final void e0(e41 e41Var) {
    }

    private final void f0(e41 e41Var) {
    }

    private final void g0(e41 e41Var) {
    }

    private final void h0(e41 e41Var) {
    }

    private final void i(float f) {
    }

    private final void i0(e41 e41Var) {
    }

    private final void j(float f) {
    }

    private final void j0(e41 e41Var) {
    }

    private final void k(float f) {
    }

    private final void k0(e41 e41Var) {
    }

    private final void l(float f) {
    }

    private final void l0(e41 e41Var) {
    }

    private final void m(float f) {
    }

    private final void m0(e41 e41Var) {
    }

    private final void n(float f) {
    }

    private final void n0(e41 e41Var) {
    }

    private final void o(float f) {
    }

    private final void o0(e41 e41Var) {
    }

    private final void p(float f) {
    }

    private final void p0(e41 e41Var) {
    }

    private final void q(float f) {
    }

    private final void q0(e41 e41Var) {
    }

    private final void r(float f) {
    }

    private final void r0(e41 e41Var) {
    }

    private final void s(float f) {
    }

    private final void s0(e41 e41Var) {
    }

    private final void t(float f) {
    }

    private final void t0(e41 e41Var) {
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
