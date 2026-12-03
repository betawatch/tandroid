// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements w89, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ s87 c;

    public /* synthetic */ kn1(bw1 bw1Var, s87 s87Var, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = s87Var;
    }

    @Override // w89
    public final void k(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        s87 s87Var = this.c;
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
                    bundle.putInt("report_reaction_message_id", s87Var.e1());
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
                    bundle2.putInt("report_reaction_message_id", s87Var.e1());
                    bundle2.putLong("report_reaction_from_dialog_id", bw1Var.l6);
                }
                bw1Var.presentFragment(new ProfileActivity(bundle2, null));
                bw1Var.M5(true);
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        bw1 bw1Var = this.b;
        pd[] pdVarArr = {new pd(3, bw1Var.Da, bw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        s87 s87Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s87Var.k.media;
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
        tL_messages_editMessage.id = s87Var.e1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        ol.e3(new ao1(bw1Var, pdVarArr, bw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new co0((Object) bw1Var, (Object) pdVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
