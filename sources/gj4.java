// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj4 implements re, sg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik4 b;

    public /* synthetic */ gj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        ik4 ik4Var = this.b;
        ak4 ak4Var = (ak4) ik4Var.T.get(i);
        if (ak4Var == null || !(view instanceof q9f)) {
            return false;
        }
        q9f q9fVar = (q9f) view;
        ik4Var.J0(ak4Var, q9fVar.getName(), q9fVar.getCurrentObject(), ak4Var.g);
        return true;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                ik4Var.E0();
                break;
            case 1:
            default:
                ik4Var.finishFragment();
                break;
            case 2:
                byte b2 = 3;
                ze zeVar2 = null;
                if (ik4Var.getParentActivity() != null) {
                    ze zeVar3 = new ze(3, null, ik4Var.getParentActivity());
                    zeVar3.m0 = false;
                    zeVar3.show();
                    zeVar2 = zeVar3;
                }
                c7e c7eVar = new c7e();
                c7eVar.id = ik4Var.r.a;
                ik4Var.getConnectionsManager().sendRequest(c7eVar, new j04(ik4Var, zeVar2, b2));
                break;
            case 3:
                ik4Var.E0();
                break;
        }
    }
}
