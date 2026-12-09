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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e22 implements dw0 {
    public ValueAnimator a;
    public final /* synthetic */ a42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ f32 e;

    public e22(f32 f32Var, a42 a42Var, String str, long j) {
        this.e = f32Var;
        this.b = a42Var;
        this.c = str;
        this.d = j;
    }

    @Override // dw0
    public final ft0 A() {
        return null;
    }

    @Override // dw0
    public final void b() {
        z();
    }

    @Override // dw0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // dw0
    public final boolean h() {
        int i = this.e.N2;
        dy6 d0 = dy6.d0(i);
        long j = this.d;
        return d0.l(j) || xi7.s1(i).V3.contains(Long.valueOf(j));
    }

    @Override // dw0
    public final void i(boolean z) {
        ImageView backButton = this.e.g2.getBackButton();
        int i = R.drawable.ic_close_white;
        bm.O3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // dw0
    public final void j() {
        z();
    }

    @Override // dw0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // dw0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // dw0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        f32 f32Var = this.e;
        int i = f32Var.N2;
        e eVar = f32Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        a42 a42Var = this.b;
        p pVar = null;
        if (z) {
            de deVar = new de(3, null, f32Var.getContext());
            deVar.r(150L);
            s5b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 5), new xx1(a42Var, str, (byte) 4));
            bm.w1(a42Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            xi7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            a42Var.V();
            bm.w1(a42Var);
            d28 d28Var = new d28(eVar.getParentActivity());
            d28Var.show();
            pVar.a1 = new cf((Object) d28Var, (Object) a42Var, (Object) str, (byte) 21);
            pVar.Z0 = f32Var.a;
            d28Var.c(pVar);
        }
    }

    @Override // dw0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        f32 f32Var = this.e;
        RadialProgressView radialProgressView = f32Var.G2;
        io ioVar = f32Var.I2;
        t22 t22Var = f32Var.H1;
        a42 a42Var = this.b;
        if (t22Var == a42Var) {
            if (a42Var.c0 || this.c != null) {
                ioVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new bn(j, 1.4f, ioVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    ioVar.setText(spannableStringBuilder);
                } else {
                    ioVar.setText(str);
                }
                ioVar.setTextColor(i2);
                ioVar.setEmojiColor(i2);
                boolean z5 = zw0.R0;
                ioVar.setBackground(nwb.g0(i, vo2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (f32Var.H2 != z) {
                    f32Var.H2 = z;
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
                    duration.addUpdateListener(new eq1(this, (byte) 3));
                    this.a.addListener(new u12(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (f32Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new u12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // dw0
    public final void s() {
        t22 t22Var = this.e.H1;
        a42 a42Var = this.b;
        if (t22Var != a42Var || a42Var.U.c) {
            return;
        }
        a42Var.V();
    }

    @Override // dw0
    public final void t(boolean z) {
        c8 c8Var = this.b.W;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // dw0
    public final void u(int i, int i2, boolean z) {
        f32 f32Var = this.e;
        iwb iwbVar = f32Var.a;
        if (z) {
            i = -1;
        }
        a42 a42Var = this.b;
        a42Var.setCustomActionBarColorKey(i);
        if (f32Var.H1 != a42Var && f32Var.I1 != a42Var) {
            a42Var.setCustomActionBarBackground(i2);
            a42Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = f32Var.J4.b;
        ax0 ax0Var = new ax0();
        ax0Var.c(ax0Var.a, f32Var.b1 ? i3 : 0, iwbVar);
        f32Var.b1 = z;
        ax0Var.c(ax0Var.b, z ? i2 : 0, iwbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(t63.f);
        duration.addUpdateListener(new t12(this, i3, i2, a42Var, z, ax0Var));
        duration.start();
    }

    @Override // dw0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        f32 f32Var = this.e;
        if (isEmpty) {
            e eVar = f32Var.k1;
            if (eVar instanceof kw1) {
                ((kw1) eVar).a0.setFieldText("@" + bkc.p(user) + " " + str);
            }
            f32Var.W(true);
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
        bm3 bm3Var = new bm3(bundle);
        d28 d28Var = new d28(f32Var.getContext());
        bm3Var.E2 = new lu((Object) this, (Object) user, (Object) d28Var, str, (byte) 5);
        d28Var.show();
        d28Var.c(bm3Var);
    }

    @Override // dw0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // dw0
    public final void z() {
        f32 f32Var = this.e;
        if (f32Var.H1 != this.b) {
            return;
        }
        f32Var.v(false, false);
        f32Var.dismiss();
        bm.g3(new vc((byte) 10), 150L);
    }

    @Override // dw0
    public final void a() {
    }

    @Override // dw0
    public final void c() {
    }

    @Override // dw0
    public final void d(TLRPC.Document document) {
    }

    @Override // dw0
    public final void e(String str) {
    }

    @Override // dw0
    public final void f(ArrayList arrayList) {
    }

    @Override // dw0
    public final void p(boolean z) {
    }

    @Override // dw0
    public final void r(int i) {
    }

    @Override // dw0
    public final void w(boolean z) {
    }

    @Override // dw0
    public final void x(int i) {
    }

    @Override // dw0
    public final void o(int i, boolean z) {
    }

    @Override // dw0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
