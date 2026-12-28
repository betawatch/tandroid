// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ g78(PasscodeActivity passcodeActivity, byte b) {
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
                mj4 mj4Var = passcodeActivity.Z;
                if (mj4Var != null) {
                    nm.h3(mj4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                tc6 tc6Var = passcodeActivity.Y;
                if (tc6Var != null) {
                    nm.h3(tc6Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                nm.i3(new g78(passcodeActivity, (byte) 4), passcodeActivity.y0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.y0()) {
                    for (hm2 hm2Var : passcodeActivity.n.f) {
                        hm2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.V = false;
                nm.W3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.F0();
                break;
        }
    }
}
