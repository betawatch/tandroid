// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du0 b;

    public /* synthetic */ qt0(du0 du0Var, byte b) {
        this.a = b;
        this.b = du0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        du0 du0Var = this.b;
        switch (b) {
            case 0:
                qt0 qt0Var = du0Var.w0;
                int currentTime = du0Var.getConnectionsManager().getCurrentTime();
                du0Var.e0.setEnabled(du0Var.c0 > 0 || du0Var.T > currentTime);
                int i = du0Var.T;
                xb xbVar = du0Var.e0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    du0Var.e0.i(oxa.h1(false, du0Var.b0 ? md6.M0(2131752912, null) : md6.H(' ', "BotStarsButtonWithdrawShort", (int) du0Var.c0), du0Var.g0), true, true);
                    break;
                } else {
                    xbVar.i(md6.M0(2131752911, null), true, true);
                    if (du0Var.v0 == null) {
                        du0Var.v0 = new SpannableStringBuilder("l");
                        jm2 jm2Var = new jm2(R.drawable.mini_switch_lock, 0);
                        jm2Var.n = 1;
                        du0Var.v0.setSpan(jm2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) du0Var.v0).append((CharSequence) du0.F0(du0Var.T - currentTime));
                    du0Var.e0.g(spannableStringBuilder, true);
                    w31 w31Var = du0Var.n0;
                    if (w31Var != null) {
                        c31 c31Var = w31Var.e;
                        if ((c31Var instanceof e31) && c31Var.isAttachedToWindow()) {
                            s98.p(null, null, 2131752895, new Object[]{du0.F0(du0Var.T - currentTime)}, ((e31) du0Var.n0.e).b);
                        }
                    }
                    pm.r(qt0Var);
                    pm.i3(qt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                du0Var.C0();
                break;
            case 2:
                i4h.u(du0Var.getParentActivity(), md6.M0(2131752899, null));
                break;
            case 3:
                du0Var.A0();
                break;
            case 4:
                i4h.u(du0Var.getParentActivity(), md6.M0(2131752975, null));
                break;
            case 5:
                i4h.u(du0Var.getParentActivity(), md6.M0(2131752995, null));
                break;
            default:
                du0Var.f0.setLoading(false);
                break;
        }
    }
}
