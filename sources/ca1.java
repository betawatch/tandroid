// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ca1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Poll poll;
        byte b = this.a;
        byte b2 = 11;
        byte b3 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ta1 ta1Var = (ta1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ta1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        ta1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new ca1(b3, ta1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                am.f3(new pf7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                cb2 cb2Var = (cb2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    cb2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new cjc(b2, cb2Var, z));
                    break;
                } else {
                    am.f3(new wa2(cb2Var, (byte) 3));
                    break;
                }
            case 3:
                am.f3(new eh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                am.f3(new pf7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                am.f3(new eh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                li7 li7Var = (li7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                li7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    li7Var.Z3(updates, false);
                    break;
                }
                break;
            case 7:
                am.f3(new nh7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                am.f3(new nh7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                am.f3(new p98((he8) obj, tL_error, tLObject, z));
                break;
            case 10:
                vg8 vg8Var = (vg8) obj;
                if (tLObject != null) {
                    am.f3(new jx6(vg8Var, tLObject, z, b2));
                    break;
                }
                break;
            case 11:
                tfc tfcVar = (tfc) obj;
                tfcVar.getClass();
                am.f3(new nh7((Object) tfcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                am.f3(new vrc((WallpapersListActivity) obj, tLObject, z, (byte) 2));
                break;
        }
    }
}
