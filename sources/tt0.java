// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gu0 b;

    public /* synthetic */ tt0(gu0 gu0Var, byte b) {
        this.a = b;
        this.b = gu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gu0 gu0Var = this.b;
        switch (b) {
            case 0:
                tt0 tt0Var = gu0Var.w0;
                int currentTime = gu0Var.getConnectionsManager().getCurrentTime();
                gu0Var.e0.setEnabled(gu0Var.c0 > 0 || gu0Var.T > currentTime);
                int i = gu0Var.T;
                xb xbVar = gu0Var.e0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    gu0Var.e0.i(n2b.h1(false, gu0Var.b0 ? rf6.M0(2131752912, null) : rf6.H(' ', "BotStarsButtonWithdrawShort", (int) gu0Var.c0), gu0Var.g0), true, true);
                    break;
                } else {
                    xbVar.i(rf6.M0(2131752911, null), true, true);
                    if (gu0Var.v0 == null) {
                        gu0Var.v0 = new SpannableStringBuilder("l");
                        fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                        fn2Var.n = 1;
                        gu0Var.v0.setSpan(fn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) gu0Var.v0).append((CharSequence) gu0.E0(gu0Var.T - currentTime));
                    gu0Var.e0.g(spannableStringBuilder, true);
                    c41 c41Var = gu0Var.n0;
                    if (c41Var != null) {
                        h31 h31Var = c41Var.e;
                        if ((h31Var instanceof j31) && h31Var.isAttachedToWindow()) {
                            dd8.p(null, null, 2131752895, new Object[]{gu0.E0(gu0Var.T - currentTime)}, ((j31) gu0Var.n0.e).b);
                        }
                    }
                    pm.r(tt0Var);
                    pm.i3(tt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                gu0Var.B0();
                break;
            case 2:
                j4h.u(gu0Var.getParentActivity(), rf6.M0(2131752899, null));
                break;
            case 3:
                gu0Var.z0();
                break;
            case 4:
                j4h.u(gu0Var.getParentActivity(), rf6.M0(2131752975, null));
                break;
            case 5:
                j4h.u(gu0Var.getParentActivity(), rf6.M0(2131752995, null));
                break;
            default:
                gu0Var.f0.setLoading(false);
                break;
        }
    }
}
