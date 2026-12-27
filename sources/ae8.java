// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ ae8(PasscodeActivity passcodeActivity, byte b) {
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
                dn4 dn4Var = passcodeActivity.Z;
                if (dn4Var != null) {
                    an.h3(dn4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                vi6 vi6Var = passcodeActivity.Y;
                if (vi6Var != null) {
                    an.h3(vi6Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                an.i3(new ae8(passcodeActivity, (byte) 4), passcodeActivity.y0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.y0()) {
                    for (vo2 vo2Var : passcodeActivity.n.f) {
                        vo2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.V = false;
                an.W3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.F0();
                break;
        }
    }
}
