// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox0 implements twa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ox0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // twa
    public final void R(int i, boolean z) {
        ap6 ap6Var;
        z88 z88Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ey0 ey0Var = ((ny0) obj).x;
                if (i > nm.M(20.0f)) {
                    ey0Var.d(ey0Var.getTopActionBarOffsetY() + (-ey0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                kp6 kp6Var = (kp6) obj;
                if (i > nm.M(20.0f) && kp6Var.H1()) {
                    nm.x1(kp6Var.fragmentView);
                }
                if (i <= nm.M(20.0f) && (ap6Var = kp6Var.X) != null) {
                    ap6Var.run();
                    kp6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= nm.M(20.0f) && (z88Var = passcodeActivity.X) != null) {
                    z88Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                dwf dwfVar = (dwf) obj;
                if (i <= nm.M(20.0f)) {
                    i = 0;
                }
                dwfVar.n = i;
                dwfVar.onInsets(dwfVar.r, dwfVar.s, dwfVar.w, dwfVar.x);
                break;
        }
    }
}
