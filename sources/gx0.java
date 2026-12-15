// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements iwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // iwa
    public final void M(int i, boolean z) {
        yn6 yn6Var;
        x68 x68Var;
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
                io6 io6Var = (io6) obj;
                if (i > bm.M(20.0f) && io6Var.t1()) {
                    bm.w1(io6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (yn6Var = io6Var.U) != null) {
                    yn6Var.run();
                    io6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (x68Var = passcodeActivity.U) != null) {
                    x68Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                f5d f5dVar = (f5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                f5dVar.n = i;
                f5dVar.onInsets(f5dVar.r, f5dVar.s, f5dVar.w, f5dVar.x);
                break;
        }
    }
}
