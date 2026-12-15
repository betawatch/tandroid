// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                bm.f3(new qg7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                fb2 fb2Var = (fb2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    fb2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new elc(b2, fb2Var, z));
                    break;
                } else {
                    bm.f3(new za2(fb2Var, (byte) 3));
                    break;
                }
            case 3:
                bm.f3(new fh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                bm.f3(new qg7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                bm.f3(new fh(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                mj7 mj7Var = (mj7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                mj7Var.F0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    mj7Var.Z3(updates, false);
                    break;
                }
                break;
            case 7:
                bm.f3(new oi7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 8));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                bm.f3(new oi7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 10));
                break;
            case 9:
                bm.f3(new va8((nf8) obj, tL_error, tLObject, z));
                break;
            case 10:
                ai8 ai8Var = (ai8) obj;
                if (tLObject != null) {
                    bm.f3(new iy6(ai8Var, tLObject, z, b2));
                    break;
                }
                break;
            case 11:
                vhc vhcVar = (vhc) obj;
                vhcVar.getClass();
                bm.f3(new oi7((Object) vhcVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                bm.f3(new ytc((WallpapersListActivity) obj, tLObject, z, (byte) 2));
                break;
        }
    }
}
