// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ a78(PasscodeActivity passcodeActivity, byte b) {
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
                si4 si4Var = passcodeActivity.W;
                if (si4Var != null) {
                    bm.f3(si4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                oc6 oc6Var = passcodeActivity.V;
                if (oc6Var != null) {
                    bm.f3(oc6Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                bm.g3(new a78(passcodeActivity, (byte) 4), passcodeActivity.r0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.r0()) {
                    for (zm2 zm2Var : passcodeActivity.n.f) {
                        zm2Var.B(0.0f);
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
                passcodeActivity.y0();
                break;
        }
    }
}
