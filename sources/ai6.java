// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai6 implements m8, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi6 b;

    public /* synthetic */ ai6(hi6 hi6Var, byte b) {
        this.a = b;
        this.b = hi6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            hi6 hi6Var = this.b;
            if (hi6Var.s.isShowing()) {
                hi6Var.s.d(true);
            }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        hi6 hi6Var = this.b;
        switch (b) {
            case 1:
                gi6 gi6Var = hi6Var.r;
                if (gi6Var != null) {
                    gi6Var.d();
                    break;
                }
                break;
            default:
                gi6 gi6Var2 = hi6Var.r;
                if (gi6Var2 != null) {
                    gi6Var2.f();
                    break;
                }
                break;
        }
    }
}
