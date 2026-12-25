// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ fe8(PasscodeActivity passcodeActivity, byte b) {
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
                jn4 jn4Var = passcodeActivity.Z;
                if (jn4Var != null) {
                    cn.g3(jn4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                bj6 bj6Var = passcodeActivity.Y;
                if (bj6Var != null) {
                    cn.g3(bj6Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                cn.h3(new fe8(passcodeActivity, (byte) 4), passcodeActivity.y0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.y0()) {
                    for (cp2 cp2Var : passcodeActivity.n.f) {
                        cp2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.V = false;
                cn.V3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.F0();
                break;
        }
    }
}
