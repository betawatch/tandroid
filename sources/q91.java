// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ q91(byte b, Object obj, boolean z) {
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
                ia1 ia1Var = (ia1) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    ia1Var.getMessagesController().X3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        ia1Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new q91(b3, ia1Var, z));
                        break;
                    }
                }
                break;
            case 1:
                ol.d3(new de7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                ua2 ua2Var = (ua2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ua2Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.d3(new xgc(b2, ua2Var, z));
                    break;
                } else {
                    ol.d3(new pa2(ua2Var, (byte) 3));
                    break;
                }
            case 3:
                ol.d3(new sg(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                ol.d3(new de7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                ol.d3(new sg(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                zg7 zg7Var = (zg7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                zg7Var.D0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    zg7Var.X3(updates, false);
                    break;
                }
                break;
            case 7:
                ol.d3(new qf7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 7));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                ol.d3(new qf7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 9:
                ol.d3(new bb8((wb8) obj, tL_error, tLObject, z));
                break;
            case 10:
                ke8 ke8Var = (ke8) obj;
                if (tLObject != null) {
                    ol.d3(new sv6(ke8Var, tLObject, z, b2));
                    break;
                }
                break;
            case 11:
                pdc pdcVar = (pdc) obj;
                pdcVar.getClass();
                ol.d3(new qf7((Object) pdcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                ol.d3(new i2d((WallpapersListActivity) obj, tLObject, z, b3));
                break;
        }
    }
}
