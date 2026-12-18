// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mo1 implements oj9, wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ ug7 c;

    public /* synthetic */ mo1(zw1 zw1Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = ug7Var;
    }

    @Override // oj9
    public final void h(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        ug7 ug7Var = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", ug7Var.f1());
                    bundle.putLong("report_reaction_from_dialog_id", zw1Var.o6);
                }
                zw1Var.presentFragment(new ProfileActivity(bundle, null));
                zw1Var.S5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", ug7Var.f1());
                    bundle2.putLong("report_reaction_from_dialog_id", zw1Var.o6);
                }
                zw1Var.presentFragment(new ProfileActivity(bundle2, null));
                zw1Var.S5(true);
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        zw1 zw1Var = this.b;
        ee[] eeVarArr = {new ee(3, zw1Var.Ka, zw1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        ug7 ug7Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) ug7Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = zw1Var.getMessagesController().j1(zw1Var.o6);
        tL_messages_editMessage.id = ug7Var.f1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        cm.g3(new bp1(zw1Var, eeVarArr, zw1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new ep0((Object) zw1Var, (Object) eeVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
