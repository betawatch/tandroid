// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements lwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lwa
    public final void M(int i, boolean z) {
        ao6 ao6Var;
        a78 a78Var;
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
                ko6 ko6Var = (ko6) obj;
                if (i > bm.M(20.0f) && ko6Var.t1()) {
                    bm.w1(ko6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (ao6Var = ko6Var.U) != null) {
                    ao6Var.run();
                    ko6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (a78Var = passcodeActivity.U) != null) {
                    a78Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                p5d p5dVar = (p5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                p5dVar.n = i;
                p5dVar.onInsets(p5dVar.r, p5dVar.s, p5dVar.w, p5dVar.x);
                break;
        }
    }
}
