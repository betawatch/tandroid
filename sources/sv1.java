// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sv1 extends o7 {
    public float a;
    public final /* synthetic */ bw1 b;

    public sv1(bw1 bw1Var) {
        this.b = bw1Var;
    }

    @Override // o7
    public final boolean a() {
        return this.b.J3 == null;
    }

    @Override // o7
    public final boolean b() {
        bw1 bw1Var = this.b;
        if (!bw1Var.Fd.f) {
            if (bw1Var.J3 != null && bw1Var.E1 != null) {
                View currentView = bw1Var.F1.getCurrentView();
                bw1 bw1Var2 = currentView instanceof jw1 ? ((jw1) currentView).a : bw1Var;
                if (!bw1Var2.Dd.f) {
                    bw1Var2.nc(true);
                    return false;
                }
                int currentPosition = bw1Var.E1.a.getCurrentPosition();
                byte b = bw1Var.G1;
                if (currentPosition != b) {
                    bw1Var.E1.a.e(b, b);
                    return false;
                }
            } else if (bw1Var.Dd.f) {
                bw1Var.nc(false);
                return false;
            }
        }
        return true;
    }

    @Override // o7
    public final boolean d() {
        return this.b.C3;
    }

    @Override // o7
    public final void f() {
        bw1 bw1Var = this.b;
        bw1Var.c6();
        if (bw1Var.D3 != null || bw1Var.E3 != null) {
            ImageView imageView = bw1Var.i3;
            if (imageView != null) {
                imageView.callOnClick();
                return;
            }
            return;
        }
        if (bw1Var.C3) {
            bw1Var.X1.getAdapter().U(null, 0, null, false, true);
            bw1Var.C3 = false;
            bw1Var.k0.P("", true);
        }
        bw1Var.k0.setSearchFieldHint(ag6.M0(bw1Var.i8() ? 2131745540 : 2131745508, null));
        bw1Var.h3.setVisibility(0);
        ImageView imageView2 = bw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        bw1Var.D3 = null;
        bw1Var.E3 = null;
    }

    @Override // o7
    public final void h() {
        int i;
        int i2;
        e97 e97Var;
        TLRPC.Chat chat;
        bw1 bw1Var = this.b;
        bw1Var.H3 = false;
        bw1Var.ed();
        bw1Var.rd();
        ImageView imageView = bw1Var.h3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = bw1Var.i3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (bw1Var.C3) {
            bw1Var.X1.getAdapter().U(null, 0, null, false, true);
            bw1Var.C3 = false;
        }
        bw1Var.X1.setReversed(false);
        bw1Var.X1.getAdapter().l0 = false;
        bw1Var.y5();
        bw1Var.D3 = null;
        bw1Var.E3 = null;
        bw1Var.J3 = null;
        bw1Var.k0.setSearchFieldHint(ag6.M0(bw1Var.i8() ? 2131745540 : 2131745508, null));
        bw1Var.k0.setSearchFieldCaption(null);
        bw1Var.Ed.a(false, true);
        bw1Var.Fd.a(false, true);
        if (bw1Var.a0.K0() && TextUtils.isEmpty(bw1Var.a0.getSlowModeTimer()) && (((chat = bw1Var.e) == null || ne2.q(chat)) && !bw1Var.f8())) {
            s7 s7Var = bw1Var.j0;
            if (s7Var != null) {
                s7Var.setVisibility(8);
            }
            q6 q6Var = bw1Var.g0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            ps2 ps2Var = bw1Var.f0;
            if (ps2Var != null) {
                ps2Var.b(true);
            }
            s7 s7Var2 = bw1Var.p0;
            if (s7Var2 != null && bw1Var.ja) {
                s7Var2.setVisibility(8);
            }
            q6 q6Var2 = bw1Var.q0;
            if (q6Var2 != null && bw1Var.ka) {
                q6Var2.e(8);
            }
            s7 s7Var3 = bw1Var.l0;
            if (s7Var3 != null) {
                s7Var3.setVisibility(8);
            }
            s7 s7Var4 = bw1Var.m0;
            if (s7Var4 != null) {
                s7Var4.setVisibility(8);
            }
        } else {
            s7 s7Var5 = bw1Var.j0;
            if (s7Var5 != null) {
                s7Var5.setVisibility(0);
            }
            q6 q6Var3 = bw1Var.q0;
            if (q6Var3 != null && bw1Var.ka) {
                q6Var3.e(0);
            }
            s7 s7Var6 = bw1Var.l0;
            if (s7Var6 != null) {
                s7Var6.setVisibility(0);
            }
            s7 s7Var7 = bw1Var.p0;
            if (s7Var7 != null && bw1Var.ja) {
                s7Var7.setVisibility(0);
            }
            q6 q6Var4 = bw1Var.g0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            ps2 ps2Var2 = bw1Var.f0;
            if (ps2Var2 != null) {
                ps2Var2.b(false);
            }
        }
        if (bw1Var.F1 != null) {
            if (bw1Var.E1.a.getCurrentPosition() != 0) {
                bw1Var.E1.a.e(0, 0);
                bw1Var.H1 = true;
            } else {
                bw1Var.F1.h.clear();
            }
        }
        int i3 = bw1Var.g4;
        if (i3 == 3 || i3 == 8 || ((bw1Var.s4 == 0 && !bjc.B(bw1Var.f)) || ((e97Var = bw1Var.m4) != null && e97Var.N1() < 10))) {
            bw1Var.k0.setVisibility(8);
        }
        bw1Var.r0 = false;
        bw1Var.Ed();
        sw6 mediaDataController = bw1Var.getMediaDataController();
        mediaDataController.Z0.clear();
        mediaDataController.a1.clear();
        mediaDataController.b1.clear();
        if (bw1Var.d4 == 3) {
            i2 = ((e) bw1Var).currentAccount;
            gj5.a(i2).b(3).a();
        } else {
            i = ((e) bw1Var).currentAccount;
            gj5 a = gj5.a(i);
            a.b.a();
            a.c.a();
        }
        oh7 oh7Var = bw1Var.b4;
        if (oh7Var != null) {
            oh7Var.f();
        }
        bw1Var.db();
        bw1Var.Pc(false);
        bw1Var.hd(0, true);
        bw1Var.Hd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new rv1(this, (byte) 2));
        ofFloat.setInterpolator(j63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        bw1Var.Dd.a(false, true);
        bw1Var.qd();
        bw1Var.F3 = null;
        bw1Var.rd();
        bw1Var.ed();
        zs1 zs1Var = bw1Var.D1;
        if (zs1Var != null) {
            zs1Var.d.N(new d62((byte) 2));
            zs1Var.h = 0L;
            bw1Var.D1.g(false);
        }
        ks1 ks1Var = bw1Var.E1;
        if (ks1Var != null) {
            ks1Var.b(false);
        }
        bw1Var.Kb(false);
    }

    @Override // o7
    public final void i() {
        ks1 ks1Var;
        int i;
        bw1 bw1Var = this.b;
        bw1Var.H3 = true;
        bw1Var.ed();
        bw1Var.rd();
        if (((bw1Var.s4 != 0 && bw1Var.g4 != 3) || bjc.B(bw1Var.f)) && !bw1Var.hd) {
            bw1Var.Ba(null);
        }
        if (bw1Var.k5) {
            bw1Var.saveKeyboardPositionBeforeTransition();
            if (!bw1Var.ob) {
                Activity parentActivity = bw1Var.getParentActivity();
                i = ((e) bw1Var).classGuid;
                pl.X2(parentActivity, i);
            }
            pl.f3(new bp1(this, (byte) 12), 500L);
            ok5 ok5Var = bw1Var.v2;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            ok5 ok5Var2 = bw1Var.x2;
            if (ok5Var2 != null) {
                ok5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new rv1(this, (byte) 1));
        ofFloat.setInterpolator(j63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        zs1 zs1Var = bw1Var.D1;
        if (zs1Var != null) {
            zs1Var.g(!bw1Var.ob && zs1Var.a() && bw1Var.J3 == null);
        }
        if (bw1Var.J3 == null || (ks1Var = bw1Var.E1) == null) {
            return;
        }
        int currentPosition = ks1Var.a.getCurrentPosition();
        byte b = bw1Var.G1;
        if (currentPosition != b) {
            bw1Var.E1.a.e(b, b);
        }
    }

    @Override // o7
    public final void j(vk4 vk4Var) {
        bw1 bw1Var = this.b;
        zs1 zs1Var = bw1Var.D1;
        if (zs1Var != null) {
            zs1Var.d.N(new d62((byte) 2));
            zs1Var.h = 0L;
        }
        bw1Var.F3 = null;
        bw1Var.rd();
        bw1Var.ed();
        bw1Var.Kb(false);
    }

    @Override // o7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        int i3;
        int i4;
        hvb hvbVar;
        bw1 bw1Var = this.b;
        boolean z = false;
        bw1Var.od(0, 0, -1);
        String obj = editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : bw1Var.I3;
        bw1Var.I3 = obj;
        if (TextUtils.isEmpty(obj) || !(bw1Var.I3.startsWith("$") || bw1Var.I3.startsWith("#"))) {
            bw1Var.J3 = null;
            ks1 ks1Var = bw1Var.E1;
            if (ks1Var != null) {
                ks1Var.b(false);
                bw1Var.qd();
            }
            ks1 ks1Var2 = bw1Var.E1;
            if (ks1Var2 != null && ks1Var2.a.getCurrentPosition() != 0) {
                bw1Var.E1.a.e(0, 0);
            }
        } else {
            bw1Var.d6();
            if (bw1Var.I3.contains("@")) {
                String str = bw1Var.I3;
                hvbVar = ((e) bw1Var).resourceProvider;
                bw1Var.presentFragment(new xi5(str, hvbVar));
                return;
            }
            if (bw1Var.J3 == null) {
                bw1Var.J3 = bw1Var.I3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new rv1(this, (byte) 0));
                ofFloat.setInterpolator(j63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                zs1 zs1Var = bw1Var.D1;
                if (zs1Var != null) {
                    if (!bw1Var.ob && zs1Var.a() && bw1Var.J3 == null) {
                        z = true;
                    }
                    zs1Var.g(z);
                }
            }
            bw1Var.J3 = bw1Var.I3;
            bw1Var.d5(true);
            i2 = ((e) bw1Var).currentAccount;
            gj5.a(i2).c(bw1Var.J3);
            bw1Var.I1.f.O(true);
            View currentView = bw1Var.F1.getCurrentView();
            if (bw1Var.d4 == 3) {
                i4 = ((e) bw1Var).currentAccount;
                gj5.a(i4).b(3).a();
            } else {
                i3 = ((e) bw1Var).currentAccount;
                gj5 a = gj5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof jw1) {
                ((jw1) currentView).a.sd(bw1Var.J3);
            }
            bw1Var.qd();
            bw1Var.s2.e(true, true);
            bw1Var.nc(true);
            z = true;
        }
        ks1 ks1Var3 = bw1Var.E1;
        if (ks1Var3 != null) {
            ks1Var3.b(z);
        }
        sw6 mediaDataController = bw1Var.getMediaDataController();
        String str2 = bw1Var.I3;
        long j = bw1Var.l6;
        long j2 = bw1Var.d7;
        i = ((e) bw1Var).classGuid;
        mediaDataController.a2(str2, j, j2, i, 0, bw1Var.s4, false, bw1Var.D3, bw1Var.E3, true, bw1Var.F3);
    }

    @Override // o7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        bw1 bw1Var = this.b;
        dn0 dn0Var = bw1Var.Fd;
        if (bw1Var.J3 == null) {
            bw1Var.nc(false);
        }
        bw1Var.c6();
        if (bw1Var.C3) {
            bw1Var.X1.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, bw1Var.M6, true, true);
        } else if (bw1Var.D3 == null && bw1Var.E3 == null && bw1Var.i3 != null && TextUtils.equals(editTextBoldCursor.getText(), ag6.M0(2131745438, null))) {
            bw1Var.i3.callOnClick();
        }
        if (bw1Var.J3 != null) {
            boolean z = editTextBoldCursor.length() == 0;
            if (z != dn0Var.f) {
                if (z) {
                    bw1Var.d6();
                }
                dn0Var.a(z, true);
                is1 is1Var = bw1Var.F1;
                if (is1Var != null) {
                    is1Var.D(0);
                }
                if (z) {
                    bw1Var.nc(true);
                }
                bw1Var.Pc(false);
            }
        }
    }

    @Override // o7
    public final boolean m() {
        return this.b.J3 == null;
    }
}
