// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln1 implements x89, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ u87 c;

    public /* synthetic */ ln1(cw1 cw1Var, u87 u87Var, byte b) {
        this.a = b;
        this.b = cw1Var;
        this.c = u87Var;
    }

    @Override // x89
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        u87 u87Var = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", u87Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", cw1Var.l6);
                }
                cw1Var.presentFragment(new ProfileActivity(bundle, null));
                cw1Var.M5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", u87Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", cw1Var.l6);
                }
                cw1Var.presentFragment(new ProfileActivity(bundle2, null));
                cw1Var.M5(true);
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        cw1 cw1Var = this.b;
        qd[] qdVarArr = {new qd(3, cw1Var.Da, cw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        u87 u87Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) u87Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = cw1Var.getMessagesController().j1(cw1Var.l6);
        tL_messages_editMessage.id = u87Var.f1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        pl.f3(new bo1(cw1Var, qdVarArr, cw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new do0((Object) cw1Var, (Object) qdVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
