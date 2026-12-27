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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r32 implements kx0 {
    public ValueAnimator a;
    public final /* synthetic */ m52 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ s42 e;

    public r32(s42 s42Var, m52 m52Var, String str, long j) {
        this.e = s42Var;
        this.b = m52Var;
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
        c57 e0 = c57.e0(i);
        long j = this.d;
        return e0.m(j) || wp7.w1(i).Y3.contains(Long.valueOf(j));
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
        s42 s42Var = this.e;
        int i = s42Var.Q2;
        e eVar = s42Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        m52 m52Var = this.b;
        p pVar = null;
        if (z) {
            df dfVar = new df(3, null, s42Var.getContext());
            dfVar.r(150L);
            tfb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(dfVar, (byte) 5), new ow1(m52Var, str, (byte) 5));
            an.x1(m52Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            wp7.w1(i).q4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof vmc) {
            pVar = new p((vmc) tLObject);
        }
        if (pVar != null) {
            m52Var.V();
            an.x1(m52Var);
            z98 z98Var = new z98(eVar.getParentActivity());
            z98Var.show();
            pVar.d1 = new dg((Object) z98Var, (Object) m52Var, (Object) str, (byte) 21);
            pVar.c1 = s42Var.a;
            z98Var.c(pVar);
        }
    }

    @Override // kx0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        s42 s42Var = this.e;
        RadialProgressView radialProgressView = s42Var.J2;
        ip ipVar = s42Var.L2;
        g42 g42Var = s42Var.K1;
        m52 m52Var = this.b;
        if (g42Var == m52Var) {
            if (m52Var.f0 || this.c != null) {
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
                ipVar.setBackground(fqd.e0(i, fr2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (s42Var.K2 != z) {
                    s42Var.K2 = z;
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
                    duration.addUpdateListener(new uu1(this, (byte) 3));
                    this.a.addListener(new h32(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (s42Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new h32(this, z3, b)).start();
                }
            }
        }
    }

    @Override // kx0
    public final void s() {
        g42 g42Var = this.e.K1;
        m52 m52Var = this.b;
        if (g42Var != m52Var || m52Var.a0.c) {
            return;
        }
        m52Var.V();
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
        s42 s42Var = this.e;
        bqd bqdVar = s42Var.a;
        if (z) {
            i = -1;
        }
        m52 m52Var = this.b;
        m52Var.setCustomActionBarColorKey(i);
        if (s42Var.K1 != m52Var && s42Var.L1 != m52Var) {
            m52Var.setCustomActionBarBackground(i2);
            m52Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = s42Var.M4.b;
        iy0 iy0Var = new iy0();
        iy0Var.c(iy0Var.a, s42Var.e1 ? i3 : 0, bqdVar);
        s42Var.e1 = z;
        iy0Var.c(iy0Var.b, z ? i2 : 0, bqdVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(c93.f);
        duration.addUpdateListener(new g32(this, i3, i2, m52Var, z, iy0Var));
        duration.start();
    }

    @Override // kx0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        s42 s42Var = this.e;
        if (isEmpty) {
            e eVar = s42Var.n1;
            if (eVar instanceof qx1) {
                ((qx1) eVar).e0.setFieldText("@" + nee.p(user) + " " + str);
            }
            s42Var.V(true);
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
        yp3 yp3Var = new yp3(bundle);
        z98 z98Var = new z98(s42Var.getContext());
        yp3Var.H2 = new mv((Object) this, (Object) user, (Object) z98Var, str, (byte) 5);
        z98Var.show();
        z98Var.c(yp3Var);
    }

    @Override // kx0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // kx0
    public final void z() {
        s42 s42Var = this.e;
        if (s42Var.K1 != this.b) {
            return;
        }
        s42Var.u(false, false);
        s42Var.dismiss();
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
