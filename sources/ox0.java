// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ox0 implements yua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ox0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yua
    public final void R(int i, boolean z) {
        fo6 fo6Var;
        h78 h78Var;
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
                po6 po6Var = (po6) obj;
                if (i > nm.M(20.0f) && po6Var.H1()) {
                    nm.x1(po6Var.fragmentView);
                }
                if (i <= nm.M(20.0f) && (fo6Var = po6Var.X) != null) {
                    fo6Var.run();
                    po6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= nm.M(20.0f) && (h78Var = passcodeActivity.X) != null) {
                    h78Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                jsf jsfVar = (jsf) obj;
                if (i <= nm.M(20.0f)) {
                    i = 0;
                }
                jsfVar.n = i;
                jsfVar.onInsets(jsfVar.r, jsfVar.s, jsfVar.w, jsfVar.x);
                break;
        }
    }
}
