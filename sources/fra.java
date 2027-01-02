// default package

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ fra(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cwc cwcVar;
        dsb b;
        jsa jsaVar;
        String str;
        byte b2 = this.a;
        byte b3 = 1;
        bta btaVar = this.b;
        switch (b2) {
            case 0:
                btaVar.onBackPressed();
                break;
            case 1:
                w31 Q = btaVar.U0().Q(R.raw.timer_toast, 24, md6.M0(2131749637, null));
                dsa.a(Q);
                Q.j();
                break;
            case 2:
                Bundle bundle = new Bundle();
                long j = btaVar.R1;
                if (j >= 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (j == yhf.h(btaVar.a).e()) {
                    bundle.putBoolean("my_profile", true);
                }
                bundle.putBoolean("open_gifts", true);
                bundle.putBoolean("open_gifts_upgradable", true);
                bta.i2(new ProfileActivity(bundle, null));
                break;
            case 3:
                xsa xsaVar = btaVar.Z1;
                e61 e61Var = btaVar.e2;
                ksa ksaVar = btaVar.M2.h;
                ImageReceiver imageReceiver = (ksaVar == null || (jsaVar = ksaVar.c) == null) ? null : ((msa) jsaVar).d;
                vf0 vf0Var = xsaVar.d[0];
                if (imageReceiver != null && vf0Var != null && vf0Var.getImageReceiver() != null) {
                    n39 x = imageReceiver.x();
                    n39 x2 = vf0Var.getImageReceiver().x();
                    if (x2 != null) {
                        if (x != null) {
                            x2.P(false, x.p());
                        }
                    } else if (x != null) {
                        imageReceiver.f();
                        vf0Var.setImageDrawable(x);
                    }
                }
                xsaVar.b.setAlpha(1.0f);
                xsaVar.c.setAlpha(0.0f);
                if (btaVar.o2 && btaVar.T1 != null && btaVar.D2 != null && btaVar.w1() >= 0 && btaVar.D2.b(btaVar.w1()) >= 0) {
                    e61Var.setFilled(false);
                    int b4 = btaVar.D2.b(btaVar.w1());
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) md6.M0(2131749721, null));
                    Object obj = btaVar.D2.get(b4);
                    if ((obj instanceof btc) && (cwcVar = ((btc) obj).gift) != null && (b = vci.b(cwcVar)) != null) {
                        spannableStringBuilder.append((CharSequence) " e");
                        spannableStringBuilder.setSpan(new pn(b, e61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                    }
                    e61Var.i(spannableStringBuilder, true, true);
                    e61Var.g(null, true);
                    e61Var.setOnClickListener(new wpa(btaVar, b4, b3));
                    break;
                } else {
                    e61Var.setFilled(true);
                    e61Var.i(md6.M0(2131747363, null), true, true);
                    e61Var.g(null, true);
                    e61Var.setOnClickListener(new ppa(btaVar, (byte) 12));
                    break;
                }
                break;
            default:
                if (btaVar.r1() != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(btaVar.r1().title);
                    sb.append(" #");
                    str = tm6.n(btaVar.r1().num, ',', sb);
                } else {
                    str = "";
                }
                w31 I = btaVar.j().I(R.raw.gift_upgrade, md6.M0(2131749715, null), pm.X2(md6.a0(null, null, 2131749716, str)));
                I.j = 5000;
                I.u = true;
                I.j();
                gk4 gk4Var = btaVar.U1;
                if (gk4Var != null) {
                    gk4Var.c(true);
                    break;
                }
                break;
        }
    }
}
