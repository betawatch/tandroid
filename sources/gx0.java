// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements owa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // owa
    public final void M(int i, boolean z) {
        do6 do6Var;
        d78 d78Var;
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
                no6 no6Var = (no6) obj;
                if (i > bm.M(20.0f) && no6Var.t1()) {
                    bm.w1(no6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (do6Var = no6Var.U) != null) {
                    do6Var.run();
                    no6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (d78Var = passcodeActivity.U) != null) {
                    d78Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                t5d t5dVar = (t5d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                t5dVar.n = i;
                t5dVar.onInsets(t5dVar.r, t5dVar.s, t5dVar.w, t5dVar.x);
                break;
        }
    }
}
