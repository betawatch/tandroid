// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class of4 implements fe, k99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rg4 b;

    public /* synthetic */ of4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override // k99
    public final boolean d(int i, View view) {
        rg4 rg4Var = this.b;
        ig4 ig4Var = (ig4) rg4Var.Q.get(i);
        if (ig4Var == null || !(view instanceof xdc)) {
            return false;
        }
        xdc xdcVar = (xdc) view;
        rg4Var.B0(ig4Var, xdcVar.getName(), xdcVar.getCurrentObject(), ig4Var.g);
        return true;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                rg4Var.w0();
                break;
            case 1:
            default:
                rg4Var.finishFragment();
                break;
            case 2:
                ie ieVar2 = null;
                if (rg4Var.getParentActivity() != null) {
                    ie ieVar3 = new ie(3, null, rg4Var.getParentActivity());
                    ieVar3.j0 = false;
                    ieVar3.show();
                    ieVar2 = ieVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = rg4Var.r.a;
                rg4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new sx3(rg4Var, ieVar2, (byte) 2));
                break;
            case 3:
                rg4Var.w0();
                break;
        }
    }
}
