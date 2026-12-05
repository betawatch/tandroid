// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r91(byte b, Object obj, boolean z) {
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
                ja1 ja1Var = (ja1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ja1Var.getMessagesController().Z3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        ja1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new r91(b3, ja1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                pl.e3(new re7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                ua2 ua2Var = (ua2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ua2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.e3(new mic(b2, ua2Var, z));
                    break;
                } else {
                    pl.e3(new pa2(ua2Var, (byte) 3));
                    break;
                }
            case 3:
                pl.e3(new tg(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                pl.e3(new re7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                pl.e3(new tg(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                kh7 kh7Var = (kh7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                kh7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    kh7Var.Z3(updates, false);
                    break;
                }
                break;
            case 7:
                pl.e3(new ag7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                pl.e3(new ag7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 11));
                break;
            case 9:
                pl.e3(new bc8((ed8) obj, tL_error, tLObject, z));
                break;
            case 10:
                sf8 sf8Var = (sf8) obj;
                if (tLObject != null) {
                    pl.e3(new dw6(sf8Var, tLObject, z, b2));
                    break;
                }
                break;
            case 11:
                efc efcVar = (efc) obj;
                efcVar.getClass();
                pl.e3(new ag7((Object) efcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                pl.e3(new htc((WallpapersListActivity) obj, tLObject, z, (byte) 1));
                break;
        }
    }
}
