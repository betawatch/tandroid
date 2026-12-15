// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li4 implements vd, wf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj4 b;

    public /* synthetic */ li4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        nj4 nj4Var = this.b;
        ej4 ej4Var = (ej4) nj4Var.Q.get(i);
        if (ej4Var == null || !(view instanceof elc)) {
            return false;
        }
        elc elcVar = (elc) view;
        nj4Var.C0(ej4Var, elcVar.getName(), elcVar.getCurrentObject(), ej4Var.g);
        return true;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                nj4Var.x0();
                break;
            case 1:
            default:
                nj4Var.finishFragment();
                break;
            case 2:
                de deVar2 = null;
                if (nj4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, nj4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = nj4Var.r.a;
                nj4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new oz3(nj4Var, deVar2, (byte) 2));
                break;
            case 3:
                nj4Var.x0();
                break;
        }
    }
}
