// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi6 implements m8, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ni6 b;

    public /* synthetic */ gi6(ni6 ni6Var, byte b) {
        this.a = b;
        this.b = ni6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            ni6 ni6Var = this.b;
            if (ni6Var.s.isShowing()) {
                ni6Var.s.d(true);
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        ni6 ni6Var = this.b;
        switch (b) {
            case 1:
                mi6 mi6Var = ni6Var.r;
                if (mi6Var != null) {
                    mi6Var.d();
                    break;
                }
                break;
            default:
                mi6 mi6Var2 = ni6Var.r;
                if (mi6Var2 != null) {
                    mi6Var2.f();
                    break;
                }
                break;
        }
    }
}
