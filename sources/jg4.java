// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg4 implements ed, jb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh4 b;

    public /* synthetic */ jg4(mh4 mh4Var, byte b) {
        this.a = b;
        this.b = mh4Var;
    }

    @Override // jb9
    public final boolean c(int i, View view) {
        mh4 mh4Var = this.b;
        ch4 ch4Var = (ch4) mh4Var.Q.get(i);
        if (ch4Var == null || !(view instanceof yfc)) {
            return false;
        }
        yfc yfcVar = (yfc) view;
        mh4Var.A0(ch4Var, yfcVar.getName(), yfcVar.getCurrentObject(), ch4Var.g);
        return true;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        mh4 mh4Var = this.b;
        switch (b) {
            case 0:
                mh4Var.v0();
                break;
            case 1:
            default:
                mh4Var.finishFragment();
                break;
            case 2:
                hd hdVar2 = null;
                if (mh4Var.getParentActivity() != null) {
                    hd hdVar3 = new hd(3, null, mh4Var.getParentActivity());
                    hdVar3.j0 = false;
                    hdVar3.show();
                    hdVar2 = hdVar3;
                }
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = mh4Var.r.a;
                mh4Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, new wx3(mh4Var, hdVar2, (byte) 2));
                break;
            case 3:
                mh4Var.v0();
                break;
        }
    }
}
