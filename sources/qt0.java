// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu0 b;

    public /* synthetic */ qt0(eu0 eu0Var, byte b) {
        this.a = b;
        this.b = eu0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eu0 eu0Var = this.b;
        switch (b) {
            case 0:
                qt0 qt0Var = eu0Var.t0;
                int currentTime = eu0Var.getConnectionsManager().getCurrentTime();
                eu0Var.b0.setEnabled(eu0Var.Z > 0 || eu0Var.Q > currentTime);
                int i = eu0Var.Q;
                wb wbVar = eu0Var.b0;
                if (currentTime >= i) {
                    wbVar.g(null, true);
                    eu0Var.b0.i(c7b.Z0(false, eu0Var.Y ? fg6.M0(2131752943, null) : fg6.H(' ', "BotStarsButtonWithdrawShort", (int) eu0Var.Z), eu0Var.d0), true, true);
                    break;
                } else {
                    wbVar.i(fg6.M0(2131752942, null), true, true);
                    if (eu0Var.s0 == null) {
                        eu0Var.s0 = new SpannableStringBuilder("l");
                        ro2 ro2Var = new ro2(R.drawable.mini_switch_lock, 0);
                        ro2Var.n = 1;
                        eu0Var.s0.setSpan(ro2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) eu0Var.s0).append((CharSequence) eu0.x0(eu0Var.Q - currentTime));
                    eu0Var.b0.g(spannableStringBuilder, true);
                    z31 z31Var = eu0Var.k0;
                    if (z31Var != null) {
                        d31 d31Var = z31Var.e;
                        if ((d31Var instanceof g31) && d31Var.isAttachedToWindow()) {
                            to9.r(null, null, 2131752926, new Object[]{eu0.x0(eu0Var.Q - currentTime)}, ((g31) eu0Var.k0.e).b);
                        }
                    }
                    ul.r(qt0Var);
                    ul.f3(qt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                eu0Var.u0();
                break;
            case 2:
                q11.u(eu0Var.getParentActivity(), fg6.M0(2131752930, null));
                break;
            case 3:
                eu0Var.s0();
                break;
            case 4:
                q11.u(eu0Var.getParentActivity(), fg6.M0(2131753006, null));
                break;
            case 5:
                q11.u(eu0Var.getParentActivity(), fg6.M0(2131753026, null));
                break;
            default:
                eu0Var.c0.setLoading(false);
                break;
        }
    }
}
