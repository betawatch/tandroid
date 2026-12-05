// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jk1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pj1(jk1 jk1Var, int i, byte b) {
        this.a = b;
        this.b = jk1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        jk1 jk1Var = this.b;
        switch (b) {
            case 0:
                l11.u(jk1Var.getContext(), ag6.M0(i, null));
                break;
            case 1:
                pj1 pj1Var = jk1Var.f1;
                wt0 wt0Var = jk1Var.O0;
                u31.e();
                if (jk1Var.D0.amount < kh7.s1(i).n4.B2.f()) {
                    jk1Var.M0 = true;
                    f = jk1Var.D0.amount;
                    jk1Var.N0 = f;
                } else {
                    jk1Var.M0 = false;
                    f = kh7.s1(i).n4.B2.f();
                    jk1Var.N0 = f;
                }
                jk1Var.L0 = true;
                wt0Var.setText(Long.toString(f));
                wt0Var.setSelection(wt0Var.getText().length());
                jk1Var.L0 = false;
                pl.r(pj1Var);
                pj1Var.run();
                break;
            default:
                pj1 pj1Var2 = jk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                yj1 yj1Var = jk1Var.G0;
                yj1Var.setEnabled(jk1Var.N0 > 0 || jk1Var.B0 > currentTime);
                if (currentTime >= jk1Var.B0) {
                    yj1Var.g(null, true);
                    yj1Var.i(t6b.Z0(false, jk1Var.M0 ? ag6.M0(2131748111, null) : ag6.H(' ', "MonetizationStarsWithdraw", (int) jk1Var.N0), jk1Var.H0), true, true);
                    break;
                } else {
                    yj1Var.i(ag6.M0(2131748110, null), true, true);
                    if (jk1Var.e1 == null) {
                        jk1Var.e1 = new SpannableStringBuilder("l");
                        no2 no2Var = new no2(R.drawable.mini_switch_lock, 0);
                        no2Var.n = 1;
                        jk1Var.e1.setSpan(no2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) jk1Var.e1).append((CharSequence) zt0.x0(jk1Var.B0 - currentTime));
                    yj1Var.g(spannableStringBuilder, true);
                    u31 u31Var = jk1Var.P0;
                    if (u31Var != null) {
                        y21 y21Var = u31Var.e;
                        if ((y21Var instanceof b31) && y21Var.isAttachedToWindow()) {
                            io9.q(null, null, 2131752925, new Object[]{zt0.x0(jk1Var.B0 - currentTime)}, ((b31) jk1Var.P0.e).b);
                        }
                    }
                    pl.r(pj1Var2);
                    pl.f3(pj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
