// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class du1 extends p7 {
    public float a;
    public final /* synthetic */ ku1 b;

    public du1(ku1 ku1Var) {
        this.b = ku1Var;
    }

    @Override // p7
    public final boolean a() {
        return this.b.N3 == null;
    }

    @Override // p7
    public final boolean b() {
        ku1 ku1Var = this.b;
        if (!ku1Var.Rd.f) {
            if (ku1Var.N3 != null && ku1Var.I1 != null) {
                View currentView = ku1Var.J1.getCurrentView();
                ku1 ku1Var2 = currentView instanceof su1 ? ((su1) currentView).a : ku1Var;
                if (!ku1Var2.Pd.f) {
                    ku1Var2.Ec(true);
                    return false;
                }
                int currentPosition = ku1Var.I1.a.getCurrentPosition();
                byte b = ku1Var.K1;
                if (currentPosition != b) {
                    ku1Var.I1.a.f(b, b);
                    return false;
                }
            } else if (ku1Var.Pd.f) {
                ku1Var.Ec(false);
                return false;
            }
        }
        return true;
    }

    @Override // p7
    public final boolean d() {
        return this.b.G3;
    }

    @Override // p7
    public final void f() {
        ku1 ku1Var = this.b;
        ku1Var.j6();
        if (ku1Var.H3 != null || ku1Var.I3 != null) {
            ImageView imageView = ku1Var.m3;
            if (imageView != null) {
                imageView.callOnClick();
                return;
            }
            return;
        }
        if (ku1Var.G3) {
            ku1Var.b2.getAdapter().U(null, 0, null, false, true);
            ku1Var.G3 = false;
            ku1Var.o0.Q("", true);
        }
        ku1Var.o0.setSearchFieldHint(md6.M0(ku1Var.t8() ? 2131745397 : 2131745365, null));
        ku1Var.l3.setVisibility(0);
        ImageView imageView2 = ku1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ku1Var.H3 = null;
        ku1Var.I3 = null;
    }

    @Override // p7
    public final void h() {
        int i;
        int i2;
        n57 n57Var;
        jlb jlbVar;
        ku1 ku1Var = this.b;
        ku1Var.L3 = false;
        ku1Var.yd();
        ku1Var.Ld();
        ImageView imageView = ku1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = ku1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (ku1Var.G3) {
            ku1Var.b2.getAdapter().U(null, 0, null, false, true);
            ku1Var.G3 = false;
        }
        ku1Var.b2.setReversed(false);
        ku1Var.b2.getAdapter().o0 = false;
        ku1Var.F5();
        ku1Var.H3 = null;
        ku1Var.I3 = null;
        ku1Var.N3 = null;
        ku1Var.o0.setSearchFieldHint(md6.M0(ku1Var.t8() ? 2131745397 : 2131745365, null));
        ku1Var.o0.setSearchFieldCaption(null);
        ku1Var.Qd.a(false, true);
        ku1Var.Rd.a(false, true);
        if (ku1Var.e0.O0() && TextUtils.isEmpty(ku1Var.e0.getSlowModeTimer()) && (((jlbVar = ku1Var.e) == null || lc2.q(jlbVar)) && !ku1Var.q8())) {
            t7 t7Var = ku1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            s6 s6Var = ku1Var.k0;
            if (s6Var != null) {
                s6Var.e(0);
            }
            jq2 jq2Var = ku1Var.j0;
            if (jq2Var != null) {
                jq2Var.b(true);
            }
            t7 t7Var2 = ku1Var.t0;
            if (t7Var2 != null && ku1Var.ta) {
                t7Var2.setVisibility(8);
            }
            s6 s6Var2 = ku1Var.u0;
            if (s6Var2 != null && ku1Var.ua) {
                s6Var2.e(8);
            }
            t7 t7Var3 = ku1Var.p0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(8);
            }
            t7 t7Var4 = ku1Var.q0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
        } else {
            t7 t7Var5 = ku1Var.n0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(0);
            }
            s6 s6Var3 = ku1Var.u0;
            if (s6Var3 != null && ku1Var.ua) {
                s6Var3.e(0);
            }
            t7 t7Var6 = ku1Var.p0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            t7 t7Var7 = ku1Var.t0;
            if (t7Var7 != null && ku1Var.ta) {
                t7Var7.setVisibility(0);
            }
            s6 s6Var4 = ku1Var.k0;
            if (s6Var4 != null) {
                s6Var4.e(8);
            }
            jq2 jq2Var2 = ku1Var.j0;
            if (jq2Var2 != null) {
                jq2Var2.b(false);
            }
        }
        if (ku1Var.J1 != null) {
            if (ku1Var.I1.a.getCurrentPosition() != 0) {
                ku1Var.I1.a.f(0, 0);
                ku1Var.L1 = true;
            } else {
                ku1Var.J1.h.clear();
            }
        }
        int i3 = ku1Var.k4;
        if (i3 == 3 || i3 == 8 || ((ku1Var.w4 == 0 && !hif.B(ku1Var.f)) || ((n57Var = ku1Var.q4) != null && n57Var.R1() < 10))) {
            ku1Var.o0.setVisibility(8);
        }
        ku1Var.v0 = false;
        ku1Var.Yd();
        ut6 mediaDataController = ku1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (ku1Var.h4 == 3) {
            i2 = ((e) ku1Var).currentAccount;
            ug5.a(i2).b(3).a();
        } else {
            i = ((e) ku1Var).currentAccount;
            ug5 a = ug5.a(i);
            a.b.a();
            a.c.a();
        }
        vd7 vd7Var = ku1Var.f4;
        if (vd7Var != null) {
            vd7Var.f();
        }
        ku1Var.ob();
        ku1Var.hd(false);
        ku1Var.Bd(0, true);
        ku1Var.be(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new cu1(this, (byte) 2));
        ofFloat.setInterpolator(q33.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ku1Var.Pd.a(false, true);
        ku1Var.Kd();
        ku1Var.J3 = null;
        ku1Var.Ld();
        ku1Var.yd();
        yr1 yr1Var = ku1Var.H1;
        if (yr1Var != null) {
            yr1Var.d.P(new l42((byte) 3));
            yr1Var.h = 0L;
            ku1Var.H1.g(false);
        }
        nr1 nr1Var = ku1Var.I1;
        if (nr1Var != null) {
            nr1Var.b(false);
        }
        ku1Var.Wb(false);
    }

    @Override // p7
    public final void i() {
        nr1 nr1Var;
        int i;
        ku1 ku1Var = this.b;
        char c = 1;
        ku1Var.L3 = true;
        ku1Var.yd();
        ku1Var.Ld();
        if (((ku1Var.w4 != 0 && ku1Var.k4 != 3) || hif.B(ku1Var.f)) && !ku1Var.td) {
            ku1Var.Ma(null);
        }
        if (ku1Var.p5) {
            ku1Var.saveKeyboardPositionBeforeTransition();
            if (!ku1Var.yb) {
                Activity parentActivity = ku1Var.getParentActivity();
                i = ((e) ku1Var).classGuid;
                pm.a3(parentActivity, i);
            }
            pm.i3(new ko1(this, (byte) 13), 500L);
            yh5 yh5Var = ku1Var.z2;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            yh5 yh5Var2 = ku1Var.B2;
            if (yh5Var2 != null) {
                yh5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new cu1(this, c == true ? 1 : 0));
        ofFloat.setInterpolator(q33.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        yr1 yr1Var = ku1Var.H1;
        if (yr1Var != null) {
            yr1Var.g(!ku1Var.yb && yr1Var.a() && ku1Var.N3 == null);
        }
        if (ku1Var.N3 == null || (nr1Var = ku1Var.I1) == null) {
            return;
        }
        int currentPosition = nr1Var.a.getCurrentPosition();
        byte b = ku1Var.K1;
        if (currentPosition != b) {
            ku1Var.I1.a.f(b, b);
        }
    }

    @Override // p7
    public final void j(ei4 ei4Var) {
        ku1 ku1Var = this.b;
        yr1 yr1Var = ku1Var.H1;
        if (yr1Var != null) {
            yr1Var.d.P(new l42((byte) 3));
            yr1Var.h = 0L;
        }
        ku1Var.J3 = null;
        ku1Var.Ld();
        ku1Var.yd();
        ku1Var.Wb(false);
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        int i3;
        int i4;
        ave aveVar;
        ku1 ku1Var = this.b;
        boolean z = false;
        r3 = false;
        r3 = false;
        boolean z2 = false;
        z = false;
        z = false;
        ku1Var.Id(0, 0, -1);
        String obj = editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : ku1Var.M3;
        ku1Var.M3 = obj;
        if (TextUtils.isEmpty(obj) || !(ku1Var.M3.startsWith("$") || ku1Var.M3.startsWith("#"))) {
            ku1Var.N3 = null;
            nr1 nr1Var = ku1Var.I1;
            if (nr1Var != null) {
                nr1Var.b(false);
                ku1Var.Kd();
            }
            nr1 nr1Var2 = ku1Var.I1;
            if (nr1Var2 != null && nr1Var2.a.getCurrentPosition() != 0) {
                ku1Var.I1.a.f(0, 0);
            }
        } else {
            ku1Var.k6();
            if (ku1Var.M3.contains("@")) {
                String str = ku1Var.M3;
                aveVar = ((e) ku1Var).resourceProvider;
                ku1Var.presentFragment(new lg5(str, aveVar));
                return;
            }
            if (ku1Var.N3 == null) {
                ku1Var.N3 = ku1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new cu1(this, z ? (byte) 1 : (byte) 0));
                ofFloat.setInterpolator(q33.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                yr1 yr1Var = ku1Var.H1;
                if (yr1Var != null) {
                    if (!ku1Var.yb && yr1Var.a() && ku1Var.N3 == null) {
                        z2 = true;
                    }
                    yr1Var.g(z2);
                }
            }
            ku1Var.N3 = ku1Var.M3;
            ku1Var.k5(true);
            i2 = ((e) ku1Var).currentAccount;
            ug5.a(i2).c(ku1Var.N3);
            ku1Var.M1.f.O(true);
            View currentView = ku1Var.J1.getCurrentView();
            if (ku1Var.h4 == 3) {
                i4 = ((e) ku1Var).currentAccount;
                ug5.a(i4).b(3).a();
            } else {
                i3 = ((e) ku1Var).currentAccount;
                ug5 a = ug5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof su1) {
                ((su1) currentView).a.Md(ku1Var.N3);
            }
            ku1Var.Kd();
            ku1Var.w2.e(true, true);
            ku1Var.Ec(true);
            z = true;
        }
        nr1 nr1Var3 = ku1Var.I1;
        if (nr1Var3 != null) {
            nr1Var3.b(z);
        }
        ut6 mediaDataController = ku1Var.getMediaDataController();
        String str2 = ku1Var.M3;
        long j = ku1Var.q6;
        long j2 = ku1Var.i7;
        i = ((e) ku1Var).classGuid;
        mediaDataController.b2(str2, j, j2, i, 0, ku1Var.w4, false, ku1Var.H3, ku1Var.I3, true, ku1Var.J3);
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        ku1 ku1Var = this.b;
        wn0 wn0Var = ku1Var.Rd;
        if (ku1Var.N3 == null) {
            ku1Var.Ec(false);
        }
        ku1Var.j6();
        if (ku1Var.G3) {
            ku1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, ku1Var.R6, true, true);
        } else if (ku1Var.H3 == null && ku1Var.I3 == null && ku1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), md6.M0(2131745295, null))) {
            ku1Var.m3.callOnClick();
        }
        if (ku1Var.N3 != null) {
            boolean z = editTextBoldCursor.length() == 0;
            if (z != wn0Var.f) {
                if (z) {
                    ku1Var.k6();
                }
                wn0Var.a(z, true);
                lr1 lr1Var = ku1Var.J1;
                if (lr1Var != null) {
                    lr1Var.E(0);
                }
                if (z) {
                    ku1Var.Ec(true);
                }
                ku1Var.hd(false);
            }
        }
    }

    @Override // p7
    public final boolean m() {
        return this.b.N3 == null;
    }
}
