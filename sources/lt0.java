// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt0 b;

    public /* synthetic */ lt0(zt0 zt0Var, byte b) {
        this.a = b;
        this.b = zt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zt0 zt0Var = this.b;
        switch (b) {
            case 0:
                lt0 lt0Var = zt0Var.t0;
                int currentTime = zt0Var.getConnectionsManager().getCurrentTime();
                zt0Var.b0.setEnabled(zt0Var.Z > 0 || zt0Var.Q > currentTime);
                int i = zt0Var.Q;
                ub ubVar = zt0Var.b0;
                if (currentTime >= i) {
                    ubVar.g(null, true);
                    zt0Var.b0.i(f5b.Z0(false, zt0Var.Y ? qf6.M0(2131752942, null) : qf6.H(' ', "BotStarsButtonWithdrawShort", (int) zt0Var.Z), zt0Var.d0), true, true);
                    break;
                } else {
                    ubVar.i(qf6.M0(2131752941, null), true, true);
                    if (zt0Var.s0 == null) {
                        zt0Var.s0 = new SpannableStringBuilder("l");
                        no2 no2Var = new no2(R.drawable.mini_switch_lock, 0);
                        no2Var.n = 1;
                        zt0Var.s0.setSpan(no2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) zt0Var.s0).append((CharSequence) zt0.x0(zt0Var.Q - currentTime));
                    zt0Var.b0.g(spannableStringBuilder, true);
                    u31 u31Var = zt0Var.k0;
                    if (u31Var != null) {
                        y21 y21Var = u31Var.e;
                        if ((y21Var instanceof b31) && y21Var.isAttachedToWindow()) {
                            ep9.q(null, null, 2131752925, new Object[]{zt0.x0(zt0Var.Q - currentTime)}, ((b31) zt0Var.k0.e).b);
                        }
                    }
                    pl.r(lt0Var);
                    pl.f3(lt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                zt0Var.u0();
                break;
            case 2:
                l11.u(zt0Var.getParentActivity(), qf6.M0(2131752929, null));
                break;
            case 3:
                zt0Var.s0();
                break;
            case 4:
                l11.u(zt0Var.getParentActivity(), qf6.M0(2131753005, null));
                break;
            case 5:
                l11.u(zt0Var.getParentActivity(), qf6.M0(2131753025, null));
                break;
            default:
                zt0Var.c0.setLoading(false);
                break;
        }
    }
}
