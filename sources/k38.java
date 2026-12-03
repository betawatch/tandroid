// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class k38 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ k38(PasscodeActivity passcodeActivity, byte b) {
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
                ji4 ji4Var = passcodeActivity.W;
                if (ji4Var != null) {
                    ol.d3(ji4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                u96 u96Var = passcodeActivity.V;
                if (u96Var != null) {
                    ol.d3(u96Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                ol.e3(new k38(passcodeActivity, (byte) 4), passcodeActivity.q0() ? 150L : 1000L);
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
                ol.S3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.x0();
                break;
        }
    }
}
