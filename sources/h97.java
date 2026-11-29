// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class h97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ h97(ye7 ye7Var, long j, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ye7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    hm.c3(new ya7(ye7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    ye7Var.getClass();
                    break;
                } else {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    ye7Var.getClass();
                    break;
                } else {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 10:
                ye7Var.getMessagesStorage().r1(j);
                break;
            case 11:
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ye7 ye7Var2 = this.b;
                    nh7 messagesStorage = ye7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    aq3 aq3Var = messagesStorage.a;
                    long j2 = this.c;
                    aq3Var.c(new mf7(messagesStorage, i, j2, (byte) 7));
                    hm.c3(new as6((Object) ye7Var2, j2, (Object) tL_chatOnlines, (byte) 2));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    ye7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.d3(new w97(ye7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    ye7Var.getClass();
                    break;
                } else {
                    ye7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.d3(new w97(ye7Var, j, (byte) 20), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        ye7Var.f3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (ye7Var.O0(j3) == null) {
                        ye7Var.f3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                hm.c3(new ya7(ye7Var, j, tLObject));
                break;
        }
    }
}
