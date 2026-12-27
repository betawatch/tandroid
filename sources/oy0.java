// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy0 implements b5b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oy0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // b5b
    public final void Q(int i, boolean z) {
        lu6 lu6Var;
        be8 be8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ez0 ez0Var = ((nz0) obj).x;
                if (i > an.M(20.0f)) {
                    ez0Var.d(ez0Var.getTopActionBarOffsetY() + (-ez0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                vu6 vu6Var = (vu6) obj;
                if (i > an.M(20.0f) && vu6Var.H1()) {
                    an.x1(vu6Var.fragmentView);
                }
                if (i <= an.M(20.0f) && (lu6Var = vu6Var.X) != null) {
                    lu6Var.run();
                    vu6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= an.M(20.0f) && (be8Var = passcodeActivity.X) != null) {
                    be8Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                i0f i0fVar = (i0f) obj;
                if (i <= an.M(20.0f)) {
                    i = 0;
                }
                i0fVar.n = i;
                i0fVar.onInsets(i0fVar.r, i0fVar.s, i0fVar.w, i0fVar.x);
                break;
        }
    }
}
