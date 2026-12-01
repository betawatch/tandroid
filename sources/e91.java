// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e91 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e91(byte b, Object obj, boolean z) {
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
                w91 w91Var = (w91) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedFoundMessages tL_messages_affectedFoundMessages = (TLRPC.TL_messages_affectedFoundMessages) tLObject;
                    TL_update.TL_updateDeleteMessages tL_updateDeleteMessages = new TL_update.TL_updateDeleteMessages();
                    tL_updateDeleteMessages.messages = tL_messages_affectedFoundMessages.messages;
                    tL_updateDeleteMessages.pts = tL_messages_affectedFoundMessages.pts;
                    tL_updateDeleteMessages.pts_count = tL_messages_affectedFoundMessages.pts_count;
                    TLRPC.TL_updates tL_updates = new TLRPC.TL_updates();
                    tL_updates.updates.add(tL_updateDeleteMessages);
                    w91Var.getMessagesController().Y3(tL_updates, false);
                    if (tL_messages_affectedFoundMessages.offset != 0) {
                        TLRPC.TL_messages_deletePhoneCallHistory tL_messages_deletePhoneCallHistory = new TLRPC.TL_messages_deletePhoneCallHistory();
                        tL_messages_deletePhoneCallHistory.revoke = z;
                        w91Var.getConnectionsManager().sendRequest(tL_messages_deletePhoneCallHistory, new e91(b3, w91Var, z));
                        break;
                    }
                }
                break;
            case 1:
                gl.d3(new kd7(obj, (Object) tLObject, z, (byte) 10));
                break;
            case 2:
                ha2 ha2Var = (ha2) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    ha2Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new cgc(b2, ha2Var, z));
                    break;
                } else {
                    gl.d3(new ca2(ha2Var, (byte) 3));
                    break;
                }
            case 3:
                gl.d3(new kg(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 4:
                gl.d3(new kd7(obj, (Object) tLObject, z, (byte) 21));
                break;
            case 5:
                gl.d3(new kg(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 21));
                break;
            case 6:
                fg7 fg7Var = (fg7) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (z) {
                        for (int i = 0; i < updates.updates.size(); i++) {
                            TLRPC.Update update = updates.updates.get(i);
                            if ((update instanceof TL_update.TL_updateMessagePoll) && (poll = ((TL_update.TL_updateMessagePoll) update).poll) != null && !poll.closed) {
                                fg7Var.D0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    fg7Var.Y3(updates, false);
                    break;
                }
                break;
            case 7:
                gl.d3(new we7(obj, (Object) tL_error, (Object) tLObject, this.b, (byte) 7));
                break;
            case 8:
                p pVar = (p) obj;
                pVar.getClass();
                gl.d3(new we7((Object) pVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 9));
                break;
            case 9:
                gl.d3(new la8((gb8) obj, tL_error, tLObject, z));
                break;
            case 10:
                ud8 ud8Var = (ud8) obj;
                if (tLObject != null) {
                    gl.d3(new yu6(ud8Var, tLObject, z, b2));
                    break;
                }
                break;
            case 11:
                ucc uccVar = (ucc) obj;
                uccVar.getClass();
                gl.d3(new we7((Object) uccVar, (Object) tL_error, (Object) tLObject, this.b, (byte) 19));
                break;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                gl.d3(new j1d((WallpapersListActivity) obj, tLObject, z, b3));
                break;
        }
    }
}
