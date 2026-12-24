// default package

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn1 implements oe9, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ fc7 c;

    public /* synthetic */ nn1(zv1 zv1Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = fc7Var;
    }

    @Override // oe9
    public final void j(long j, TLRPC.MessagePeerReaction messagePeerReaction) {
        byte b = this.a;
        fc7 fc7Var = this.c;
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
                    bundle.putInt("report_reaction_message_id", fc7Var.i1());
                    bundle.putLong("report_reaction_from_dialog_id", zv1Var.m6);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle, null));
                zv1Var.L5(true);
                break;
            default:
                Bundle bundle2 = new Bundle();
                if (j > 0) {
                    bundle2.putLong("user_id", j);
                } else {
                    bundle2.putLong("chat_id", -j);
                }
                if (messagePeerReaction != null && messagePeerReaction.reaction != null) {
                    bundle2.putInt("report_reaction_message_id", fc7Var.i1());
                    bundle2.putLong("report_reaction_from_dialog_id", zv1Var.m6);
                }
                zv1Var.presentFragment(new ProfileActivity(bundle2, null));
                zv1Var.L5(true);
                break;
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        zv1 zv1Var = this.b;
        de[] deVarArr = {new de(3, zv1Var.Ia, zv1Var.getParentActivity())};
        TLMethod_messages_editMessage tLMethod_messages_editMessage = new TLMethod_messages_editMessage();
        fc7 fc7Var = this.c;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fc7Var.k.media;
        TLRPC.TL_inputMediaPoll tL_inputMediaPoll = new TLRPC.TL_inputMediaPoll();
        TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
        tL_inputMediaPoll.poll = tL_poll;
        TLRPC.Poll poll = tL_messageMediaPoll.poll;
        tL_poll.id = poll.id;
        tL_poll.question = poll.question;
        tL_poll.answers = poll.answers;
        tL_poll.closed = true;
        tLMethod_messages_editMessage.media = tL_inputMediaPoll;
        tLMethod_messages_editMessage.peer = zv1Var.getMessagesController().l1(zv1Var.m6);
        tLMethod_messages_editMessage.id = fc7Var.i1();
        bm.h3(new co1(zv1Var, deVarArr, zv1Var.getConnectionsManager().sendRequest(tLMethod_messages_editMessage, new mo0((Object) zv1Var, (Object) deVarArr, (Object) tLMethod_messages_editMessage, (byte) 16)), (byte) 2), 500L);
    }
}
