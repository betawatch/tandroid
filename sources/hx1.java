// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hx1 extends p7 {
    public float a;
    public final /* synthetic */ qx1 b;

    public hx1(qx1 qx1Var) {
        this.b = qx1Var;
    }

    @Override // p7
    public final boolean a() {
        return this.b.N3 == null;
    }

    @Override // p7
    public final boolean b() {
        qx1 qx1Var = this.b;
        if (!qx1Var.Rd.f) {
            if (qx1Var.N3 != null && qx1Var.I1 != null) {
                View currentView = qx1Var.J1.getCurrentView();
                qx1 qx1Var2 = currentView instanceof zx1 ? ((zx1) currentView).a : qx1Var;
                if (!qx1Var2.Pd.f) {
                    qx1Var2.Cc(true);
                    return false;
                }
                int currentPosition = qx1Var.I1.a.getCurrentPosition();
                byte b = qx1Var.K1;
                if (currentPosition != b) {
                    qx1Var.I1.a.f(b, b);
                    return false;
                }
            } else if (qx1Var.Pd.f) {
                qx1Var.Cc(false);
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
        qx1 qx1Var = this.b;
        qx1Var.j6();
        if (qx1Var.H3 != null || qx1Var.I3 != null) {
            ImageView imageView = qx1Var.m3;
            if (imageView != null) {
                imageView.callOnClick();
                return;
            }
            return;
        }
        if (qx1Var.G3) {
            qx1Var.b2.getAdapter().U(null, 0, null, false, true);
            qx1Var.G3 = false;
            qx1Var.o0.P("", true);
        }
        qx1Var.o0.setSearchFieldHint(oo6.M0(qx1Var.t8() ? 2131745430 : 2131745398, null));
        qx1Var.l3.setVisibility(0);
        ImageView imageView2 = qx1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        qx1Var.H3 = null;
        qx1Var.I3 = null;
    }

    @Override // p7
    public final void h() {
        int i;
        int i2;
        hh7 hh7Var;
        TLRPC.Chat chat;
        qx1 qx1Var = this.b;
        qx1Var.L3 = false;
        qx1Var.wd();
        qx1Var.Jd();
        ImageView imageView = qx1Var.l3;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = qx1Var.m3;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        if (qx1Var.G3) {
            qx1Var.b2.getAdapter().U(null, 0, null, false, true);
            qx1Var.G3 = false;
        }
        qx1Var.b2.setReversed(false);
        qx1Var.b2.getAdapter().o0 = false;
        qx1Var.F5();
        qx1Var.H3 = null;
        qx1Var.I3 = null;
        qx1Var.N3 = null;
        qx1Var.o0.setSearchFieldHint(oo6.M0(qx1Var.t8() ? 2131745430 : 2131745398, null));
        qx1Var.o0.setSearchFieldCaption(null);
        qx1Var.Qd.a(false, true);
        qx1Var.Rd.a(false, true);
        if (qx1Var.e0.O0() && TextUtils.isEmpty(qx1Var.e0.getSlowModeTimer()) && (((chat = qx1Var.e) == null || xg2.q(chat)) && !qx1Var.q8())) {
            t7 t7Var = qx1Var.n0;
            if (t7Var != null) {
                t7Var.setVisibility(8);
            }
            r6 r6Var = qx1Var.k0;
            if (r6Var != null) {
                r6Var.e(0);
            }
            iv2 iv2Var = qx1Var.j0;
            if (iv2Var != null) {
                iv2Var.b(true);
            }
            t7 t7Var2 = qx1Var.t0;
            if (t7Var2 != null && qx1Var.ta) {
                t7Var2.setVisibility(8);
            }
            r6 r6Var2 = qx1Var.u0;
            if (r6Var2 != null && qx1Var.ua) {
                r6Var2.e(8);
            }
            t7 t7Var3 = qx1Var.p0;
            if (t7Var3 != null) {
                t7Var3.setVisibility(8);
            }
            t7 t7Var4 = qx1Var.q0;
            if (t7Var4 != null) {
                t7Var4.setVisibility(8);
            }
        } else {
            t7 t7Var5 = qx1Var.n0;
            if (t7Var5 != null) {
                t7Var5.setVisibility(0);
            }
            r6 r6Var3 = qx1Var.u0;
            if (r6Var3 != null && qx1Var.ua) {
                r6Var3.e(0);
            }
            t7 t7Var6 = qx1Var.p0;
            if (t7Var6 != null) {
                t7Var6.setVisibility(0);
            }
            t7 t7Var7 = qx1Var.t0;
            if (t7Var7 != null && qx1Var.ta) {
                t7Var7.setVisibility(0);
            }
            r6 r6Var4 = qx1Var.k0;
            if (r6Var4 != null) {
                r6Var4.e(8);
            }
            iv2 iv2Var2 = qx1Var.j0;
            if (iv2Var2 != null) {
                iv2Var2.b(false);
            }
        }
        if (qx1Var.J1 != null) {
            if (qx1Var.I1.a.getCurrentPosition() != 0) {
                qx1Var.I1.a.f(0, 0);
                qx1Var.L1 = true;
            } else {
                qx1Var.J1.h.clear();
            }
        }
        int i3 = qx1Var.k4;
        if (i3 == 3 || i3 == 8 || ((qx1Var.w4 == 0 && !nee.B(qx1Var.f)) || ((hh7Var = qx1Var.q4) != null && hh7Var.Q1() < 10))) {
            qx1Var.o0.setVisibility(8);
        }
        qx1Var.v0 = false;
        qx1Var.Wd();
        c57 mediaDataController = qx1Var.getMediaDataController();
        mediaDataController.c1.clear();
        mediaDataController.d1.clear();
        mediaDataController.e1.clear();
        if (qx1Var.h4 == 3) {
            i2 = ((e) qx1Var).currentAccount;
            dr5.a(i2).b(3).a();
        } else {
            i = ((e) qx1Var).currentAccount;
            dr5 a = dr5.a(i);
            a.b.a();
            a.c.a();
        }
        aq7 aq7Var = qx1Var.f4;
        if (aq7Var != null) {
            aq7Var.f();
        }
        qx1Var.ob();
        qx1Var.fd(false);
        qx1Var.zd(0, true);
        qx1Var.Zd(false);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 0.0f);
        ofFloat.addUpdateListener(new gx1(this, (byte) 2));
        ofFloat.setInterpolator(c93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        qx1Var.Pd.a(false, true);
        qx1Var.Id();
        qx1Var.J3 = null;
        qx1Var.Jd();
        qx1Var.wd();
        ou1 ou1Var = qx1Var.H1;
        if (ou1Var != null) {
            ou1Var.d.P(new a82((byte) 2));
            ou1Var.h = 0L;
            qx1Var.H1.g(false);
        }
        bu1 bu1Var = qx1Var.I1;
        if (bu1Var != null) {
            bu1Var.b(false);
        }
        qx1Var.Wb(false);
    }

    @Override // p7
    public final void i() {
        bu1 bu1Var;
        int i;
        qx1 qx1Var = this.b;
        qx1Var.L3 = true;
        qx1Var.wd();
        qx1Var.Jd();
        if (((qx1Var.w4 != 0 && qx1Var.k4 != 3) || nee.B(qx1Var.f)) && !qx1Var.td) {
            qx1Var.Ma(null);
        }
        if (qx1Var.p5) {
            qx1Var.saveKeyboardPositionBeforeTransition();
            if (!qx1Var.yb) {
                Activity parentActivity = qx1Var.getParentActivity();
                i = ((e) qx1Var).classGuid;
                an.a3(parentActivity, i);
            }
            an.i3(new sq1(this, (byte) 13), 500L);
            ls5 ls5Var = qx1Var.z2;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            ls5 ls5Var2 = qx1Var.B2;
            if (ls5Var2 != null) {
                ls5Var2.f(true);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
        ofFloat.addUpdateListener(new gx1(this, (byte) 1));
        ofFloat.setInterpolator(c93.h);
        ofFloat.setDuration(320L);
        ofFloat.start();
        ou1 ou1Var = qx1Var.H1;
        if (ou1Var != null) {
            ou1Var.g(!qx1Var.yb && ou1Var.a() && qx1Var.N3 == null);
        }
        if (qx1Var.N3 == null || (bu1Var = qx1Var.I1) == null) {
            return;
        }
        int currentPosition = bu1Var.a.getCurrentPosition();
        byte b = qx1Var.K1;
        if (currentPosition != b) {
            qx1Var.I1.a.f(b, b);
        }
    }

    @Override // p7
    public final void j(dq4 dq4Var) {
        qx1 qx1Var = this.b;
        ou1 ou1Var = qx1Var.H1;
        if (ou1Var != null) {
            ou1Var.d.P(new a82((byte) 2));
            ou1Var.h = 0L;
        }
        qx1Var.J3 = null;
        qx1Var.Jd();
        qx1Var.wd();
        qx1Var.Wb(false);
    }

    @Override // p7
    public final void k(EditTextBoldCursor editTextBoldCursor) {
        int i;
        int i2;
        int i3;
        int i4;
        bqd bqdVar;
        qx1 qx1Var = this.b;
        boolean z = false;
        qx1Var.Gd(0, 0, -1);
        String obj = editTextBoldCursor != null ? editTextBoldCursor.getText().toString() : qx1Var.M3;
        qx1Var.M3 = obj;
        if (TextUtils.isEmpty(obj) || !(qx1Var.M3.startsWith("$") || qx1Var.M3.startsWith("#"))) {
            qx1Var.N3 = null;
            bu1 bu1Var = qx1Var.I1;
            if (bu1Var != null) {
                bu1Var.b(false);
                qx1Var.Id();
            }
            bu1 bu1Var2 = qx1Var.I1;
            if (bu1Var2 != null && bu1Var2.a.getCurrentPosition() != 0) {
                qx1Var.I1.a.f(0, 0);
            }
        } else {
            qx1Var.k6();
            if (qx1Var.M3.contains("@")) {
                String str = qx1Var.M3;
                bqdVar = ((e) qx1Var).resourceProvider;
                qx1Var.presentFragment(new uq5(str, bqdVar));
                return;
            }
            if (qx1Var.N3 == null) {
                qx1Var.N3 = qx1Var.M3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.a, 1.0f);
                ofFloat.addUpdateListener(new gx1(this, (byte) 0));
                ofFloat.setInterpolator(c93.h);
                ofFloat.setDuration(320L);
                ofFloat.start();
                ou1 ou1Var = qx1Var.H1;
                if (ou1Var != null) {
                    if (!qx1Var.yb && ou1Var.a() && qx1Var.N3 == null) {
                        z = true;
                    }
                    ou1Var.g(z);
                }
            }
            qx1Var.N3 = qx1Var.M3;
            qx1Var.k5(true);
            i2 = ((e) qx1Var).currentAccount;
            dr5.a(i2).c(qx1Var.N3);
            qx1Var.M1.f.O(true);
            View currentView = qx1Var.J1.getCurrentView();
            if (qx1Var.h4 == 3) {
                i4 = ((e) qx1Var).currentAccount;
                dr5.a(i4).b(3).a();
            } else {
                i3 = ((e) qx1Var).currentAccount;
                dr5 a = dr5.a(i3);
                a.b.a();
                a.c.a();
            }
            if (currentView instanceof zx1) {
                ((zx1) currentView).a.Kd(qx1Var.N3);
            }
            qx1Var.Id();
            qx1Var.w2.e(true, true);
            qx1Var.Cc(true);
            z = true;
        }
        bu1 bu1Var3 = qx1Var.I1;
        if (bu1Var3 != null) {
            bu1Var3.b(z);
        }
        c57 mediaDataController = qx1Var.getMediaDataController();
        String str2 = qx1Var.M3;
        long j = qx1Var.q6;
        long j2 = qx1Var.i7;
        i = ((e) qx1Var).classGuid;
        mediaDataController.b2(str2, j, j2, i, 0, qx1Var.w4, false, qx1Var.H3, qx1Var.I3, true, qx1Var.J3);
    }

    @Override // p7
    public final void l(EditTextBoldCursor editTextBoldCursor) {
        qx1 qx1Var = this.b;
        bp0 bp0Var = qx1Var.Rd;
        if (qx1Var.N3 == null) {
            qx1Var.Cc(false);
        }
        qx1Var.j6();
        if (qx1Var.G3) {
            qx1Var.b2.getAdapter().U("@" + editTextBoldCursor.getText().toString(), 0, qx1Var.R6, true, true);
        } else if (qx1Var.H3 == null && qx1Var.I3 == null && qx1Var.m3 != null && TextUtils.equals(editTextBoldCursor.getText(), oo6.M0(2131745328, null))) {
            qx1Var.m3.callOnClick();
        }
        if (qx1Var.N3 != null) {
            boolean z = editTextBoldCursor.length() == 0;
            if (z != bp0Var.f) {
                if (z) {
                    qx1Var.k6();
                }
                bp0Var.a(z, true);
                yt1 yt1Var = qx1Var.J1;
                if (yt1Var != null) {
                    yt1Var.E(0);
                }
                if (z) {
                    qx1Var.Cc(true);
                }
                qx1Var.fd(false);
            }
        }
    }

    @Override // p7
    public final boolean m() {
        return this.b.N3 == null;
    }
}
