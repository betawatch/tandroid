// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb6 implements m8, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac6 b;

    public /* synthetic */ tb6(ac6 ac6Var, byte b) {
        this.a = b;
        this.b = ac6Var;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            ac6 ac6Var = this.b;
            if (ac6Var.s.isShowing()) {
                ac6Var.s.d(true);
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        ac6 ac6Var = this.b;
        switch (b) {
            case 1:
                zb6 zb6Var = ac6Var.r;
                if (zb6Var != null) {
                    zb6Var.e();
                    break;
                }
                break;
            default:
                zb6 zb6Var2 = ac6Var.r;
                if (zb6Var2 != null) {
                    zb6Var2.h();
                    break;
                }
                break;
        }
    }
}
