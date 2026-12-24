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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class t12 implements yv0 {
    public ValueAnimator a;
    public final /* synthetic */ p32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ u22 e;

    public t12(u22 u22Var, p32 p32Var, String str, long j) {
        this.e = u22Var;
        this.b = p32Var;
        this.c = str;
        this.d = j;
    }

    @Override // yv0
    public final bt0 A() {
        return null;
    }

    @Override // yv0
    public final void b() {
        z();
    }

    @Override // yv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // yv0
    public final boolean h() {
        int i = this.e.N2;
        uz6 e0 = uz6.e0(i);
        long j = this.d;
        return e0.m(j) || pk7.u1(i).V3.contains(Long.valueOf(j));
    }

    @Override // yv0
    public final void i(boolean z) {
        ImageView backButton = this.e.g2.getBackButton();
        int i = R.drawable.ic_close_white;
        bm.P3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // yv0
    public final void j() {
        z();
    }

    @Override // yv0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // yv0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // yv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        u22 u22Var = this.e;
        int i = u22Var.N2;
        e eVar = u22Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        p32 p32Var = this.b;
        p pVar = null;
        if (z) {
            de deVar = new de(3, null, u22Var.getContext());
            deVar.r(150L);
            a9b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new fd(deVar, (byte) 5), new nx1(p32Var, str, (byte) 4));
            bm.x1(p32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            pk7.u1(i).m4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            p32Var.V();
            bm.x1(p32Var);
            o48 o48Var = new o48(eVar.getParentActivity());
            o48Var.show();
            pVar.a1 = new cf((Object) o48Var, (Object) p32Var, (Object) str, (byte) 21);
            pVar.Z0 = u22Var.a;
            o48Var.c(pVar);
        }
    }

    @Override // yv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        u22 u22Var = this.e;
        RadialProgressView radialProgressView = u22Var.G2;
        jo joVar = u22Var.I2;
        i22 i22Var = u22Var.H1;
        p32 p32Var = this.b;
        if (i22Var == p32Var) {
            if (p32Var.c0 || this.c != null) {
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
                boolean z5 = vw0.R0;
                joVar.setBackground(p0c.e0(i, fp2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (u22Var.H2 != z) {
                    u22Var.H2 = z;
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
                    duration.addUpdateListener(new a02(this, (byte) 1));
                    this.a.addListener(new j12(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (u22Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new j12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // yv0
    public final void s() {
        i22 i22Var = this.e.H1;
        p32 p32Var = this.b;
        if (i22Var != p32Var || p32Var.U.c) {
            return;
        }
        p32Var.V();
    }

    @Override // yv0
    public final void t(boolean z) {
        c8 c8Var = this.b.W;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // yv0
    public final void u(int i, int i2, boolean z) {
        u22 u22Var = this.e;
        k0c k0cVar = u22Var.a;
        if (z) {
            i = -1;
        }
        p32 p32Var = this.b;
        p32Var.setCustomActionBarColorKey(i);
        if (u22Var.H1 != p32Var && u22Var.I1 != p32Var) {
            p32Var.setCustomActionBarBackground(i2);
            p32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = u22Var.J4.b;
        ww0 ww0Var = new ww0();
        ww0Var.c(ww0Var.a, u22Var.b1 ? i3 : 0, k0cVar);
        u22Var.b1 = z;
        ww0Var.c(ww0Var.b, z ? i2 : 0, k0cVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(a73.f);
        duration.addUpdateListener(new i12(this, i3, i2, p32Var, z, ww0Var));
        duration.start();
    }

    @Override // yv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        u22 u22Var = this.e;
        if (isEmpty) {
            e eVar = u22Var.k1;
            if (eVar instanceof zv1) {
                ((zv1) eVar).b0.setFieldText("@" + moc.p(user) + " " + str);
            }
            u22Var.V(true);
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
        o48 o48Var = new o48(u22Var.getContext());
        om3Var.E2 = new mu((Object) this, (Object) user, (Object) o48Var, str, (byte) 5);
        o48Var.show();
        o48Var.c(om3Var);
    }

    @Override // yv0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // yv0
    public final void z() {
        u22 u22Var = this.e;
        if (u22Var.H1 != this.b) {
            return;
        }
        u22Var.u(false, false);
        u22Var.dismiss();
        bm.h3(new vc((byte) 10), 150L);
    }

    @Override // yv0
    public final void a() {
    }

    @Override // yv0
    public final void c() {
    }

    @Override // yv0
    public final void d(TLRPC.Document document) {
    }

    @Override // yv0
    public final void e(String str) {
    }

    @Override // yv0
    public final void f(ArrayList arrayList) {
    }

    @Override // yv0
    public final void p(boolean z) {
    }

    @Override // yv0
    public final void r(int i) {
    }

    @Override // yv0
    public final void w(boolean z) {
    }

    @Override // yv0
    public final void x(int i) {
    }

    @Override // yv0
    public final void o(int i, boolean z) {
    }

    @Override // yv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
