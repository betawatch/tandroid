// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_deletePhoneCallHistory;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tb1(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.Poll poll;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                kc1 kc1Var = (kc1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    kc1Var.getMessagesController().e4(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLMethod_messages_deletePhoneCallHistory tLMethod_messages_deletePhoneCallHistory = new TLMethod_messages_deletePhoneCallHistory();
                        tLMethod_messages_deletePhoneCallHistory.revoke = z;
                        kc1Var.getConnectionsManager().sendRequest(tLMethod_messages_deletePhoneCallHistory, new tb1(b2, kc1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                cn.g3(new jn7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                id2 id2Var = (id2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    id2Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new xuc((byte) 11, id2Var, z));
                    break;
                } else {
                    cn.g3(new bd2(id2Var, (byte) 4));
                    break;
                }
            case 3:
                cn.g3(new gi(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                cn.g3(new jn7(obj, (Object) tLObject, z, (byte) 22));
                break;
            case 5:
                cn.g3(new gi(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                cq7 cq7Var = (cq7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                cq7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    cq7Var.e4(updates, false);
                    break;
                }
                break;
            case 7:
                cn.g3(new fp7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                cn.g3(new fp7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                cn.g3(new m98((rm8) obj, tL_error, tLObject, z));
                break;
            case 10:
                gp8 gp8Var = (gp8) obj;
                if (tLObject != null) {
                    cn.g3(new r47((Object) gp8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                lrc lrcVar = (lrc) obj;
                lrcVar.getClass();
                cn.g3(new fp7((Object) lrcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                cn.g3(new wqc(obj, (Object) tLObject, z, (byte) 6));
                break;
        }
    }
}
