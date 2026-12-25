// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class iv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv0 b;

    public /* synthetic */ iv0(vv0 vv0Var, byte b) {
        this.a = b;
        this.b = vv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vv0 vv0Var = this.b;
        switch (b) {
            case 0:
                iv0 iv0Var = vv0Var.w0;
                int currentTime = vv0Var.getConnectionsManager().getCurrentTime();
                vv0Var.e0.setEnabled(vv0Var.c0 > 0 || vv0Var.T > currentTime);
                int i = vv0Var.T;
                xb xbVar = vv0Var.e0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    vv0Var.e0.i(eib.h1(false, vv0Var.b0 ? uo6.M0(2131752912, null) : uo6.H(' ', "BotStarsButtonWithdrawShort", (int) vv0Var.c0), vv0Var.g0), true, true);
                    break;
                } else {
                    xbVar.i(uo6.M0(2131752911, null), true, true);
                    if (vv0Var.v0 == null) {
                        vv0Var.v0 = new SpannableStringBuilder("l");
                        nr2 nr2Var = new nr2(R.drawable.mini_switch_lock, 0);
                        nr2Var.n = 1;
                        vv0Var.v0.setSpan(nr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) vv0Var.v0).append((CharSequence) vv0.F0(vv0Var.T - currentTime));
                    vv0Var.e0.g(spannableStringBuilder, true);
                    u51 u51Var = vv0Var.n0;
                    if (u51Var != null) {
                        y41 y41Var = u51Var.e;
                        if ((y41Var instanceof b51) && y41Var.isAttachedToWindow()) {
                            hd9.q(null, null, 2131752895, new Object[]{vv0.F0(vv0Var.T - currentTime)}, ((b51) vv0Var.n0.e).b);
                        }
                    }
                    cn.r(iv0Var);
                    cn.h3(iv0Var, 1000L);
                    break;
                }
                break;
            case 1:
                vv0Var.C0();
                break;
            case 2:
                k31.u(vv0Var.getParentActivity(), uo6.M0(2131752899, null));
                break;
            case 3:
                vv0Var.A0();
                break;
            case 4:
                k31.u(vv0Var.getParentActivity(), uo6.M0(2131752975, null));
                break;
            case 5:
                k31.u(vv0Var.getParentActivity(), uo6.M0(2131752995, null));
                break;
            default:
                vv0Var.f0.setLoading(false);
                break;
        }
    }
}
