// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eu0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ru0 b;

    public /* synthetic */ eu0(ru0 ru0Var, byte b) {
        this.a = b;
        this.b = ru0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ru0 ru0Var = this.b;
        switch (b) {
            case 0:
                eu0 eu0Var = ru0Var.w0;
                int currentTime = ru0Var.getConnectionsManager().getCurrentTime();
                ru0Var.e0.setEnabled(ru0Var.c0 > 0 || ru0Var.T > currentTime);
                int i = ru0Var.T;
                vb vbVar = ru0Var.e0;
                if (currentTime >= i) {
                    vbVar.g(null, true);
                    ru0Var.e0.i(s7b.h1(false, ru0Var.b0 ? ki6.M0(2131752912, null) : ki6.H(' ', "BotStarsButtonWithdrawShort", (int) ru0Var.c0), ru0Var.g0), true, true);
                    break;
                } else {
                    vbVar.i(ki6.M0(2131752911, null), true, true);
                    if (ru0Var.v0 == null) {
                        ru0Var.v0 = new SpannableStringBuilder("l");
                        so2 so2Var = new so2(R.drawable.mini_switch_lock, 0);
                        so2Var.n = 1;
                        ru0Var.v0.setSpan(so2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ru0Var.v0).append((CharSequence) ru0.F0(ru0Var.T - currentTime));
                    ru0Var.e0.g(spannableStringBuilder, true);
                    n41 n41Var = ru0Var.n0;
                    if (n41Var != null) {
                        s31 s31Var = n41Var.e;
                        if ((s31Var instanceof u31) && s31Var.isAttachedToWindow()) {
                            g59.q(null, null, 2131752895, new Object[]{ru0.F0(ru0Var.T - currentTime)}, ((u31) ru0Var.n0.e).b);
                        }
                    }
                    nm.r(eu0Var);
                    nm.i3(eu0Var, 1000L);
                    break;
                }
                break;
            case 1:
                ru0Var.C0();
                break;
            case 2:
                e21.u(ru0Var.getParentActivity(), ki6.M0(2131752899, null));
                break;
            case 3:
                ru0Var.A0();
                break;
            case 4:
                e21.u(ru0Var.getParentActivity(), ki6.M0(2131752975, null));
                break;
            case 5:
                e21.u(ru0Var.getParentActivity(), ki6.M0(2131752995, null));
                break;
            default:
                ru0Var.f0.setLoading(false);
                break;
        }
    }
}
