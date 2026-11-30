// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ n97(ef7 ef7Var, long j, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ef7Var.S3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ef7Var.W3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    hl.d3(new eb7(ef7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    ef7Var.getClass();
                    break;
                } else {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    ef7Var.getClass();
                    break;
                } else {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 10:
                ef7Var.getMessagesStorage().r1(j);
                break;
            case 11:
                if (tL_error == null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ef7 ef7Var2 = this.b;
                    uh7 messagesStorage = ef7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    gp3 gp3Var = messagesStorage.a;
                    long j2 = this.c;
                    gp3Var.c(new sf7(messagesStorage, i, j2, (byte) 7));
                    hl.d3(new is6((Object) ef7Var2, j2, (Object) tL_chatOnlines, (byte) 2));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    ef7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    hl.e3(new ca7(ef7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    ef7Var.getClass();
                    break;
                } else {
                    ef7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    hl.e3(new ca7(ef7Var, j, (byte) 20), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    ef7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    ef7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        ef7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (ef7Var.N0(j3) == null) {
                        ef7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                hl.d3(new eb7(ef7Var, j, tLObject));
                break;
        }
    }
}
