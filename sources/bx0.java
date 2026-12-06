// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx0 implements jua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jua
    public final void M(int i, boolean z) {
        xl6 xl6Var;
        z48 z48Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rx0 rx0Var = ((ay0) obj).x;
                if (i > ul.M(20.0f)) {
                    rx0Var.d(rx0Var.getTopActionBarOffsetY() + (-rx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                im6 im6Var = (im6) obj;
                if (i > ul.M(20.0f) && im6Var.s1()) {
                    ul.v1(im6Var.fragmentView);
                }
                if (i <= ul.M(20.0f) && (xl6Var = im6Var.U) != null) {
                    xl6Var.run();
                    im6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= ul.M(20.0f) && (z48Var = passcodeActivity.U) != null) {
                    z48Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                b3d b3dVar = (b3d) obj;
                if (i <= ul.M(20.0f)) {
                    i = 0;
                }
                b3dVar.n = i;
                b3dVar.onInsets(b3dVar.r, b3dVar.s, b3dVar.w, b3dVar.x);
                break;
        }
    }
}
