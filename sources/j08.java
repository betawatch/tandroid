// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ j08(PasscodeActivity passcodeActivity, byte b) {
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
                pf4 pf4Var = passcodeActivity.W;
                if (pf4Var != null) {
                    gl.d3(pf4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                z66 z66Var = passcodeActivity.V;
                if (z66Var != null) {
                    gl.d3(z66Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                gl.e3(new j08(passcodeActivity, (byte) 4), passcodeActivity.o0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.o0()) {
                    for (xk2 xk2Var : passcodeActivity.n.f) {
                        xk2Var.A(0.0f);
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
