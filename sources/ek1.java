// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ek1(yk1 yk1Var, int i, byte b) {
        this.a = b;
        this.b = yk1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        yk1 yk1Var = this.b;
        switch (b) {
            case 0:
                e21.u(yk1Var.getContext(), ki6.M0(i, null));
                break;
            case 1:
                ek1 ek1Var = yk1Var.i1;
                wc wcVar = yk1Var.R0;
                n41.e();
                if (yk1Var.G0.amount < gj7.w1(i).r4.G2.f()) {
                    yk1Var.P0 = true;
                    f = yk1Var.G0.amount;
                    yk1Var.Q0 = f;
                } else {
                    yk1Var.P0 = false;
                    f = gj7.w1(i).r4.G2.f();
                    yk1Var.Q0 = f;
                }
                yk1Var.O0 = true;
                wcVar.setText(Long.toString(f));
                wcVar.setSelection(wcVar.getText().length());
                yk1Var.O0 = false;
                nm.r(ek1Var);
                ek1Var.run();
                break;
            default:
                ek1 ek1Var2 = yk1Var.i1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                nk1 nk1Var = yk1Var.J0;
                nk1Var.setEnabled(yk1Var.Q0 > 0 || yk1Var.E0 > currentTime);
                if (currentTime >= yk1Var.E0) {
                    nk1Var.g(null, true);
                    nk1Var.i(s7b.h1(false, yk1Var.P0 ? ki6.M0(2131748002, null) : ki6.H(' ', "MonetizationStarsWithdraw", (int) yk1Var.Q0), yk1Var.K0), true, true);
                    break;
                } else {
                    nk1Var.i(ki6.M0(2131748001, null), true, true);
                    if (yk1Var.h1 == null) {
                        yk1Var.h1 = new SpannableStringBuilder("l");
                        so2 so2Var = new so2(R.drawable.mini_switch_lock, 0);
                        so2Var.n = 1;
                        yk1Var.h1.setSpan(so2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) yk1Var.h1).append((CharSequence) ru0.F0(yk1Var.E0 - currentTime));
                    nk1Var.g(spannableStringBuilder, true);
                    n41 n41Var = yk1Var.S0;
                    if (n41Var != null) {
                        s31 s31Var = n41Var.e;
                        if ((s31Var instanceof u31) && s31Var.isAttachedToWindow()) {
                            g59.q(null, null, 2131752895, new Object[]{ru0.F0(yk1Var.E0 - currentTime)}, ((u31) yk1Var.S0.e).b);
                        }
                    }
                    nm.r(ek1Var2);
                    nm.i3(ek1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
