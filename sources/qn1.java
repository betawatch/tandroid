// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn1 implements oa9, td {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ k97 c;

    public /* synthetic */ qn1(gw1 gw1Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = k97Var;
    }

    @Override // oa9
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        k97 k97Var = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", k97Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", gw1Var.l6);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle, null));
                gw1Var.M5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", k97Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", gw1Var.l6);
                }
                gw1Var.presentFragment(new ProfileActivity(bundle2, null));
                gw1Var.M5(true);
                break;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        gw1 gw1Var = this.b;
        wd[] wdVarArr = {new wd(3, gw1Var.Da, gw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        k97 k97Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) k97Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = gw1Var.getMessagesController().j1(gw1Var.l6);
        tL_messages_editMessage.id = k97Var.f1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        ul.f3(new fo1(gw1Var, wdVarArr, gw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new io0((Object) gw1Var, (Object) wdVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
