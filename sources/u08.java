// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ u08(PasscodeActivity passcodeActivity, byte b) {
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
                vf4 vf4Var = passcodeActivity.W;
                if (vf4Var != null) {
                    hm.c3(vf4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                u76 u76Var = passcodeActivity.V;
                if (u76Var != null) {
                    hm.c3(u76Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                hm.d3(new u08(passcodeActivity, (byte) 4), passcodeActivity.q0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.q0()) {
                    for (vl2 vl2Var : passcodeActivity.n.f) {
                        vl2Var.A(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                hm.R3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.x0();
                break;
        }
    }
}
