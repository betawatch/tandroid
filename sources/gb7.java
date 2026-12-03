// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class gb7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ gb7(yg7 yg7Var, long j, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    yg7Var.R3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    yg7Var.V3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    yg7Var.V3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    ol.d3(new xc7(yg7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    yg7Var.getClass();
                    break;
                } else {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    yg7Var.getClass();
                    break;
                } else {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 10:
                yg7Var.getMessagesStorage().r1(j);
                break;
            case 11:
                if (tL_error == null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    yg7 yg7Var2 = this.b;
                    oj7 messagesStorage = yg7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    uq3 uq3Var = messagesStorage.a;
                    long j2 = this.c;
                    uq3Var.c(new lh7(messagesStorage, i, j2, (byte) 7));
                    ol.d3(new yt6((Object) yg7Var2, j2, (Object) tL_chatOnlines, (byte) 2));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    yg7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.e3(new vb7(yg7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    yg7Var.getClass();
                    break;
                } else {
                    yg7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.e3(new vb7(yg7Var, j, (byte) 20), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    yg7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        yg7Var.d3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (yg7Var.N0(j3) == null) {
                        yg7Var.d3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                ol.d3(new xc7(yg7Var, j, tLObject));
                break;
        }
    }
}
