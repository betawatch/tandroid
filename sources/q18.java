// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ q18(PasscodeActivity passcodeActivity, byte b) {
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
                    hl.d3(vf4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                d86 d86Var = passcodeActivity.V;
                if (d86Var != null) {
                    hl.d3(d86Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                hl.e3(new q18(passcodeActivity, (byte) 4), passcodeActivity.p0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.p0()) {
                    for (yk2 yk2Var : passcodeActivity.n.f) {
                        yk2Var.A(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                hl.S3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.w0();
                break;
        }
    }
}
