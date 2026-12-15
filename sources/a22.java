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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a22 implements cw0 {
    public ValueAnimator a;
    public final /* synthetic */ w32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ b32 e;

    public a22(b32 b32Var, w32 w32Var, String str, long j) {
        this.e = b32Var;
        this.b = w32Var;
        this.c = str;
        this.d = j;
    }

    @Override // cw0
    public final ft0 A() {
        return null;
    }

    @Override // cw0
    public final void b() {
        z();
    }

    @Override // cw0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // cw0
    public final boolean h() {
        int i = this.e.N2;
        py6 d0 = py6.d0(i);
        long j = this.d;
        return d0.l(j) || lj7.s1(i).V3.contains(Long.valueOf(j));
    }

    @Override // cw0
    public final void i(boolean z) {
        ImageView backButton = this.e.g2.getBackButton();
        int i = R.drawable.ic_close_white;
        bm.O3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // cw0
    public final void j() {
        z();
    }

    @Override // cw0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // cw0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // cw0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        b32 b32Var = this.e;
        int i = b32Var.N2;
        e eVar = b32Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        w32 w32Var = this.b;
        p pVar = null;
        if (z) {
            de deVar = new de(3, null, b32Var.getContext());
            deVar.r(150L);
            d7b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 5), new ux1(w32Var, str, (byte) 4));
            bm.w1(w32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            lj7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            w32Var.W();
            bm.w1(w32Var);
            y28 y28Var = new y28(eVar.getParentActivity());
            y28Var.show();
            pVar.a1 = new cf((Object) y28Var, (Object) w32Var, (Object) str, (byte) 21);
            pVar.Z0 = b32Var.a;
            y28Var.c(pVar);
        }
    }

    @Override // cw0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        b32 b32Var = this.e;
        RadialProgressView radialProgressView = b32Var.G2;
        jo joVar = b32Var.I2;
        p22 p22Var = b32Var.H1;
        w32 w32Var = this.b;
        if (p22Var == w32Var) {
            if (w32Var.c0 || this.c != null) {
                joVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new bn(j, 1.4f, joVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    joVar.setText(spannableStringBuilder);
                } else {
                    joVar.setText(str);
                }
                joVar.setTextColor(i2);
                joVar.setEmojiColor(i2);
                boolean z5 = zw0.R0;
                joVar.setBackground(cyb.d0(i, hp2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (b32Var.H2 != z) {
                    b32Var.H2 = z;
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
                    duration.addUpdateListener(new h02(this, (byte) 1));
                    this.a.addListener(new q12(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (b32Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new q12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // cw0
    public final void s() {
        p22 p22Var = this.e.H1;
        w32 w32Var = this.b;
        if (p22Var != w32Var || w32Var.U.c) {
            return;
        }
        w32Var.W();
    }

    @Override // cw0
    public final void t(boolean z) {
        c8 c8Var = this.b.W;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // cw0
    public final void u(int i, int i2, boolean z) {
        b32 b32Var = this.e;
        yxb yxbVar = b32Var.a;
        if (z) {
            i = -1;
        }
        w32 w32Var = this.b;
        w32Var.setCustomActionBarColorKey(i);
        if (b32Var.H1 != w32Var && b32Var.I1 != w32Var) {
            w32Var.setCustomActionBarBackground(i2);
            w32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = b32Var.J4.b;
        ax0 ax0Var = new ax0();
        ax0Var.c(ax0Var.a, b32Var.b1 ? i3 : 0, yxbVar);
        b32Var.b1 = z;
        ax0Var.c(ax0Var.b, z ? i2 : 0, yxbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(f73.f);
        duration.addUpdateListener(new p12(this, i3, i2, w32Var, z, ax0Var));
        duration.start();
    }

    @Override // cw0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        b32 b32Var = this.e;
        if (isEmpty) {
            e eVar = b32Var.k1;
            if (eVar instanceof gw1) {
                ((gw1) eVar).a0.setFieldText("@" + rlc.p(user) + " " + str);
            }
            b32Var.W(true);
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
        om3 om3Var = new om3(bundle);
        y28 y28Var = new y28(b32Var.getContext());
        om3Var.E2 = new mu((Object) this, (Object) user, (Object) y28Var, str, (byte) 5);
        y28Var.show();
        y28Var.c(om3Var);
    }

    @Override // cw0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // cw0
    public final void z() {
        b32 b32Var = this.e;
        if (b32Var.H1 != this.b) {
            return;
        }
        b32Var.v(false, false);
        b32Var.dismiss();
        bm.g3(new vc((byte) 10), 150L);
    }

    @Override // cw0
    public final void a() {
    }

    @Override // cw0
    public final void c() {
    }

    @Override // cw0
    public final void d(TLRPC.Document document) {
    }

    @Override // cw0
    public final void e(String str) {
    }

    @Override // cw0
    public final void f(ArrayList arrayList) {
    }

    @Override // cw0
    public final void p(boolean z) {
    }

    @Override // cw0
    public final void r(int i) {
    }

    @Override // cw0
    public final void w(boolean z) {
    }

    @Override // cw0
    public final void x(int i) {
    }

    @Override // cw0
    public final void o(int i, boolean z) {
    }

    @Override // cw0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
