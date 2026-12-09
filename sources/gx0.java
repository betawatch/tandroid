// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements gva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gva
    public final void M(int i, boolean z) {
        cn6 cn6Var;
        h68 h68Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wx0 wx0Var = ((fy0) obj).x;
                if (i > bm.M(20.0f)) {
                    wx0Var.d(wx0Var.getTopActionBarOffsetY() + (-wx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                nn6 nn6Var = (nn6) obj;
                if (i > bm.M(20.0f) && nn6Var.s1()) {
                    bm.w1(nn6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (cn6Var = nn6Var.U) != null) {
                    cn6Var.run();
                    nn6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (h68Var = passcodeActivity.U) != null) {
                    h68Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                w3d w3dVar = (w3d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                w3dVar.n = i;
                w3dVar.onInsets(w3dVar.r, w3dVar.s, w3dVar.w, w3dVar.x);
                break;
        }
    }
}
