// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu0 b;

    public /* synthetic */ rt0(fu0 fu0Var, byte b) {
        this.a = b;
        this.b = fu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fu0 fu0Var = this.b;
        switch (b) {
            case 0:
                rt0 rt0Var = fu0Var.t0;
                int currentTime = fu0Var.getConnectionsManager().getCurrentTime();
                fu0Var.b0.setEnabled(fu0Var.Z > 0 || fu0Var.Q > currentTime);
                int i = fu0Var.Q;
                xb xbVar = fu0Var.b0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    fu0Var.b0.i(fbb.a1(false, fu0Var.Y ? wi6.M0(2131752944, null) : wi6.H(' ', "BotStarsButtonWithdrawShort", (int) fu0Var.Z), fu0Var.d0), true, true);
                    break;
                } else {
                    xbVar.i(wi6.M0(2131752943, null), true, true);
                    if (fu0Var.s0 == null) {
                        fu0Var.s0 = new SpannableStringBuilder("l");
                        gp2 gp2Var = new gp2(R.drawable.mini_switch_lock, 0);
                        gp2Var.n = 1;
                        fu0Var.s0.setSpan(gp2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) fu0Var.s0).append((CharSequence) fu0.y0(fu0Var.Q - currentTime));
                    fu0Var.b0.g(spannableStringBuilder, true);
                    b41 b41Var = fu0Var.k0;
                    if (b41Var != null) {
                        f31 f31Var = b41Var.e;
                        if ((f31Var instanceof i31) && f31Var.isAttachedToWindow()) {
                            nu9.r(null, null, 2131752927, new Object[]{fu0.y0(fu0Var.Q - currentTime)}, ((i31) fu0Var.k0.e).b);
                        }
                    }
                    bm.r(rt0Var);
                    bm.h3(rt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                fu0Var.v0();
                break;
            case 2:
                s11.u(fu0Var.getParentActivity(), wi6.M0(2131752931, null));
                break;
            case 3:
                fu0Var.t0();
                break;
            case 4:
                s11.u(fu0Var.getParentActivity(), wi6.M0(2131753007, null));
                break;
            case 5:
                s11.u(fu0Var.getParentActivity(), wi6.M0(2131753027, null));
                break;
            default:
                fu0Var.c0.setLoading(false);
                break;
        }
    }
}
