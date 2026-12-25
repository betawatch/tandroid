// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy0 implements i5b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sy0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // i5b
    public final void Q(int i, boolean z) {
        qu6 qu6Var;
        ge8 ge8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                iz0 iz0Var = ((rz0) obj).x;
                if (i > cn.M(20.0f)) {
                    iz0Var.d(iz0Var.getTopActionBarOffsetY() + (-iz0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                bv6 bv6Var = (bv6) obj;
                if (i > cn.M(20.0f) && bv6Var.H1()) {
                    cn.x1(bv6Var.fragmentView);
                }
                if (i <= cn.M(20.0f) && (qu6Var = bv6Var.X) != null) {
                    qu6Var.run();
                    bv6Var.X = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= cn.M(20.0f) && (ge8Var = passcodeActivity.X) != null) {
                    ge8Var.run();
                    passcodeActivity.X = null;
                    break;
                }
                break;
            default:
                ghd ghdVar = (ghd) obj;
                if (i <= cn.M(20.0f)) {
                    i = 0;
                }
                ghdVar.n = i;
                ghdVar.onInsets(ghdVar.r, ghdVar.s, ghdVar.w, ghdVar.x);
                break;
        }
    }
}
