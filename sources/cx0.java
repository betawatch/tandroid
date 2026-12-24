// default package

import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements nya {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nya
    public final void L(int i, boolean z) {
        qo6 qo6Var;
        u88 u88Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sx0 sx0Var = ((by0) obj).x;
                if (i > bm.M(20.0f)) {
                    sx0Var.d(sx0Var.getTopActionBarOffsetY() + (-sx0Var.getOffsetY()));
                    break;
                }
                break;
            case 1:
                cp6 cp6Var = (cp6) obj;
                if (i > bm.M(20.0f) && cp6Var.A1()) {
                    bm.x1(cp6Var.fragmentView);
                }
                if (i <= bm.M(20.0f) && (qo6Var = cp6Var.U) != null) {
                    qo6Var.run();
                    cp6Var.U = null;
                    break;
                }
                break;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (i >= bm.M(20.0f) && (u88Var = passcodeActivity.U) != null) {
                    u88Var.run();
                    passcodeActivity.U = null;
                    break;
                }
                break;
            default:
                a9d a9dVar = (a9d) obj;
                if (i <= bm.M(20.0f)) {
                    i = 0;
                }
                a9dVar.n = i;
                a9dVar.onInsets(a9dVar.r, a9dVar.s, a9dVar.w, a9dVar.x);
                break;
        }
    }
}
