// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                    ru0Var.e0.i(l9b.h1(false, ru0Var.b0 ? fj6.M0(2131752912, null) : fj6.H(' ', "BotStarsButtonWithdrawShort", (int) ru0Var.c0), ru0Var.g0), true, true);
                    break;
                } else {
                    vbVar.i(fj6.M0(2131752911, null), true, true);
                    if (ru0Var.v0 == null) {
                        ru0Var.v0 = new SpannableStringBuilder("l");
                        to2 to2Var = new to2(R.drawable.mini_switch_lock, 0);
                        to2Var.n = 1;
                        ru0Var.v0.setSpan(to2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ru0Var.v0).append((CharSequence) ru0.F0(ru0Var.T - currentTime));
                    ru0Var.e0.g(spannableStringBuilder, true);
                    o41 o41Var = ru0Var.n0;
                    if (o41Var != null) {
                        t31 t31Var = o41Var.e;
                        if ((t31Var instanceof v31) && t31Var.isAttachedToWindow()) {
                            y69.q(null, null, 2131752895, new Object[]{ru0.F0(ru0Var.T - currentTime)}, ((v31) ru0Var.n0.e).b);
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
                f21.u(ru0Var.getParentActivity(), fj6.M0(2131752899, null));
                break;
            case 3:
                ru0Var.A0();
                break;
            case 4:
                f21.u(ru0Var.getParentActivity(), fj6.M0(2131752975, null));
                break;
            case 5:
                f21.u(ru0Var.getParentActivity(), fj6.M0(2131752995, null));
                break;
            default:
                ru0Var.f0.setLoading(false);
                break;
        }
    }
}
