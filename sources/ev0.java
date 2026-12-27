// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ev0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv0 b;

    public /* synthetic */ ev0(rv0 rv0Var, byte b) {
        this.a = b;
        this.b = rv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rv0 rv0Var = this.b;
        switch (b) {
            case 0:
                ev0 ev0Var = rv0Var.w0;
                int currentTime = rv0Var.getConnectionsManager().getCurrentTime();
                rv0Var.e0.setEnabled(rv0Var.c0 > 0 || rv0Var.T > currentTime);
                int i = rv0Var.T;
                xb xbVar = rv0Var.e0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    rv0Var.e0.i(wib.h1(false, rv0Var.b0 ? qo6.M0(2131752912, null) : qo6.H(' ', "BotStarsButtonWithdrawShort", (int) rv0Var.c0), rv0Var.g0), true, true);
                    break;
                } else {
                    xbVar.i(qo6.M0(2131752911, null), true, true);
                    if (rv0Var.v0 == null) {
                        rv0Var.v0 = new SpannableStringBuilder("l");
                        hr2 hr2Var = new hr2(R.drawable.mini_switch_lock, 0);
                        hr2Var.n = 1;
                        rv0Var.v0.setSpan(hr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) rv0Var.v0).append((CharSequence) rv0.F0(rv0Var.T - currentTime));
                    rv0Var.e0.g(spannableStringBuilder, true);
                    q51 q51Var = rv0Var.n0;
                    if (q51Var != null) {
                        u41 u41Var = q51Var.e;
                        if ((u41Var instanceof x41) && u41Var.isAttachedToWindow()) {
                            de9.q(null, null, 2131752895, new Object[]{rv0.F0(rv0Var.T - currentTime)}, ((x41) rv0Var.n0.e).b);
                        }
                    }
                    an.r(ev0Var);
                    an.i3(ev0Var, 1000L);
                    break;
                }
                break;
            case 1:
                rv0Var.C0();
                break;
            case 2:
                g31.u(rv0Var.getParentActivity(), qo6.M0(2131752899, null));
                break;
            case 3:
                rv0Var.A0();
                break;
            case 4:
                g31.u(rv0Var.getParentActivity(), qo6.M0(2131752975, null));
                break;
            case 5:
                g31.u(rv0Var.getParentActivity(), qo6.M0(2131752995, null));
                break;
            default:
                rv0Var.f0.setLoading(false);
                break;
        }
    }
}
