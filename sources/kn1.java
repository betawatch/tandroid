// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements fa9, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ e97 c;

    public /* synthetic */ kn1(bw1 bw1Var, e97 e97Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = e97Var;
    }

    @Override // fa9
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        e97 e97Var = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", e97Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", bw1Var.l6);
                }
                bw1Var.presentFragment(new ProfileActivity(bundle, null));
                bw1Var.M5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", e97Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", bw1Var.l6);
                }
                bw1Var.presentFragment(new ProfileActivity(bundle2, null));
                bw1Var.M5(true);
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        bw1 bw1Var = this.b;
        qd[] qdVarArr = {new qd(3, bw1Var.Da, bw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        e97 e97Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) e97Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = bw1Var.getMessagesController().j1(bw1Var.l6);
        tL_messages_editMessage.id = e97Var.f1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        pl.f3(new zn1(bw1Var, qdVarArr, bw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new do0((Object) bw1Var, (Object) qdVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
