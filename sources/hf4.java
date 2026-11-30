// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hf4 implements ed, b99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg4 b;

    public /* synthetic */ hf4(kg4 kg4Var, byte b) {
        this.a = b;
        this.b = kg4Var;
    }

    @Override // b99
    public final boolean e(int i, View view) {
        kg4 kg4Var = this.b;
        bg4 bg4Var = (bg4) kg4Var.Q.get(i);
        if (bg4Var == null || !(view instanceof mdc)) {
            return false;
        }
        mdc mdcVar = (mdc) view;
        kg4Var.A0(bg4Var, mdcVar.getName(), mdcVar.getCurrentObject(), bg4Var.g);
        return true;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kg4 kg4Var = this.b;
        switch (b) {
            case 0:
                kg4Var.u0();
                break;
            case 1:
            default:
                kg4Var.finishFragment();
                break;
            case 2:
                hd hdVar2 = null;
                if (kg4Var.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, kg4Var.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = kg4Var.r.a;
                kg4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new vw3(kg4Var, hdVar2, (byte) 2));
                break;
            case 3:
                kg4Var.u0();
                break;
        }
    }
}
