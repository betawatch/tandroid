// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ g68(PasscodeActivity passcodeActivity, byte b) {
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
                di4 di4Var = passcodeActivity.W;
                if (di4Var != null) {
                    bm.f3(di4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                qb6 qb6Var = passcodeActivity.V;
                if (qb6Var != null) {
                    bm.f3(qb6Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                bm.g3(new g68(passcodeActivity, (byte) 4), passcodeActivity.q0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.q0()) {
                    for (nm2 nm2Var : passcodeActivity.n.f) {
                        nm2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                bm.U3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.x0();
                break;
        }
    }
}
