// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au0 b;

    public /* synthetic */ nt0(au0 au0Var, byte b) {
        this.a = b;
        this.b = au0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        au0 au0Var = this.b;
        switch (b) {
            case 0:
                nt0 nt0Var = au0Var.t0;
                int currentTime = au0Var.getConnectionsManager().getCurrentTime();
                au0Var.b0.setEnabled(au0Var.Z > 0 || au0Var.Q > currentTime);
                int i = au0Var.Q;
                ub ubVar = au0Var.b0;
                if (currentTime >= i) {
                    ubVar.g(null, true);
                    au0Var.b0.i(h2b.Z0(false, au0Var.Y ? nd6.M0(2131752918, null) : nd6.H(' ', "BotStarsButtonWithdrawShort", (int) au0Var.Z), au0Var.d0), true, true);
                    break;
                } else {
                    ubVar.i(nd6.M0(2131752917, null), true, true);
                    if (au0Var.s0 == null) {
                        au0Var.s0 = new SpannableStringBuilder("l");
                        do2 do2Var = new do2(R.drawable.mini_switch_lock, 0);
                        do2Var.n = 1;
                        au0Var.s0.setSpan(do2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) au0Var.s0).append((CharSequence) au0.x0(au0Var.Q - currentTime));
                    au0Var.b0.g(spannableStringBuilder, true);
                    v31 v31Var = au0Var.k0;
                    if (v31Var != null) {
                        z21 z21Var = v31Var.e;
                        if ((z21Var instanceof c31) && z21Var.isAttachedToWindow()) {
                            mk9.r(null, null, 2131752901, new Object[]{au0.x0(au0Var.Q - currentTime)}, ((c31) au0Var.k0.e).b);
                        }
                    }
                    hm.r(nt0Var);
                    hm.d3(nt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                au0Var.u0();
                break;
            case 2:
                m11.u(au0Var.getParentActivity(), nd6.M0(2131752905, null));
                break;
            case 3:
                au0Var.s0();
                break;
            case 4:
                m11.u(au0Var.getParentActivity(), nd6.M0(2131752981, null));
                break;
            case 5:
                m11.u(au0Var.getParentActivity(), nd6.M0(2131753001, null));
                break;
            default:
                au0Var.c0.setLoading(false);
                break;
        }
    }
}
