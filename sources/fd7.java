// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fd7(xi7 xi7Var, long j, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    xi7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    xi7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    xi7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    bm.f3(new ne7(xi7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    xi7Var.getClass();
                    break;
                } else {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    xi7Var.getClass();
                    break;
                } else {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 10:
                xi7Var.getMessagesStorage().s1(j);
                break;
            case 11:
                if (tL_error == null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    xi7 xi7Var2 = this.b;
                    ml7 messagesStorage = xi7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    dr3 dr3Var = messagesStorage.a;
                    long j2 = this.c;
                    dr3Var.b(new nj7(messagesStorage, i, j2, (byte) 7));
                    bm.f3(new vv6((Object) xi7Var2, j2, (Object) tL_chatOnlines, (byte) 7));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    xi7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ud7(xi7Var, j, (byte) 19), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    xi7Var.getClass();
                    break;
                } else {
                    xi7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ud7(xi7Var, j, (byte) 21), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    xi7Var.getMessagesStorage().s1(j);
                }
                if (tLObject != null) {
                    xi7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        xi7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (xi7Var.N0(j3) == null) {
                        xi7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                bm.f3(new ne7(xi7Var, j, tLObject));
                break;
        }
    }
}
