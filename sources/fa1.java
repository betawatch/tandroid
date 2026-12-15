// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fa1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fa1(byte b, Object obj, boolean z) {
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
                wa1 wa1Var = (wa1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    wa1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        wa1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new fa1(b3, wa1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                bm.f3(new pg7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                fb2 fb2Var = (fb2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    fb2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new clc(b2, fb2Var, z));
                    break;
                } else {
                    bm.f3(new za2(fb2Var, (byte) 3));
                    break;
                }
            case 3:
                bm.f3(new fh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                bm.f3(new pg7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                bm.f3(new fh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                lj7 lj7Var = (lj7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                lj7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    lj7Var.Z3(updates, false);
                    break;
                }
                break;
            case 7:
                bm.f3(new ni7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                bm.f3(new ni7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                bm.f3(new ua8((mf8) obj, tL_error, tLObject, z));
                break;
            case 10:
                zh8 zh8Var = (zh8) obj;
                if (tLObject != null) {
                    bm.f3(new hy6(zh8Var, tLObject, z, b2));
                    break;
                }
                break;
            case 11:
                thc thcVar = (thc) obj;
                thcVar.getClass();
                bm.f3(new ni7((Object) thcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                bm.f3(new wtc((WallpapersListActivity) obj, tLObject, z, (byte) 2));
                break;
        }
    }
}
