// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh4 implements md, bc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi4 b;

    public /* synthetic */ dh4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        gi4 gi4Var = this.b;
        wh4 wh4Var = (wh4) gi4Var.Q.get(i);
        if (wh4Var == null || !(view instanceof ugc)) {
            return false;
        }
        ugc ugcVar = (ugc) view;
        gi4Var.B0(wh4Var, ugcVar.getName(), ugcVar.getCurrentObject(), wh4Var.g);
        return true;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                gi4Var.w0();
                break;
            case 1:
            default:
                gi4Var.finishFragment();
                break;
            case 2:
                pd pdVar2 = null;
                if (gi4Var.getParentActivity() != null) {
                    pd pdVar3 = new pd(3, null, gi4Var.getParentActivity());
                    pdVar3.j0 = false;
                    pdVar3.show();
                    pdVar2 = pdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = gi4Var.r.a;
                gi4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new py3(gi4Var, pdVar2, (byte) 2));
                break;
            case 3:
                gi4Var.w0();
                break;
        }
    }
}
