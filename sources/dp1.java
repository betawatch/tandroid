// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements dk9, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ hh7 c;

    public /* synthetic */ dp1(qx1 qx1Var, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = hh7Var;
    }

    @Override // dk9
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        hh7 hh7Var = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", hh7Var.i1());
                    bundle.putLong("report_reaction_from_dialog_id", qx1Var.q6);
                }
                qx1Var.presentFragment(new ProfileActivity(bundle, null));
                qx1Var.T5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", hh7Var.i1());
                    bundle2.putLong("report_reaction_from_dialog_id", qx1Var.q6);
                }
                qx1Var.presentFragment(new ProfileActivity(bundle2, null));
                qx1Var.T5(true);
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        qx1 qx1Var = this.b;
        df[] dfVarArr = {new df(3, qx1Var.Na, qx1Var.getParentActivity())};
        s3d s3dVar = new s3d();
        hh7 hh7Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) hh7Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        s3dVar.media = tL_inputMediaPoll;
        s3dVar.peer = qx1Var.getMessagesController().n1(qx1Var.q6);
        s3dVar.id = hh7Var.i1();
        an.i3(new sp1(qx1Var, dfVarArr, qx1Var.getConnectionsManager().sendRequest(s3dVar, new aq0((Object) qx1Var, (Object) dfVarArr, (Object) s3dVar, (byte) 16)), (byte) 2), 500L);
    }
}
