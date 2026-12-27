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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s32 implements kx0 {
    public ValueAnimator a;
    public final /* synthetic */ n52 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ t42 e;

    public s32(t42 t42Var, n52 n52Var, String str, long j) {
        this.e = t42Var;
        this.b = n52Var;
        this.c = str;
        this.d = j;
    }

    @Override // kx0
    public final ou0 A() {
        return null;
    }

    @Override // kx0
    public final void b() {
        z();
    }

    @Override // kx0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // kx0
    public final boolean h() {
        int i = this.e.Q2;
        q57 e0 = q57.e0(i);
        long j = this.d;
        return e0.m(j) || kq7.w1(i).Y3.contains(Long.valueOf(j));
    }

    @Override // kx0
    public final void i(boolean z) {
        ImageView backButton = this.e.j2.getBackButton();
        int i = R.drawable.ic_close_white;
        an.Q3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // kx0
    public final void j() {
        z();
    }

    @Override // kx0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // kx0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // kx0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        t42 t42Var = this.e;
        int i = t42Var.Q2;
        e eVar = t42Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        n52 n52Var = this.b;
        p pVar = null;
        if (z) {
            df dfVar = new df(3, null, t42Var.getContext());
            dfVar.r(150L);
            sgb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(dfVar, (byte) 5), new pw1(n52Var, str, (byte) 5));
            an.x1(n52Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            kq7.w1(i).q4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof doc) {
            pVar = new p((doc) tLObject);
        }
        if (pVar != null) {
            n52Var.V();
            an.x1(n52Var);
            xa8 xa8Var = new xa8(eVar.getParentActivity());
            xa8Var.show();
            pVar.d1 = new dg((Object) xa8Var, (Object) n52Var, (Object) str, (byte) 21);
            pVar.c1 = t42Var.a;
            xa8Var.c(pVar);
        }
    }

    @Override // kx0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        t42 t42Var = this.e;
        RadialProgressView radialProgressView = t42Var.J2;
        ip ipVar = t42Var.L2;
        h42 h42Var = t42Var.K1;
        n52 n52Var = this.b;
        if (h42Var == n52Var) {
            if (n52Var.f0 || this.c != null) {
                ipVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new ao(j, 1.4f, ipVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    ipVar.setText(spannableStringBuilder);
                } else {
                    ipVar.setText(str);
                }
                ipVar.setTextColor(i2);
                ipVar.setEmojiColor(i2);
                boolean z5 = hy0.U0;
                ipVar.setBackground(ord.e0(i, gr2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (t42Var.K2 != z) {
                    t42Var.K2 = z;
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
                    duration.addUpdateListener(new vu1(this, (byte) 3));
                    this.a.addListener(new i32(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (t42Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new i32(this, z3, b)).start();
                }
            }
        }
    }

    @Override // kx0
    public final void s() {
        h42 h42Var = this.e.K1;
        n52 n52Var = this.b;
        if (h42Var != n52Var || n52Var.a0.c) {
            return;
        }
        n52Var.V();
    }

    @Override // kx0
    public final void t(boolean z) {
        c8 c8Var = this.b.c0;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // kx0
    public final void u(int i, int i2, boolean z) {
        t42 t42Var = this.e;
        krd krdVar = t42Var.a;
        if (z) {
            i = -1;
        }
        n52 n52Var = this.b;
        n52Var.setCustomActionBarColorKey(i);
        if (t42Var.K1 != n52Var && t42Var.L1 != n52Var) {
            n52Var.setCustomActionBarBackground(i2);
            n52Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = t42Var.M4.b;
        iy0 iy0Var = new iy0();
        iy0Var.c(iy0Var.a, t42Var.e1 ? i3 : 0, krdVar);
        t42Var.e1 = z;
        iy0Var.c(iy0Var.b, z ? i2 : 0, krdVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(d93.f);
        duration.addUpdateListener(new h32(this, i3, i2, n52Var, z, iy0Var));
        duration.start();
    }

    @Override // kx0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        t42 t42Var = this.e;
        if (isEmpty) {
            e eVar = t42Var.n1;
            if (eVar instanceof rx1) {
                ((rx1) eVar).e0.setFieldText("@" + zfe.p(user) + " " + str);
            }
            t42Var.V(true);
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
        zp3 zp3Var = new zp3(bundle);
        xa8 xa8Var = new xa8(t42Var.getContext());
        zp3Var.H2 = new mv((Object) this, (Object) user, (Object) xa8Var, str, (byte) 5);
        xa8Var.show();
        xa8Var.c(zp3Var);
    }

    @Override // kx0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // kx0
    public final void z() {
        t42 t42Var = this.e;
        if (t42Var.K1 != this.b) {
            return;
        }
        t42Var.u(false, false);
        t42Var.dismiss();
        an.i3(new wd((byte) 10), 150L);
    }

    @Override // kx0
    public final void a() {
    }

    @Override // kx0
    public final void c() {
    }

    @Override // kx0
    public final void d(TLRPC.Document document) {
    }

    @Override // kx0
    public final void e(String str) {
    }

    @Override // kx0
    public final void f(ArrayList arrayList) {
    }

    @Override // kx0
    public final void p(boolean z) {
    }

    @Override // kx0
    public final void r(int i) {
    }

    @Override // kx0
    public final void w(boolean z) {
    }

    @Override // kx0
    public final void x(int i) {
    }

    @Override // kx0
    public final void o(int i, boolean z) {
    }

    @Override // kx0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
