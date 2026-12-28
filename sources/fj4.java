// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj4 implements re, af9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;

    public /* synthetic */ fj4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        hk4 hk4Var = this.b;
        zj4 zj4Var = (zj4) hk4Var.T.get(i);
        if (zj4Var == null || !(view instanceof y5f)) {
            return false;
        }
        y5f y5fVar = (y5f) view;
        hk4Var.J0(zj4Var, y5fVar.getName(), y5fVar.getCurrentObject(), zj4Var.g);
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.E0();
                break;
            case 1:
            default:
                hk4Var.finishFragment();
                break;
            case 2:
                byte b2 = 3;
                ze zeVar2 = null;
                if (hk4Var.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, hk4Var.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                f4e f4eVar = new f4e();
                f4eVar.id = hk4Var.r.a;
                hk4Var.getConnectionsManager().sendRequest(f4eVar, new i04(hk4Var, zeVar2, b2));
                break;
            case 3:
                hk4Var.E0();
                break;
        }
    }
}
