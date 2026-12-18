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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class c32 implements qw0 {
    public ValueAnimator a;
    public final /* synthetic */ x42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ d42 e;

    public c32(d42 d42Var, x42 x42Var, String str, long j) {
        this.e = d42Var;
        this.b = x42Var;
        this.c = str;
        this.d = j;
    }

    @Override // qw0
    public final tt0 A() {
        return null;
    }

    @Override // qw0
    public final void b() {
        z();
    }

    @Override // qw0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // qw0
    public final boolean h() {
        int i = this.e.Q2;
        l47 d0 = l47.d0(i);
        long j = this.d;
        return d0.l(j) || ep7.s1(i).Y3.contains(Long.valueOf(j));
    }

    @Override // qw0
    public final void i(boolean z) {
        ImageView backButton = this.e.j2.getBackButton();
        int i = R.drawable.ic_close_white;
        cm.O3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // qw0
    public final void j() {
        z();
    }

    @Override // qw0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // qw0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // qw0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        d42 d42Var = this.e;
        int i = d42Var.Q2;
        e eVar = d42Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        x42 x42Var = this.b;
        p pVar = null;
        if (z) {
            ee eeVar = new ee(3, null, d42Var.getContext());
            eeVar.r(150L);
            afb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(eeVar, (byte) 5), new py1(x42Var, str, (byte) 4));
            cm.w1(x42Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ep7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            x42Var.V();
            cm.w1(x42Var);
            m98 m98Var = new m98(eVar.getParentActivity());
            m98Var.show();
            pVar.d1 = new df((Object) m98Var, (Object) x42Var, (Object) str, (byte) 21);
            pVar.c1 = d42Var.a;
            m98Var.c(pVar);
        }
    }

    @Override // qw0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        d42 d42Var = this.e;
        RadialProgressView radialProgressView = d42Var.J2;
        ko koVar = d42Var.L2;
        r32 r32Var = d42Var.K1;
        x42 x42Var = this.b;
        if (r32Var == x42Var) {
            if (x42Var.f0 || this.c != null) {
                koVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new cn(j, 1.4f, koVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    koVar.setText(spannableStringBuilder);
                } else {
                    koVar.setText(str);
                }
                koVar.setTextColor(i2);
                koVar.setEmojiColor(i2);
                boolean z5 = nx0.U0;
                koVar.setBackground(j6c.d0(i, lq2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (d42Var.K2 != z) {
                    d42Var.K2 = z;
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
                    duration.addUpdateListener(new h12(this, (byte) 2));
                    this.a.addListener(new s22(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (d42Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new s22(this, z3, b)).start();
                }
            }
        }
    }

    @Override // qw0
    public final void s() {
        r32 r32Var = this.e.K1;
        x42 x42Var = this.b;
        if (r32Var != x42Var || x42Var.a0.c) {
            return;
        }
        x42Var.V();
    }

    @Override // qw0
    public final void t(boolean z) {
        c8 c8Var = this.b.c0;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // qw0
    public final void u(int i, int i2, boolean z) {
        d42 d42Var = this.e;
        f6c f6cVar = d42Var.a;
        if (z) {
            i = -1;
        }
        x42 x42Var = this.b;
        x42Var.setCustomActionBarColorKey(i);
        if (d42Var.K1 != x42Var && d42Var.L1 != x42Var) {
            x42Var.setCustomActionBarBackground(i2);
            x42Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = d42Var.M4.b;
        ox0 ox0Var = new ox0();
        ox0Var.c(ox0Var.a, d42Var.e1 ? i3 : 0, f6cVar);
        d42Var.e1 = z;
        ox0Var.c(ox0Var.b, z ? i2 : 0, f6cVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(i83.f);
        duration.addUpdateListener(new r22(this, i3, i2, x42Var, z, ox0Var));
        duration.start();
    }

    @Override // qw0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        d42 d42Var = this.e;
        if (isEmpty) {
            e eVar = d42Var.n1;
            if (eVar instanceof zw1) {
                ((zw1) eVar).d0.setFieldText("@" + muc.p(user) + " " + str);
            }
            d42Var.V(true);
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
        bp3 bp3Var = new bp3(bundle);
        m98 m98Var = new m98(d42Var.getContext());
        bp3Var.H2 = new ou((Object) this, (Object) user, (Object) m98Var, str, (byte) 5);
        m98Var.show();
        m98Var.c(bp3Var);
    }

    @Override // qw0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // qw0
    public final void z() {
        d42 d42Var = this.e;
        if (d42Var.K1 != this.b) {
            return;
        }
        d42Var.u(false, false);
        d42Var.dismiss();
        cm.g3(new vc((byte) 10), 150L);
    }

    @Override // qw0
    public final void a() {
    }

    @Override // qw0
    public final void c() {
    }

    @Override // qw0
    public final void d(TLRPC.Document document) {
    }

    @Override // qw0
    public final void e(String str) {
    }

    @Override // qw0
    public final void f(ArrayList arrayList) {
    }

    @Override // qw0
    public final void p(boolean z) {
    }

    @Override // qw0
    public final void r(int i) {
    }

    @Override // qw0
    public final void w(boolean z) {
    }

    @Override // qw0
    public final void x(int i) {
    }

    @Override // qw0
    public final void o(int i, boolean z) {
    }

    @Override // qw0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
