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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v12 implements sv0 {
    public ValueAnimator a;
    public final /* synthetic */ r32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ w22 e;

    public v12(w22 w22Var, r32 r32Var, String str, long j) {
        this.e = w22Var;
        this.b = r32Var;
        this.c = str;
        this.d = j;
    }

    @Override // sv0
    public final us0 A() {
        return null;
    }

    @Override // sv0
    public final void b() {
        z();
    }

    @Override // sv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // sv0
    public final boolean h() {
        int i = this.e.N2;
        gw6 d0 = gw6.d0(i);
        long j = this.d;
        return d0.l(j) || yg7.s1(i).T3.contains(Long.valueOf(j));
    }

    @Override // sv0
    public final void i(boolean z) {
        ImageView backButton = this.e.g2.getBackButton();
        int i = R.drawable.ic_close_white;
        ol.M3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // sv0
    public final void j() {
        z();
    }

    @Override // sv0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // sv0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // sv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        w22 w22Var = this.e;
        int i = w22Var.N2;
        e eVar = w22Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        r32 r32Var = this.b;
        p pVar = null;
        if (z) {
            pd pdVar = new pd(3, null, w22Var.getContext());
            pdVar.q(150L);
            b3b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new bd(pdVar, (byte) 4), new ty1(r32Var, str, (byte) 3));
            ol.u1(r32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            yg7.s1(i).i4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            r32Var.V();
            ol.u1(r32Var);
            iz7 iz7Var = new iz7(eVar.getParentActivity());
            iz7Var.show();
            pVar.a1 = new pe((Object) iz7Var, (Object) r32Var, (Object) str, (byte) 21);
            pVar.Z0 = w22Var.a;
            iz7Var.c(pVar);
        }
    }

    @Override // sv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        w22 w22Var = this.e;
        RadialProgressView radialProgressView = w22Var.G2;
        un unVar = w22Var.I2;
        k22 k22Var = w22Var.H1;
        r32 r32Var = this.b;
        if (k22Var == r32Var) {
            if (r32Var.c0 || this.c != null) {
                unVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new om(j, 1.4f, unVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    unVar.setText(spannableStringBuilder);
                } else {
                    unVar.setText(str);
                }
                unVar.setTextColor(i2);
                unVar.setEmojiColor(i2);
                boolean z5 = ow0.R0;
                unVar.setBackground(wtb.g0(i, lo2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (w22Var.H2 != z) {
                    w22Var.H2 = z;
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
                    duration.addUpdateListener(new gt1(this, (byte) 2));
                    this.a.addListener(new l12(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (w22Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new l12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // sv0
    public final void s() {
        k22 k22Var = this.e.H1;
        r32 r32Var = this.b;
        if (k22Var != r32Var || r32Var.U.c) {
            return;
        }
        r32Var.V();
    }

    @Override // sv0
    public final void t(boolean z) {
        a8 a8Var = this.b.W;
        if (a8Var != null) {
            a8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // sv0
    public final void u(int i, int i2, boolean z) {
        w22 w22Var = this.e;
        rtb rtbVar = w22Var.a;
        if (z) {
            i = -1;
        }
        r32 r32Var = this.b;
        r32Var.setCustomActionBarColorKey(i);
        if (w22Var.H1 != r32Var && w22Var.I1 != r32Var) {
            r32Var.setCustomActionBarBackground(i2);
            r32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = w22Var.J4.b;
        pw0 pw0Var = new pw0();
        pw0Var.c(pw0Var.a, w22Var.b1 ? i3 : 0, rtbVar);
        w22Var.b1 = z;
        pw0Var.c(pw0Var.b, z ? i2 : 0, rtbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(j63.f);
        duration.addUpdateListener(new k12(this, i3, i2, r32Var, z, pw0Var));
        duration.start();
    }

    @Override // sv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        w22 w22Var = this.e;
        if (isEmpty) {
            e eVar = w22Var.k1;
            if (eVar instanceof bw1) {
                ((bw1) eVar).a0.setFieldText("@" + lhc.p(user) + " " + str);
            }
            w22Var.W(true);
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
        rl3 rl3Var = new rl3(bundle);
        iz7 iz7Var = new iz7(w22Var.getContext());
        rl3Var.E2 = new au((Object) this, (Object) user, (Object) iz7Var, str, (byte) 5);
        iz7Var.show();
        iz7Var.c(rl3Var);
    }

    @Override // sv0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // sv0
    public final void z() {
        w22 w22Var = this.e;
        if (w22Var.H1 != this.b) {
            return;
        }
        w22Var.u(false, false);
        w22Var.dismiss();
        ol.e3(new rc((byte) 10), 150L);
    }

    @Override // sv0
    public final void a() {
    }

    @Override // sv0
    public final void c() {
    }

    @Override // sv0
    public final void d(TLRPC.Document document) {
    }

    @Override // sv0
    public final void e(String str) {
    }

    @Override // sv0
    public final void f(ArrayList arrayList) {
    }

    @Override // sv0
    public final void p(boolean z) {
    }

    @Override // sv0
    public final void r(int i) {
    }

    @Override // sv0
    public final void w(boolean z) {
    }

    @Override // sv0
    public final void x(int i) {
    }

    @Override // sv0
    public final void o(int i, boolean z) {
    }

    @Override // sv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
