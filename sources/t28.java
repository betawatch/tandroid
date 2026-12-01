// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ t28(PasscodeActivity passcodeActivity, byte b) {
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
                oh4 oh4Var = passcodeActivity.W;
                if (oh4Var != null) {
                    gl.d3(oh4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                a96 a96Var = passcodeActivity.V;
                if (a96Var != null) {
                    gl.d3(a96Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                gl.e3(new t28(passcodeActivity, (byte) 4), passcodeActivity.p0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.p0()) {
                    for (rl2 rl2Var : passcodeActivity.n.f) {
                        rl2Var.A(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                gl.S3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.w0();
                break;
        }
    }
}
