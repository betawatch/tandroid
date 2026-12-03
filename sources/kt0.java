// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt0 b;

    public /* synthetic */ kt0(yt0 yt0Var, byte b) {
        this.a = b;
        this.b = yt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt0 yt0Var = this.b;
        switch (b) {
            case 0:
                kt0 kt0Var = yt0Var.t0;
                int currentTime = yt0Var.getConnectionsManager().getCurrentTime();
                yt0Var.b0.setEnabled(yt0Var.Z > 0 || yt0Var.Q > currentTime);
                int i = yt0Var.Q;
                ub ubVar = yt0Var.b0;
                if (currentTime >= i) {
                    ubVar.g(null, true);
                    yt0Var.b0.i(f5b.Z0(false, yt0Var.Y ? pf6.M0(2131752942, null) : pf6.H(' ', "BotStarsButtonWithdrawShort", (int) yt0Var.Z), yt0Var.d0), true, true);
                    break;
                } else {
                    ubVar.i(pf6.M0(2131752941, null), true, true);
                    if (yt0Var.s0 == null) {
                        yt0Var.s0 = new SpannableStringBuilder("l");
                        mo2 mo2Var = new mo2(R.drawable.mini_switch_lock, 0);
                        mo2Var.n = 1;
                        yt0Var.s0.setSpan(mo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) yt0Var.s0).append((CharSequence) yt0.x0(yt0Var.Q - currentTime));
                    yt0Var.b0.g(spannableStringBuilder, true);
                    t31 t31Var = yt0Var.k0;
                    if (t31Var != null) {
                        x21 x21Var = t31Var.e;
                        if ((x21Var instanceof a31) && x21Var.isAttachedToWindow()) {
                            dn9.r(null, null, 2131752925, new Object[]{yt0.x0(yt0Var.Q - currentTime)}, ((a31) yt0Var.k0.e).b);
                        }
                    }
                    ol.r(kt0Var);
                    ol.e3(kt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                yt0Var.u0();
                break;
            case 2:
                k11.u(yt0Var.getParentActivity(), pf6.M0(2131752929, null));
                break;
            case 3:
                yt0Var.s0();
                break;
            case 4:
                k11.u(yt0Var.getParentActivity(), pf6.M0(2131753005, null));
                break;
            case 5:
                k11.u(yt0Var.getParentActivity(), pf6.M0(2131753025, null));
                break;
            default:
                yt0Var.c0.setLoading(false);
                break;
        }
    }
}
