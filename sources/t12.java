// default package

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class t12 implements uv0 {
    public ValueAnimator a;
    public final /* synthetic */ k32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ o22 e;

    public t12(o22 o22Var, k32 k32Var, String str, long j) {
        this.e = o22Var;
        this.b = k32Var;
        this.c = str;
        this.d = j;
    }

    @Override // uv0
    public final xs0 A() {
        return null;
    }

    @Override // uv0
    public final void b() {
        z();
    }

    @Override // uv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // uv0
    public final boolean h() {
        int i = this.e.G3;
        iu6 d0 = iu6.d0(i);
        long j = this.d;
        return d0.l(j) || ye7.t1(i).T3.contains(Long.valueOf(j));
    }

    @Override // uv0
    public final void i(boolean z) {
        hm.L3(this.e.U2.getBackButton(), z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
    }

    @Override // uv0
    public final void j() {
        z();
    }

    @Override // uv0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // uv0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // uv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        o22 o22Var = this.e;
        int i = o22Var.G3;
        e eVar = o22Var.Z1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        k32 k32Var = this.b;
        p pVar = null;
        if (z) {
            ie ieVar = new ie(3, null, o22Var.getContext());
            ieVar.q(150L);
            e0b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ud(ieVar, (byte) 4), new ox1(k32Var, str, (byte) 4));
            hm.t1(k32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ye7.t1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            k32Var.J();
            hm.t1(k32Var);
            rw7 rw7Var = new rw7(eVar.getParentActivity());
            rw7Var.show();
            pVar.a1 = new jf((Object) rw7Var, (Object) k32Var, (Object) str, (byte) 21);
            pVar.Z0 = o22Var.J0;
            rw7Var.c(pVar);
        }
    }

    @Override // uv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        o22 o22Var = this.e;
        RadialProgressView radialProgressView = o22Var.z3;
        jo joVar = o22Var.B3;
        g22 g22Var = o22Var.v2;
        k32 k32Var = this.b;
        if (g22Var == k32Var) {
            if (k32Var.Q || this.c != null) {
                joVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new hn(j, 1.4f, joVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    joVar.setText(spannableStringBuilder);
                } else {
                    joVar.setText(str);
                }
                joVar.setTextColor(i2);
                joVar.setEmojiColor(i2);
                boolean z5 = qw0.R0;
                joVar.setBackground(brb.g0(i, co2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (o22Var.A3 != z) {
                    o22Var.A3 = z;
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
                    duration.addUpdateListener(new ft1(this, (byte) 2));
                    this.a.addListener(new k12(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (o22Var.y3 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new k12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // uv0
    public final void s() {
        g22 g22Var = this.e.v2;
        k32 k32Var = this.b;
        if (g22Var != k32Var || k32Var.K.c) {
            return;
        }
        k32Var.J();
    }

    @Override // uv0
    public final void t(boolean z) {
        a8 a8Var = this.b.M;
        if (a8Var != null) {
            a8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // uv0
    public final void u(int i, final int i2, boolean z) {
        o22 o22Var = this.e;
        final int i3 = o22Var.D4.b;
        final rw0 rw0Var = new rw0();
        rw0Var.c(rw0Var.a, o22Var.U1 ? i3 : 0, o22Var.J0);
        o22Var.U1 = z;
        rw0Var.c(rw0Var.b, z ? i2 : 0, o22Var.J0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(r53.f);
        final k32 k32Var = this.b;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: j12
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = co2.f(floatValue, i3, i2);
                o22 o22Var2 = t12.this.e;
                o22Var2.k4 = f;
                o22Var2.j4 = true;
                x20 x20Var = o22Var2.U2;
                if (x20Var != null) {
                    x20Var.updateColors();
                    x20Var.invalidate();
                }
                o22Var2.D4.a(f);
                i02 i02Var = o22Var2.s3;
                if (i02Var != null) {
                    i02Var.invalidate();
                }
                k32Var.setCustomActionBarBackground(f);
                o22Var2.v2.invalidate();
                o22Var2.o3.invalidate();
                rw0Var.b(x20Var, floatValue);
            }
        });
        duration.start();
    }

    @Override // uv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        o22 o22Var = this.e;
        if (isEmpty) {
            e eVar = o22Var.Z1;
            if (eVar instanceof zv1) {
                ((zv1) eVar).a0.setFieldText("@" + nec.p(user) + " " + str);
            }
            o22Var.a(true);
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
        bl3 bl3Var = new bl3(bundle);
        rw7 rw7Var = new rw7(o22Var.getContext());
        bl3Var.E2 = new ou((Object) this, (Object) user, (Object) rw7Var, str, (byte) 5);
        rw7Var.show();
        rw7Var.c(bl3Var);
    }

    @Override // uv0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // uv0
    public final void z() {
        o22 o22Var = this.e;
        if (o22Var.v2 != this.b) {
            return;
        }
        o22Var.w0(false);
        o22Var.getWindow().setSoftInputMode(48);
        o22Var.dismiss();
        hm.d3(new kd((byte) 10), 150L);
    }

    @Override // uv0
    public final void a() {
    }

    @Override // uv0
    public final void c() {
    }

    @Override // uv0
    public final void d(TLRPC.Document document) {
    }

    @Override // uv0
    public final void e(String str) {
    }

    @Override // uv0
    public final void f(ArrayList arrayList) {
    }

    @Override // uv0
    public final void p(boolean z) {
    }

    @Override // uv0
    public final void r(int i) {
    }

    @Override // uv0
    public final void w(boolean z) {
    }

    @Override // uv0
    public final void x(int i) {
    }

    @Override // uv0
    public final void o(int i, boolean z) {
    }

    @Override // uv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
