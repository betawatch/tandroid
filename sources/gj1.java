// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gj1(zj1 zj1Var, int i, byte b) {
        this.a = b;
        this.b = zj1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        zj1 zj1Var = this.b;
        switch (b) {
            case 0:
                i4h.u(zj1Var.getContext(), md6.M0(i, null));
                break;
            case 1:
                gj1 gj1Var = zj1Var.i1;
                yc ycVar = zj1Var.R0;
                w31.e();
                if (zj1Var.G0.amount < rd7.w1(i).r4.I2.f()) {
                    zj1Var.P0 = true;
                    f = zj1Var.G0.amount;
                    zj1Var.Q0 = f;
                } else {
                    zj1Var.P0 = false;
                    f = rd7.w1(i).r4.I2.f();
                    zj1Var.Q0 = f;
                }
                zj1Var.O0 = true;
                ycVar.setText(Long.toString(f));
                ycVar.setSelection(ycVar.getText().length());
                zj1Var.O0 = false;
                pm.r(gj1Var);
                gj1Var.run();
                break;
            default:
                gj1 gj1Var2 = zj1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                pj1 pj1Var = zj1Var.J0;
                pj1Var.setEnabled(zj1Var.Q0 > 0 || zj1Var.E0 > currentTime);
                if (currentTime >= zj1Var.E0) {
                    pj1Var.g(null, true);
                    pj1Var.i(oxa.h1(false, zj1Var.P0 ? md6.M0(2131747969, null) : md6.H(' ', "MonetizationStarsWithdraw", (int) zj1Var.Q0), zj1Var.K0), true, true);
                    break;
                } else {
                    pj1Var.i(md6.M0(2131747968, null), true, true);
                    if (zj1Var.h1 == null) {
                        zj1Var.h1 = new SpannableStringBuilder("l");
                        jm2 jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
                        jm2Var.n = 1;
                        zj1Var.h1.setSpan(jm2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) zj1Var.h1).append((CharSequence) du0.F0(zj1Var.E0 - currentTime));
                    pj1Var.g(spannableStringBuilder, true);
                    w31 w31Var = zj1Var.S0;
                    if (w31Var != null) {
                        c31 c31Var = w31Var.e;
                        if ((c31Var instanceof e31) && c31Var.isAttachedToWindow()) {
                            s98.p(null, null, 2131752895, new Object[]{du0.F0(zj1Var.E0 - currentTime)}, ((e31) zj1Var.S0.e).b);
                        }
                    }
                    pm.r(gj1Var2);
                    pm.i3(gj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
