// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at0 b;

    public /* synthetic */ ms0(at0 at0Var, byte b) {
        this.a = b;
        this.b = at0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        at0 at0Var = this.b;
        switch (b) {
            case 0:
                ms0 ms0Var = at0Var.t0;
                int currentTime = at0Var.getConnectionsManager().getCurrentTime();
                at0Var.b0.setEnabled(at0Var.Z > 0 || at0Var.Q > currentTime);
                int i = at0Var.Q;
                tb tbVar = at0Var.b0;
                if (currentTime >= i) {
                    tbVar.g(null, true);
                    at0Var.b0.i(b2b.Y0(false, at0Var.Y ? sc6.M0(2131752942, null) : sc6.H(' ', "BotStarsButtonWithdrawShort", (int) at0Var.Z), at0Var.d0), true, true);
                    break;
                } else {
                    tbVar.i(sc6.M0(2131752941, null), true, true);
                    if (at0Var.s0 == null) {
                        at0Var.s0 = new SpannableStringBuilder("l");
                        fn2 fn2Var = new fn2(R.drawable.mini_switch_lock, 0);
                        fn2Var.n = 1;
                        at0Var.s0.setSpan(fn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) at0Var.s0).append((CharSequence) at0.w0(at0Var.Q - currentTime));
                    at0Var.b0.g(spannableStringBuilder, true);
                    w21 w21Var = at0Var.k0;
                    if (w21Var != null) {
                        a21 a21Var = w21Var.e;
                        if ((a21Var instanceof d21) && a21Var.isAttachedToWindow()) {
                            ck9.r(null, null, 2131752925, new Object[]{at0.w0(at0Var.Q - currentTime)}, ((d21) at0Var.k0.e).b);
                        }
                    }
                    gl.r(ms0Var);
                    gl.e3(ms0Var, 1000L);
                    break;
                }
                break;
            case 1:
                at0Var.s0();
                break;
            case 2:
                n01.u(at0Var.getParentActivity(), sc6.M0(2131752929, null));
                break;
            case 3:
                at0Var.q0();
                break;
            case 4:
                n01.u(at0Var.getParentActivity(), sc6.M0(2131753005, null));
                break;
            case 5:
                n01.u(at0Var.getParentActivity(), sc6.M0(2131753025, null));
                break;
            default:
                at0Var.c0.setLoading(false);
                break;
        }
    }
}
