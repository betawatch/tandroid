// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t88 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PasscodeActivity b;

    public /* synthetic */ t88(PasscodeActivity passcodeActivity, byte b) {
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
                pi4 pi4Var = passcodeActivity.W;
                if (pi4Var != null) {
                    bm.g3(pi4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                break;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                cd6 cd6Var = passcodeActivity.V;
                if (cd6Var != null) {
                    bm.g3(cd6Var);
                    passcodeActivity.V = null;
                    break;
                }
                break;
            case 3:
                bm.h3(new t88(passcodeActivity, (byte) 4), passcodeActivity.r0() ? 150L : 1000L);
                break;
            case 4:
                if (passcodeActivity.r0()) {
                    for (ym2 ym2Var : passcodeActivity.n.f) {
                        ym2Var.B(0.0f);
                    }
                    break;
                } else {
                    passcodeActivity.f.a(0.0f);
                    break;
                }
            case 5:
                passcodeActivity.S = false;
                bm.V3(passcodeActivity.r, false);
                break;
            default:
                passcodeActivity.y0();
                break;
        }
    }
}
