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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ez implements a31 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ez(Object obj, byte b) {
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
                ta1Var.b0();
                break;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                contactsActivity.k0 = Math.max(0.0f, (f - contactsActivity.l0) - contactsActivity.j0);
                contactsActivity.d0();
                break;
            case 9:
                bm3 bm3Var = (bm3) obj;
                UndoView undoView = bm3Var.z0[0];
                if (undoView == null || undoView.getVisibility() != 0) {
                    bm3Var.w1 = Math.max(0.0f, (f - bm3Var.m4) - bm3Var.p4);
                    bm3Var.u5();
                    break;
                }
                break;
        }
    }

    @Override // a31
    public final void c(e41 e41Var) {
        ee8 ee8Var;
        switch (this.a) {
            case 14:
                if (e41Var.a == 2 && (ee8Var = ((od8) this.b).y.q1) != null) {
                    zkb zkbVar = ((qkb) ee8Var).d;
                    zkbVar.Y0 = false;
                    zkbVar.U();
                    break;
                }
                break;
        }
    }

    @Override // a31
    public final boolean d() {
        switch (this.a) {
            case 17:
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
        yv5 yv5Var;
        dl8 dl8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 0;
            case 1:
                return ((e30) obj).e.t1.getHeight();
            case 2:
                zw0 zw0Var = (zw0) obj;
                if (!(zw0Var.getParent() instanceof z32)) {
                    return 0;
                }
                z32 z32Var = (z32) zw0Var.getParent();
                return (int) ((z32Var.getSwipeOffsetY() + z32Var.getOffsetY()) - z32Var.getTopActionBarOffsetY());
            case 3:
                return 0;
            case 4:
                ta1 ta1Var = (ta1) obj;
                i2 = ta1Var.S;
                i3 = ta1Var.Q;
                break;
            case 5:
                return ((hj1) obj).P.getMeasuredHeight();
            case 6:
                kw1 kw1Var = (kw1) obj;
                zy zyVar = kw1Var.w;
                if (i != 1) {
                    return (i != 1313167187 || kw1Var.d1 == null) ? Math.round(kw1Var.U.getInputBubbleHeight() + bm.M(16.0f) + kw1Var.t7(t9c.c) + zyVar.d()) : Math.round(zyVar.d() + bm.M(59.0f));
                }
                return 0;
            case 7:
                ContactsActivity contactsActivity = (ContactsActivity) obj;
                i2 = contactsActivity.l0;
                i3 = contactsActivity.j0;
                break;
            case 8:
                return (int) ((n73) ((pu) obj).c).v;
            case 9:
                bm3 bm3Var = (bm3) obj;
                return bm3Var.a3 != 0 ? bm.M(60.0f) + bm3Var.m4 : bm3Var.E2();
            case 10:
                return 0;
            case 11:
                i3 = ((cp6) obj).P;
                i2 = bm.M(64.0f);
                break;
            case 12:
                yv5Var = ((e) ((as6) obj)).mSystemInsets;
                i3 = yv5Var.d;
                i2 = bm.M(72.0f);
                break;
            case 13:
                zs7 zs7Var = (zs7) obj;
                return bm.M((zs7Var.K0() != 0 ? 60 : 0) + 72) + zs7Var.H;
            case 14:
                if (((od8) obj).y.X1) {
                    return 0;
                }
                return bm.M(64.0f);
            case 15:
                PhotoViewer photoViewer = ((zk8) obj).e0;
                if (!photoViewer.Q4) {
                    b6 b6Var = photoViewer.j0;
                    if (b6Var != null && b6Var.getVisibility() == 0) {
                        r6 = (int) ((photoViewer.j0.getAlpha() * photoViewer.j0.getHeight()) + 0.0f);
                    }
                    jj5 jj5Var = photoViewer.m1;
                    return (jj5Var == null || !jj5Var.c()) ? r6 : (bm.R1() || photoViewer.f0.getMeasuredHeight() > photoViewer.f0.getMeasuredWidth()) ? (int) ((photoViewer.m1.getAlpha() * photoViewer.m1.getHeight()) + r6) : r6;
                }
                kj8 kj8Var = photoViewer.V1;
                if (kj8Var != null) {
                    r6 = kj8Var.M.l;
                    if (kj8Var.getVisibility() == 0 && ((dl8Var = photoViewer.d) == null || !dl8Var.z())) {
                        r6 = op9.w(12.0f, photoViewer.V1.getEditTextHeight(), r6);
                    }
                }
                rp0 rp0Var = photoViewer.Q0;
                if (rp0Var == null || rp0Var.getVisibility() != 0) {
                    return r6;
                }
                kj8 kj8Var2 = photoViewer.V1;
                return (kj8Var2 == null || !kj8Var2.M.c()) ? r6 + photoViewer.Q0.getHeight() : r6;
            case 16:
                return ((PremiumPreviewFragment) obj).p0.d;
            case 17:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                int M = profileActivity.y5 == null ? profileActivity.i7 + profileActivity.h7 : ((int) (((bm.M(52.0f) - profileActivity.y5.getTranslationY()) - (((1.0f - profileActivity.z5[1].getAlpha()) * bm.M(72.0f)) * profileActivity.O.d0(9, false))) - (((1.0f - profileActivity.z5[0].getAlpha()) * bm.M(72.0f)) * profileActivity.O.d0(8, true)))) + profileActivity.i7 + profileActivity.h7;
                by8 by8Var = profileActivity.O;
                float d0 = (by8Var == null || by8Var.b0 == null) ? 0.0f : by8Var.d0(14, false);
                if (d0 <= 0.0f) {
                    return M;
                }
                goa goaVar = profileActivity.O.b0;
                View view = profileActivity.fragmentView;
                FrameLayout frameLayout = goaVar.r;
                if (view != null && frameLayout != null && frameLayout.getVisibility() == 0 && frameLayout.getAlpha() > 0.0f) {
                    view.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    r6 = Math.max(0, (int) (frameLayout.getAlpha() * ((view.getHeight() + r5[1]) - r3[1])));
                }
                return bm.X1(Math.min(1.0f, d0), M, Math.max(M, r6));
            case 18:
                return ((xba) obj).r.getPaddingBottom();
            case 19:
                return 0;
            case 20:
                FrameLayout frameLayout2 = ((fdb) obj).r1;
                if (frameLayout2 != null) {
                    return frameLayout2.getHeight();
                }
                return 0;
            case 21:
                i3 = ((gkb) obj).d1.getEditTextHeight();
                i2 = bm.M(12.0f);
                break;
            default:
                f8c f8cVar = (f8c) obj;
                mz8 mz8Var = f8cVar.p0;
                if (mz8Var == null || mz8Var.getVisibility() != 0) {
                    return 0;
                }
                return f8cVar.p0.getMeasuredHeight();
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
                return ((zz) this.b) != null;
            case 14:
                return i == 1 || i == 2 || i == 3;
        }
    }

    @Override // a31
    public final void g(e41 e41Var) {
        wm0 c;
        ee8 ee8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 6:
                i31 i31Var = e41Var.e;
                kw1 kw1Var = (kw1) obj;
                qm0 c2 = kw1Var.L.c(i31Var, null, true);
                boolean z = e41Var.l;
                iw1 iw1Var = kw1Var.Da;
                if (z) {
                    c = new wm0(iw1Var);
                    c.e = new zn0((byte) 25);
                    c.d(536870911, 536870911);
                    c.c(536870911, 536870911);
                    float O = bm.O(0.66f);
                    float O2 = bm.O(0.66f);
                    c.f = O;
                    c.h = O2;
                    c.b(TLObject.FLAG_29, TLObject.FLAG_29);
                    float M = bm.M(6.0f);
                    float M2 = bm.M(2.0f);
                    c.n = M;
                    c.r = M2;
                } else {
                    c = v2e.c(iw1Var);
                }
                c2.q(c);
                c2.s(bm.M(e41Var.l ? 24.0f : 16.0f));
                i31Var.setCustomBackground(c2);
                break;
            case 9:
                UndoView[] undoViewArr = ((bm3) obj).z0;
                UndoView undoView = undoViewArr[0];
                if (undoView != null && undoView.getVisibility() == 0) {
                    undoViewArr[0].d(2, true);
                    break;
                }
                break;
            case 10:
                i31 i31Var2 = e41Var.e;
                j15 j15Var = (j15) obj;
                qm0 c3 = j15Var.k1.c(i31Var2, null, true);
                c3.q(v2e.c(j15Var.H0));
                c3.s(bm.M(16.0f));
                i31Var2.setCustomBackground(c3);
                break;
            case 14:
                if (e41Var.a == 2 && (ee8Var = ((od8) obj).y.q1) != null) {
                    zkb zkbVar = ((qkb) ee8Var).d;
                    zkbVar.Y0 = true;
                    zkbVar.U();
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
                return ((fz) obj).w.T.c;
            case 1:
            case 2:
                return 0;
            case 3:
                if (((zz) obj) == null) {
                    return bm.m;
                }
                return 0;
            case 4:
            case 5:
                return 0;
            case 6:
                int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.m;
                kw1 kw1Var = (kw1) obj;
                aVar = ((e) kw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) kw1Var).actionBar;
                    int measuredHeight = aVar2.getMeasuredHeight();
                    aVar3 = ((e) kw1Var).actionBar;
                    i3 = aVar3.getTop() + measuredHeight;
                }
                max = Math.max(currentActionBarHeight, i3);
                max2 = (int) Math.max(0.0f, kw1Var.S9);
                break;
            case 7:
            case 8:
                return 0;
            case 9:
                bm3 bm3Var = (bm3) obj;
                aVar4 = ((e) bm3Var).actionBar;
                if (aVar4 != null) {
                    aVar5 = ((e) bm3Var).actionBar;
                    i2 = aVar5.getMeasuredHeight();
                } else {
                    i2 = 0;
                }
                pl3 pl3Var = bm3Var.A0;
                int measuredHeight2 = i2 + ((pl3Var == null || pl3Var.getVisibility() != 0) ? 0 : bm3Var.A0.getMeasuredHeight());
                em3 em3Var = bm3Var.L1;
                int height = measuredHeight2 + (em3Var != null ? em3Var.getHeight() : 0);
                qk3 qk3Var = bm3Var.F0;
                if (qk3Var != null && bm3Var.H0) {
                    i3 = (int) ((1.0f - qk3Var.getCollapsedProgress()) * bm.M(81.0f));
                }
                return bm.M(48.0f) + height + i3;
            case 10:
                return bm.m;
            case 11:
            case 12:
            case 13:
                return 0;
            case 14:
                return bm.M(58.0f);
            case 15:
                return a.getCurrentActionBarHeight() + bm.m + ((int) (((zk8) obj).e0.W1.getAlpha() * r2.W1.getEditTextHeight()));
            case 16:
                return 0;
            case 17:
                max2 = bm.m;
                max = a.getCurrentActionBarHeight();
                break;
            case 18:
                return 0;
            case 19:
                return (int) (((o05) obj).b + bm.M(58.0f));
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

    private final void C(e41 e41Var) {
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
