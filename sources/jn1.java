// default package

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn1 implements d69, fe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ s67 c;

    public /* synthetic */ jn1(zv1 zv1Var, s67 s67Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = s67Var;
    }

    @Override // d69
    public final void i(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        s67 s67Var = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.getClass();
                Bundle bundle = new Bundle();
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle.putInt("report_reaction_message_id", s67Var.e1());
                    bundle.putLong("report_reaction_from_dialog_id", zv1Var.l6);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                zv1Var.M5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", s67Var.e1());
                    bundle2.putLong("report_reaction_from_dialog_id", zv1Var.l6);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle2, null));
                zv1Var.M5(true);
                break;
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        zv1 zv1Var = this.b;
        ie[] ieVarArr = {new ie(3, zv1Var.Ca, zv1Var.getParentActivity())};
        TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
        s67 s67Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) s67Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tL_messages_editMessage.media = tL_inputMediaPoll;
        tL_messages_editMessage.peer = zv1Var.getMessagesController().k1(zv1Var.l6);
        tL_messages_editMessage.id = s67Var.e1();
        tL_messages_editMessage.flags |= TLObject.FLAG_14;
        hm.d3(new zn1(zv1Var, ieVarArr, zv1Var.getConnectionsManager().sendRequest(tL_messages_editMessage, new fo0((Object) zv1Var, (Object) ieVarArr, (Object) tL_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
