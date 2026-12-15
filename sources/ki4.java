// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki4 implements vd, tf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj4 b;

    public /* synthetic */ ki4(mj4 mj4Var, byte b) {
        this.a = b;
        this.b = mj4Var;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        mj4 mj4Var = this.b;
        dj4 dj4Var = (dj4) mj4Var.Q.get(i);
        if (dj4Var == null || !(view instanceof alc)) {
            return false;
        }
        alc alcVar = (alc) view;
        mj4Var.C0(dj4Var, alcVar.getName(), alcVar.getCurrentObject(), dj4Var.g);
        return true;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        mj4 mj4Var = this.b;
        switch (b) {
            case 0:
                mj4Var.x0();
                break;
            case 1:
            default:
                mj4Var.finishFragment();
                break;
            case 2:
                de deVar2 = null;
                if (mj4Var.getParentActivity() != null) {
                    de deVar3 = new de(3, null, mj4Var.getParentActivity());
                    deVar3.j0 = false;
                    deVar3.show();
                    deVar2 = deVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = mj4Var.r.a;
                mj4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new nz3(mj4Var, deVar2, (byte) 2));
                break;
            case 3:
                mj4Var.x0();
                break;
        }
    }
}
