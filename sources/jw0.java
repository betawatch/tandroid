// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jw0 implements vra {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vra
    public final void M(int i, boolean z) {
        lk6 lk6Var;
        v28 v28Var;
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
                xk6 xk6Var = (xk6) obj;
                if (i > gl.M(20.0f) && xk6Var.s1()) {
                    gl.u1(xk6Var.fragmentView);
                }
                if (i <= gl.M(20.0f) && (lk6Var = xk6Var.U) != null) {
                    lk6Var.run();
                    xk6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= gl.M(20.0f) && (v28Var = passcodeActivity.U) != null) {
                    v28Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                k0d k0dVar = (k0d) obj;
                if (i <= gl.M(20.0f)) {
                    i = 0;
                }
                k0dVar.n = i;
                k0dVar.onInsets(k0dVar.r, k0dVar.s, k0dVar.w, k0dVar.x);
                break;
        }
    }
}
