// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rv1 extends n7 {
    public float a;
    public final /* synthetic */ yv1 b;

    public rv1(yv1 yv1Var) {
        this.b = yv1Var;
    }

    @Override // n7
    public final boolean a() {
        return this.b.N3 == null;
    }

    @Override // n7
    public final boolean b() {
        yv1 yv1Var = this.b;
        if (!yv1Var.Rd.f) {
            if (yv1Var.N3 != null && yv1Var.I1 != null) {
                View currentView = yv1Var.J1.getCurrentView();
                yv1 yv1Var2 = currentView instanceof gw1 ? ((gw1) currentView).a : yv1Var;
                if (!yv1Var2.Pd.f) {
                    yv1Var2.Cc(true);
                    return false;
                }
                int currentPosition = yv1Var.I1.a.getCurrentPosition();
                byte b = yv1Var.K1;
                if (currentPosition != b) {
                    yv1Var.I1.a.f(b, b);
                    return false;
                }
            } else if (yv1Var.Pd.f) {
                yv1Var.Cc(false);
                return false;
            }
        }
        return true;
    }

    @Override // n7
    public final boolean d() {
        return this.b.G3;
    }

    @Override // n7
    public final void f() {
        yv1 yv1Var = this.b;
        yv1Var.j6();
        if (yv1Var.H3 != null || yv1Var.I3 != null) {
            ImageView imageView = yv1Var.m3;
            if (imageView != null) {
                imageView.callOnClick();
                return;
            }
            return;
        }
        if (yv1Var.G3) {
            yv1Var.b2.getAdapter().U(null, 0, null, false, true);
            yv1Var.G3 = false;
            yv1Var.o0.P("", true);
        }
        yv1Var.o0.setSearchFieldHint(ki6.M0(yv1Var.t8() ? 2131745430 : 2131745398, null));
        yv1Var.l3.setVisibility(0);
        ImageView imageView2 = yv1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        yv1Var.H3 = null;
        yv1Var.I3 = null;
    }

    @Override // n7
    public final void h() {
        int i;
        int i2;
        xa7 xa7Var;
        tub tubVar;
        yv1 yv1Var = this.b;
        yv1Var.L3 = false;
        yv1Var.wd();
        yv1Var.Jd();
        ImageView imageView = yv1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = yv1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (yv1Var.G3) {
            yv1Var.b2.getAdapter().U(null, 0, null, false, true);
            yv1Var.G3 = false;
        }
        yv1Var.b2.setReversed(false);
        yv1Var.b2.getAdapter().o0 = false;
        yv1Var.F5();
        yv1Var.H3 = null;
        yv1Var.I3 = null;
        yv1Var.N3 = null;
        yv1Var.o0.setSearchFieldHint(ki6.M0(yv1Var.t8() ? 2131745430 : 2131745398, null));
        yv1Var.o0.setSearchFieldCaption(null);
        yv1Var.Qd.a(false, true);
        yv1Var.Rd.a(false, true);
        if (yv1Var.e0.O0() && TextUtils.isEmpty(yv1Var.e0.getSlowModeTimer()) && (((tubVar = yv1Var.e) == null || pe2.q(tubVar)) && !yv1Var.q8())) {
            r7 r7Var = yv1Var.n0;
            if (r7Var != null) {
                r7Var.setVisibility(8);
            }
            q6 q6Var = yv1Var.k0;
            if (q6Var != null) {
                q6Var.e(0);
            }
            us2 us2Var = yv1Var.j0;
            if (us2Var != null) {
                us2Var.b(true);
            }
            r7 r7Var2 = yv1Var.t0;
            if (r7Var2 != null && yv1Var.ta) {
                r7Var2.setVisibility(8);
            }
            q6 q6Var2 = yv1Var.u0;
            if (q6Var2 != null && yv1Var.ua) {
                q6Var2.e(8);
            }
            r7 r7Var3 = yv1Var.p0;
            if (r7Var3 != null) {
                r7Var3.setVisibility(8);
            }
            r7 r7Var4 = yv1Var.q0;
            if (r7Var4 != null) {
                r7Var4.setVisibility(8);
            }
        } else {
            r7 r7Var5 = yv1Var.n0;
            if (r7Var5 != null) {
                r7Var5.setVisibility(0);
            }
            q6 q6Var3 = yv1Var.u0;
            if (q6Var3 != null && yv1Var.ua) {
                q6Var3.e(0);
            }
            r7 r7Var6 = yv1Var.p0;
            if (r7Var6 != null) {
                r7Var6.setVisibility(0);
            }
            r7 r7Var7 = yv1Var.t0;
            if (r7Var7 != null && yv1Var.ta) {
                r7Var7.setVisibility(0);
            }
            q6 q6Var4 = yv1Var.k0;
            if (q6Var4 != null) {
                q6Var4.e(8);
            }
            us2 us2Var2 = yv1Var.j0;
            if (us2Var2 != null) {
                us2Var2.b(false);
            }
        }
        if (yv1Var.J1 != null) {
            if (yv1Var.I1.a.getCurrentPosition() != 0) {
                yv1Var.I1.a.f(0, 0);
                yv1Var.L1 = true;
            } else {
                yv1Var.J1.h.clear();
            }
        }
        int i3 = yv1Var.k4;
        if (i3 == 3 || i3 == 8 || ((yv1Var.w4 == 0 && !n6f.B(yv1Var.f)) || ((xa7Var = yv1Var.q4) != null && xa7Var.R1() < 10))) {
            yv1Var.o0.setVisibility(8);
        }
        yv1Var.v0 = false;
        yv1Var.Wd();
        sy6 mediaDataController = yv1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (yv1Var.h4 == 3) {
            i2 = ((e) yv1Var).currentAccount;
            rl5.a(i2).b(3).a();
        } else {
            i = ((e) yv1Var).currentAccount;
            rl5 a = rl5.a(i);
            a.b.a();
            a.c.a();
        }
        kj7 kj7Var = yv1Var.f4;
        if (kj7Var != null) {
            kj7Var.f();
        }
        yv1Var.ob();
        yv1Var.fd(false);
        yv1Var.zd(0, true);
        yv1Var.Zd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new qv1(this, (byte) 2));
        ofFloat.setInterpolator(h63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        yv1Var.Pd.a(false, true);
        yv1Var.Id();
        yv1Var.J3 = null;
        yv1Var.Jd();
        yv1Var.wd();
        bt1 bt1Var = yv1Var.H1;
        if (bt1Var != null) {
            bt1Var.d.P(new b62((byte) 2));
            bt1Var.h = 0L;
            yv1Var.H1.g(false);
        }
        ps1 ps1Var = yv1Var.I1;
        if (ps1Var != null) {
            ps1Var.b(false);
        }
        yv1Var.Wb(false);
    }

    @Override // n7
    public final void i() {
        ps1 ps1Var;
        int i;
        yv1 yv1Var = this.b;
        char c = 1;
        yv1Var.L3 = true;
        yv1Var.wd();
        yv1Var.Jd();
        if (((yv1Var.w4 != 0 && yv1Var.k4 != 3) || n6f.B(yv1Var.f)) && !yv1Var.td) {
            yv1Var.Ma(null);
        }
        if (yv1Var.p5) {
            yv1Var.saveKeyboardPositionBeforeTransition();
            if (!yv1Var.yb) {
                Activity parentActivity = yv1Var.getParentActivity();
                i = ((e) yv1Var).classGuid;
                nm.a3(parentActivity, i);
            }
            nm.i3(new ep1(this, (byte) 13), 500L);
            ym5 ym5Var = yv1Var.z2;
            if (ym5Var != null) {
                ym5Var.f(true);
            }
            ym5 ym5Var2 = yv1Var.B2;
            if (ym5Var2 != null) {
                ym5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new qv1(this, c == true ? 1 : 0));
        ofFloat.setInterpolator(h63.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        bt1 bt1Var = yv1Var.H1;
        if (bt1Var != null) {
            bt1Var.g(!yv1Var.yb && bt1Var.a() && yv1Var.N3 == null);
        }
        if (yv1Var.N3 == null || (ps1Var = yv1Var.I1) == null) {
            return;
        }
        int currentPosition = ps1Var.a.getCurrentPosition();
        byte b = yv1Var.K1;
        if (currentPosition != b) {
            yv1Var.I1.a.f(b, b);
        }
    }

    @Override // n7
    public final void j(km4 km4Var) {
        yv1 yv1Var = this.b;
        bt1 bt1Var = yv1Var.H1;
        if (bt1Var != null) {
            bt1Var.d.P(new b62((byte) 2));
            bt1Var.h = 0L;
        }
        yv1Var.J3 = null;
        yv1Var.Jd();
        yv1Var.wd();
        yv1Var.Wb(false);
    }

    @Override // n7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        int i3;
        int i4;
        wie wieVar;
        yv1 yv1Var = this.b;
        boolean z = false;
        r3 = false;
        r3 = false;
        boolean z2 = false;
        z = false;
        z = false;
        yv1Var.Gd(0, 0, -1);
        String obj = editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : yv1Var.M3;
        yv1Var.M3 = obj;
        if (TextUtils.isEmpty(obj) || !(yv1Var.M3.startsWith("$") || yv1Var.M3.startsWith("#"))) {
            yv1Var.N3 = null;
            ps1 ps1Var = yv1Var.I1;
            if (ps1Var != null) {
                ps1Var.b(false);
                yv1Var.Id();
            }
            ps1 ps1Var2 = yv1Var.I1;
            if (ps1Var2 != null && ps1Var2.a.getCurrentPosition() != 0) {
                yv1Var.I1.a.f(0, 0);
            }
        } else {
            yv1Var.k6();
            if (yv1Var.M3.contains("@")) {
                String str = yv1Var.M3;
                wieVar = ((e) yv1Var).resourceProvider;
                yv1Var.presentFragment(new il5(str, wieVar));
                return;
            }
            if (yv1Var.N3 == null) {
                yv1Var.N3 = yv1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new qv1(this, z ? (byte) 1 : (byte) 0));
                ofFloat.setInterpolator(h63.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                bt1 bt1Var = yv1Var.H1;
                if (bt1Var != null) {
                    if (!yv1Var.yb && bt1Var.a() && yv1Var.N3 == null) {
                        z2 = true;
                    }
                    bt1Var.g(z2);
                }
            }
            yv1Var.N3 = yv1Var.M3;
            yv1Var.k5(true);
            i2 = ((e) yv1Var).currentAccount;
            rl5.a(i2).c(yv1Var.N3);
            yv1Var.M1.f.O(true);
            View currentView = yv1Var.J1.getCurrentView();
            if (yv1Var.h4 == 3) {
                i4 = ((e) yv1Var).currentAccount;
                rl5.a(i4).b(3).a();
            } else {
                i3 = ((e) yv1Var).currentAccount;
                rl5 a = rl5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof gw1) {
                ((gw1) currentView).a.Kd(yv1Var.N3);
            }
            yv1Var.Id();
            yv1Var.w2.e(true, true);
            yv1Var.Cc(true);
            z = true;
        }
        ps1 ps1Var3 = yv1Var.I1;
        if (ps1Var3 != null) {
            ps1Var3.b(z);
        }
        sy6 mediaDataController = yv1Var.getMediaDataController();
        String str2 = yv1Var.M3;
        long j = yv1Var.q6;
        long j2 = yv1Var.i7;
        i = ((e) yv1Var).classGuid;
        mediaDataController.b2(str2, j, j2, i, 0, yv1Var.w4, false, yv1Var.H3, yv1Var.I3, true, yv1Var.J3);
    }

    @Override // n7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        yv1 yv1Var = this.b;
        fo0 fo0Var = yv1Var.Rd;
        if (yv1Var.N3 == null) {
            yv1Var.Cc(false);
        }
        yv1Var.j6();
        if (yv1Var.G3) {
            yv1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, yv1Var.R6, true, true);
        } else if (yv1Var.H3 == null && yv1Var.I3 == null && yv1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), ki6.M0(2131745328, null))) {
            yv1Var.m3.callOnClick();
        }
        if (yv1Var.N3 != null) {
            boolean z = editTextBoldCursor.length() == 0;
            if (z != fo0Var.f) {
                if (z) {
                    yv1Var.k6();
                }
                fo0Var.a(z, true);
                ms1 ms1Var = yv1Var.J1;
                if (ms1Var != null) {
                    ms1Var.E(0);
                }
                if (z) {
                    yv1Var.Cc(true);
                }
                yv1Var.fd(false);
            }
        }
    }

    @Override // n7
    public final boolean m() {
        return this.b.N3 == null;
    }
}
