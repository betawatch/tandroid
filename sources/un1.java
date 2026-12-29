// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements ud9, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ dc7 c;

    public /* synthetic */ un1(yv1 yv1Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = dc7Var;
    }

    @Override // ud9
    public final void e(long j, cic cicVar) {
        byte b = this.a;
        dc7 dc7Var = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (cicVar != null && cicVar.reaction != null) {
                    bundle.putInt("report_reaction_message_id", dc7Var.j1());
                    bundle.putLong("report_reaction_from_dialog_id", yv1Var.q6);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle, null));
                yv1Var.T5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (cicVar != null && cicVar.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", dc7Var.j1());
                    bundle2.putLong("report_reaction_from_dialog_id", yv1Var.q6);
                }
                yv1Var.presentFragment(new ProfileActivity(bundle2, null));
                yv1Var.T5(true);
                break;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        yv1 yv1Var = this.b;
        ze[] zeVarArr = {new ze(3, yv1Var.Na, yv1Var.getParentActivity())};
        xzd xzdVar = new xzd();
        dc7 dc7Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) dc7Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        nmc nmcVar = new nmc();
        tL_inputMediaPoll.poll = nmcVar;
        gmc gmcVar = tL_messageMediaPoll.poll;
        nmcVar.id = gmcVar.id;
        nmcVar.question = gmcVar.question;
        nmcVar.answers = gmcVar.answers;
        nmcVar.closed = true;
        xzdVar.media = tL_inputMediaPoll;
        xzdVar.peer = yv1Var.getMessagesController().n1(yv1Var.q6);
        xzdVar.id = dc7Var.j1();
        nm.i3(new jo1(yv1Var, zeVarArr, yv1Var.getConnectionsManager().sendRequest(xzdVar, new dp0((Object) yv1Var, (Object) zeVarArr, (Object) xzdVar, (byte) 16)), (byte) 2), 500L);
    }
}
