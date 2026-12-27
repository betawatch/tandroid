// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy0 implements a6b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oy0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a6b
    public final void Q(int i, boolean z) {
        nu6 nu6Var;
        bf8 bf8Var;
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
                xu6 xu6Var = (xu6) obj;
                if (i > an.M(20.0f) && xu6Var.H1()) {
                    an.x1(xu6Var.fragmentView);
                }
                if (i <= an.M(20.0f) && (nu6Var = xu6Var.X) != null) {
                    nu6Var.run();
                    xu6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= an.M(20.0f) && (bf8Var = passcodeActivity.X) != null) {
                    bf8Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                x1f x1fVar = (x1f) obj;
                if (i <= an.M(20.0f)) {
                    i = 0;
                }
                x1fVar.n = i;
                x1fVar.onInsets(x1fVar.r, x1fVar.s, x1fVar.w, x1fVar.x);
                break;
        }
    }
}
