// default package

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i12 implements gv0 {
    public ValueAnimator a;
    public final /* synthetic */ e32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ j22 e;

    public i12(j22 j22Var, e32 e32Var, String str, long j) {
        this.e = j22Var;
        this.b = e32Var;
        this.c = str;
        this.d = j;
    }

    @Override // gv0
    public final is0 A() {
        return null;
    }

    @Override // gv0
    public final void b() {
        z();
    }

    @Override // gv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // gv0
    public final boolean h() {
        int i = this.e.N2;
        ov6 d0 = ov6.d0(i);
        long j = this.d;
        return d0.l(j) || fg7.s1(i).T3.contains(Long.valueOf(j));
    }

    @Override // gv0
    public final void i(boolean z) {
        ImageView backButton = this.e.g2.getBackButton();
        int i = R.drawable.ic_close_white;
        gl.M3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // gv0
    public final void j() {
        z();
    }

    @Override // gv0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // gv0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // gv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        j22 j22Var = this.e;
        int i = j22Var.N2;
        e eVar = j22Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        e32 e32Var = this.b;
        p pVar = null;
        if (z) {
            hd hdVar = new hd(3, null, j22Var.getContext());
            hdVar.q(150L);
            i2b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new tc(hdVar, (byte) 4), new gy1(e32Var, str, (byte) 3));
            gl.u1(e32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            fg7.s1(i).j4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            e32Var.V();
            gl.u1(e32Var);
            sy7 sy7Var = new sy7(eVar.getParentActivity());
            sy7Var.show();
            pVar.a1 = new he((Object) sy7Var, (Object) e32Var, (Object) str, (byte) 21);
            pVar.Z0 = j22Var.a;
            sy7Var.c(pVar);
        }
    }

    @Override // gv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        j22 j22Var = this.e;
        RadialProgressView radialProgressView = j22Var.G2;
        hn hnVar = j22Var.I2;
        x12 x12Var = j22Var.H1;
        e32 e32Var = this.b;
        if (x12Var == e32Var) {
            if (e32Var.c0 || this.c != null) {
                hnVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new gm(j, 1.4f, hnVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    hnVar.setText(spannableStringBuilder);
                } else {
                    hnVar.setText(str);
                }
                hnVar.setTextColor(i2);
                hnVar.setEmojiColor(i2);
                boolean z5 = cw0.R0;
                hnVar.setBackground(ctb.g0(i, yn2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (j22Var.H2 != z) {
                    j22Var.H2 = z;
                    ValueAnimator valueAnimator = this.a;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f2 = 0.0f;
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                        f2 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
                    this.a = duration;
                    duration.addUpdateListener(new ts1(this, (byte) 2));
                    this.a.addListener(new y02(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (j22Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new y02(this, z3, b)).start();
                }
            }
        }
    }

    @Override // gv0
    public final void s() {
        x12 x12Var = this.e.H1;
        e32 e32Var = this.b;
        if (x12Var != e32Var || e32Var.U.c) {
            return;
        }
        e32Var.V();
    }

    @Override // gv0
    public final void t(boolean z) {
        a8 a8Var = this.b.W;
        if (a8Var != null) {
            a8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // gv0
    public final void u(int i, int i2, boolean z) {
        j22 j22Var = this.e;
        ysb ysbVar = j22Var.a;
        if (z) {
            i = -1;
        }
        e32 e32Var = this.b;
        e32Var.setCustomActionBarColorKey(i);
        if (j22Var.H1 != e32Var && j22Var.I1 != e32Var) {
            e32Var.setCustomActionBarBackground(i2);
            e32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = j22Var.J4.b;
        dw0 dw0Var = new dw0();
        dw0Var.c(dw0Var.a, j22Var.b1 ? i3 : 0, ysbVar);
        j22Var.b1 = z;
        dw0Var.c(dw0Var.b, z ? i2 : 0, ysbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(q53.f);
        duration.addUpdateListener(new x02(this, i3, i2, e32Var, z, dw0Var));
        duration.start();
    }

    @Override // gv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        j22 j22Var = this.e;
        if (isEmpty) {
            e eVar = j22Var.k1;
            if (eVar instanceof ov1) {
                ((ov1) eVar).a0.setFieldText("@" + ogc.p(user) + " " + str);
            }
            j22Var.W(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        yk3 yk3Var = new yk3(bundle);
        sy7 sy7Var = new sy7(j22Var.getContext());
        yk3Var.E2 = new nt((Object) this, (Object) user, (Object) sy7Var, str, (byte) 5);
        sy7Var.show();
        sy7Var.c(yk3Var);
    }

    @Override // gv0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // gv0
    public final void z() {
        j22 j22Var = this.e;
        if (j22Var.H1 != this.b) {
            return;
        }
        j22Var.u(false, false);
        j22Var.dismiss();
        gl.e3(new jc((byte) 10), 150L);
    }

    @Override // gv0
    public final void a() {
    }

    @Override // gv0
    public final void c() {
    }

    @Override // gv0
    public final void d(TLRPC.Document document) {
    }

    @Override // gv0
    public final void e(String str) {
    }

    @Override // gv0
    public final void f(ArrayList arrayList) {
    }

    @Override // gv0
    public final void p(boolean z) {
    }

    @Override // gv0
    public final void r(int i) {
    }

    @Override // gv0
    public final void w(boolean z) {
    }

    @Override // gv0
    public final void x(int i) {
    }

    @Override // gv0
    public final void o(int i, boolean z) {
    }

    @Override // gv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
