// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ qd8(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.n.postDelayed(passcodeActivity.W, 3000L);
                passcodeActivity.V = true;
                break;
            case 1:
                hm4 hm4Var = passcodeActivity.Z;
                if (hm4Var != null) {
                    cm.f3(hm4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                uh6 uh6Var = passcodeActivity.Y;
                if (uh6Var != null) {
                    cm.f3(uh6Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                cm.g3(new qd8(passcodeActivity, (byte) 4), passcodeActivity.x0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.x0()) {
                    for (co2 co2Var : passcodeActivity.n.f) {
                        co2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.V = false;
                cm.U3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.F0();
                break;
        }
    }
}
