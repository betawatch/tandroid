// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        byte b2 = 3;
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
                bm.f3(new bg7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                eb2 eb2Var = (eb2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    eb2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new mjc((byte) 11, eb2Var, z));
                    break;
                } else {
                    bm.f3(new ya2(eb2Var, b2));
                    break;
                }
            case 3:
                bm.f3(new fh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                bm.f3(new bg7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                bm.f3(new fh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                xi7 xi7Var = (xi7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                xi7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    xi7Var.Z3(updates, false);
                    break;
                }
                break;
            case 7:
                bm.f3(new nh7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                bm.f3(new nh7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 11));
                break;
            case 9:
                bm.f3(new wd8((qe8) obj, tL_error, tLObject, z));
                break;
            case 10:
                eh8 eh8Var = (eh8) obj;
                if (tLObject != null) {
                    bm.f3(new ox6((Object) eh8Var, (Object) tLObject, z, (byte) 12));
                    break;
                }
                break;
            case 11:
                fgc fgcVar = (fgc) obj;
                fgcVar.getClass();
                bm.f3(new nh7((Object) fgcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 20));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                bm.f3(new ymc((WallpapersListActivity) obj, tLObject, z, b2));
                break;
        }
    }
}
