// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements mwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // mwa
    public final void M(int i, boolean z) {
        bo6 bo6Var;
        b78 b78Var;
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
                lo6 lo6Var = (lo6) obj;
                if (i > bm.M(20.0f) && lo6Var.t1()) {
                    bm.w1(lo6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (bo6Var = lo6Var.U) != null) {
                    bo6Var.run();
                    lo6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (b78Var = passcodeActivity.U) != null) {
                    b78Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                r5d r5dVar = (r5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                r5dVar.n = i;
                r5dVar.onInsets(r5dVar.r, r5dVar.s, r5dVar.w, r5dVar.x);
                break;
        }
    }
}
