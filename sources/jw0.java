// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw0 implements ura {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ura
    public final void L(int i, boolean z) {
        mk6 mk6Var;
        u28 u28Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zw0 zw0Var = ((ix0) obj).x;
                if (i > gl.M(20.0f)) {
                    zw0Var.d(zw0Var.getTopActionBarOffsetY() + (-zw0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                yk6 yk6Var = (yk6) obj;
                if (i > gl.M(20.0f) && yk6Var.r1()) {
                    gl.u1(yk6Var.fragmentView);
                }
                if (i <= gl.M(20.0f) && (mk6Var = yk6Var.U) != null) {
                    mk6Var.run();
                    yk6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= gl.M(20.0f) && (u28Var = passcodeActivity.U) != null) {
                    u28Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                j0d j0dVar = (j0d) obj;
                if (i <= gl.M(20.0f)) {
                    i = 0;
                }
                j0dVar.n = i;
                j0dVar.onInsets(j0dVar.r, j0dVar.s, j0dVar.w, j0dVar.x);
                break;
        }
    }
}
