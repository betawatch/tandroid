// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ af8(PasscodeActivity passcodeActivity, byte b) {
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
                en4 en4Var = passcodeActivity.Z;
                if (en4Var != null) {
                    an.h3(en4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                xi6 xi6Var = passcodeActivity.Y;
                if (xi6Var != null) {
                    an.h3(xi6Var);
                    passcodeActivity.Y = null;
                    break;
                }
                break;
            case 3:
                an.i3(new af8(passcodeActivity, (byte) 4), passcodeActivity.y0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.y0()) {
                    for (wo2 wo2Var : passcodeActivity.n.f) {
                        wo2Var.B(0.0f);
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
