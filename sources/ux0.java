// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux0 implements k4b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ux0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k4b
    public final void Q(int i, boolean z) {
        jt6 jt6Var;
        rd8 rd8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ky0 ky0Var = ((ty0) obj).x;
                if (i > cm.M(20.0f)) {
                    ky0Var.d(ky0Var.getTopActionBarOffsetY() + (-ky0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                ut6 ut6Var = (ut6) obj;
                if (i > cm.M(20.0f) && ut6Var.A1()) {
                    cm.w1(ut6Var.fragmentView);
                }
                if (i <= cm.M(20.0f) && (jt6Var = ut6Var.X) != null) {
                    jt6Var.run();
                    ut6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= cm.M(20.0f) && (rd8Var = passcodeActivity.X) != null) {
                    rd8Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                bgd bgdVar = (bgd) obj;
                if (i <= cm.M(20.0f)) {
                    i = 0;
                }
                bgdVar.n = i;
                bgdVar.onInsets(bgdVar.r, bgdVar.s, bgdVar.w, bgdVar.x);
                break;
        }
    }
}
