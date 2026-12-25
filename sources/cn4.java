// default package

import android.view.View;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn4 implements we, kn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eo4 b;

    public /* synthetic */ cn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        eo4 eo4Var = this.b;
        wn4 wn4Var = (wn4) eo4Var.T.get(i);
        if (wn4Var == null || !(view instanceof vuc)) {
            return false;
        }
        vuc vucVar = (vuc) view;
        eo4Var.J0(wn4Var, vucVar.getName(), vucVar.getCurrentObject(), wn4Var.g);
        return true;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                eo4Var.E0();
                break;
            case 1:
            default:
                eo4Var.finishFragment();
                break;
            case 2:
                byte b2 = 3;
                ef efVar2 = null;
                if (eo4Var.getParentActivity() != null) {
                    ef efVar3 = new ef(3, null, eo4Var.getParentActivity());
                    efVar3.m0 = false;
                    efVar3.show();
                    efVar2 = efVar3;
                }
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = eo4Var.r.a;
                eo4Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, new o34(eo4Var, efVar2, b2));
                break;
            case 3:
                eo4Var.E0();
                break;
        }
    }
}
