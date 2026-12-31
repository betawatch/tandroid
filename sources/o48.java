// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ o48(PasscodeActivity passcodeActivity, byte b) {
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
                hh4 hh4Var = passcodeActivity.Z;
                if (hh4Var != null) {
                    pm.h3(hh4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                j96 j96Var = passcodeActivity.Y;
                if (j96Var != null) {
                    pm.h3(j96Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                pm.i3(new o48(passcodeActivity, (byte) 4), passcodeActivity.x0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.x0()) {
                    for (vk2 vk2Var : passcodeActivity.n.f) {
                        vk2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.V = false;
                pm.W3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.E0();
                break;
        }
    }
}
