// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hc6 implements m8, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc6 b;

    public /* synthetic */ hc6(oc6 oc6Var, byte b) {
        this.a = b;
        this.b = oc6Var;
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0) {
            oc6 oc6Var = this.b;
            if (oc6Var.s.isShowing()) {
                oc6Var.s.d(true);
            }
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        oc6 oc6Var = this.b;
        switch (b) {
            case 1:
                nc6 nc6Var = oc6Var.r;
                if (nc6Var != null) {
                    nc6Var.d();
                    break;
                }
                break;
            default:
                nc6 nc6Var2 = oc6Var.r;
                if (nc6Var2 != null) {
                    nc6Var2.g();
                    break;
                }
                break;
        }
    }
}
