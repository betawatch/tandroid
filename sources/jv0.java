// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wv0 b;

    public /* synthetic */ jv0(wv0 wv0Var, byte b) {
        this.a = b;
        this.b = wv0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wv0 wv0Var = this.b;
        switch (b) {
            case 0:
                jv0 jv0Var = wv0Var.w0;
                int currentTime = wv0Var.getConnectionsManager().getCurrentTime();
                wv0Var.e0.setEnabled(wv0Var.c0 > 0 || wv0Var.T > currentTime);
                int i = wv0Var.T;
                xb xbVar = wv0Var.e0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    wv0Var.e0.i(djb.h1(false, wv0Var.b0 ? xo6.M0(2131752912, null) : xo6.H(' ', "BotStarsButtonWithdrawShort", (int) wv0Var.c0), wv0Var.g0), true, true);
                    break;
                } else {
                    xbVar.i(xo6.M0(2131752911, null), true, true);
                    if (wv0Var.v0 == null) {
                        wv0Var.v0 = new SpannableStringBuilder("l");
                        pr2 pr2Var = new pr2(R.drawable.mini_switch_lock, 0);
                        pr2Var.n = 1;
                        wv0Var.v0.setSpan(pr2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) wv0Var.v0).append((CharSequence) wv0.F0(wv0Var.T - currentTime));
                    wv0Var.e0.g(spannableStringBuilder, true);
                    w51 w51Var = wv0Var.n0;
                    if (w51Var != null) {
                        a51 a51Var = w51Var.e;
                        if ((a51Var instanceof d51) && a51Var.isAttachedToWindow()) {
                            dg9.r(null, null, 2131752895, new Object[]{wv0.F0(wv0Var.T - currentTime)}, ((d51) wv0Var.n0.e).b);
                        }
                    }
                    cn.r(jv0Var);
                    cn.h3(jv0Var, 1000L);
                    break;
                }
                break;
            case 1:
                wv0Var.C0();
                break;
            case 2:
                m31.u(wv0Var.getParentActivity(), xo6.M0(2131752899, null));
                break;
            case 3:
                wv0Var.A0();
                break;
            case 4:
                m31.u(wv0Var.getParentActivity(), xo6.M0(2131752975, null));
                break;
            case 5:
                m31.u(wv0Var.getParentActivity(), xo6.M0(2131752995, null));
                break;
            default:
                wv0Var.f0.setLoading(false);
                break;
        }
    }
}
