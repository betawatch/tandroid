// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ju0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xu0 b;

    public /* synthetic */ ju0(xu0 xu0Var, byte b) {
        this.a = b;
        this.b = xu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xu0 xu0Var = this.b;
        switch (b) {
            case 0:
                ju0 ju0Var = xu0Var.w0;
                int currentTime = xu0Var.getConnectionsManager().getCurrentTime();
                xu0Var.e0.setEnabled(xu0Var.c0 > 0 || xu0Var.T > currentTime);
                int i = xu0Var.T;
                xb xbVar = xu0Var.e0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    xu0Var.e0.i(fhb.h1(false, xu0Var.b0 ? on6.M0(2131752944, null) : on6.H(' ', "BotStarsButtonWithdrawShort", (int) xu0Var.c0), xu0Var.g0), true, true);
                    break;
                } else {
                    xbVar.i(on6.M0(2131752943, null), true, true);
                    if (xu0Var.v0 == null) {
                        xu0Var.v0 = new SpannableStringBuilder("l");
                        mq2 mq2Var = new mq2(R.drawable.mini_switch_lock, 0);
                        mq2Var.n = 1;
                        xu0Var.v0.setSpan(mq2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) xu0Var.v0).append((CharSequence) xu0.F0(xu0Var.T - currentTime));
                    xu0Var.e0.g(spannableStringBuilder, true);
                    w41 w41Var = xu0Var.n0;
                    if (w41Var != null) {
                        a41 a41Var = w41Var.e;
                        if ((a41Var instanceof d41) && a41Var.isAttachedToWindow()) {
                            le9.r(null, null, 2131752927, new Object[]{xu0.F0(xu0Var.T - currentTime)}, ((d41) xu0Var.n0.e).b);
                        }
                    }
                    cm.r(ju0Var);
                    cm.g3(ju0Var, 1000L);
                    break;
                }
                break;
            case 1:
                xu0Var.C0();
                break;
            case 2:
                l21.u(xu0Var.getParentActivity(), on6.M0(2131752931, null));
                break;
            case 3:
                xu0Var.A0();
                break;
            case 4:
                l21.u(xu0Var.getParentActivity(), on6.M0(2131753007, null));
                break;
            case 5:
                l21.u(xu0Var.getParentActivity(), on6.M0(2131753027, null));
                break;
            default:
                xu0Var.f0.setLoading(false);
                break;
        }
    }
}
