// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ h78(PasscodeActivity passcodeActivity, boolean z, byte b) {
        this.a = b;
        this.b = passcodeActivity;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.getMediaDataController().p();
                if (z) {
                    passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                    tc6 tc6Var = passcodeActivity.Y;
                    if (tc6Var != null) {
                        nm.h3(tc6Var);
                        passcodeActivity.Y = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                yv7.e().k(53, new Object[0]);
                break;
            default:
                passcodeActivity.x.e(true, z);
                nm.r(passcodeActivity.X);
                break;
        }
    }
}
