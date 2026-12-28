// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tn1 implements cc9, re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ xa7 c;

    public /* synthetic */ tn1(yv1 yv1Var, xa7 xa7Var, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = xa7Var;
    }

    @Override // cc9
    public final void e(long j, kfc kfcVar) {
        byte b = this.a;
        xa7 xa7Var = this.c;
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
                if (kfcVar != null && kfcVar.reaction != null) {
                    bundle.putInt("report_reaction_message_id", xa7Var.j1());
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
                if (kfcVar != null && kfcVar.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", xa7Var.j1());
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
        cxd cxdVar = new cxd();
        xa7 xa7Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) xa7Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        vjc vjcVar = new vjc();
        tL_inputMediaPoll.poll = vjcVar;
        ojc ojcVar = tL_messageMediaPoll.poll;
        vjcVar.id = ojcVar.id;
        vjcVar.question = ojcVar.question;
        vjcVar.answers = ojcVar.answers;
        vjcVar.closed = true;
        cxdVar.media = tL_inputMediaPoll;
        cxdVar.peer = yv1Var.getMessagesController().n1(yv1Var.q6);
        cxdVar.id = xa7Var.j1();
        nm.i3(new io1(yv1Var, zeVarArr, yv1Var.getConnectionsManager().sendRequest(cxdVar, new dp0((Object) yv1Var, (Object) zeVarArr, (Object) cxdVar, (byte) 16)), (byte) 2), 500L);
    }
}
