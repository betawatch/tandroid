// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ s48(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.n.postDelayed(passcodeActivity.T, 3000L);
                passcodeActivity.S = true;
                break;
            case 1:
                vh4 vh4Var = passcodeActivity.W;
                if (vh4Var != null) {
                    pl.e3(vh4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                fa6 fa6Var = passcodeActivity.V;
                if (fa6Var != null) {
                    pl.e3(fa6Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                pl.f3(new s48(passcodeActivity, (byte) 4), passcodeActivity.q0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.q0()) {
                    for (em2 em2Var : passcodeActivity.n.f) {
                        em2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                pl.T3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.x0();
                break;
        }
    }
}
