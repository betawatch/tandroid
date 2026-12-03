// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class hb7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hb7(ah7 ah7Var, long j, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ah7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ah7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ah7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    pl.e3(new vc7(ah7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    ah7Var.getClass();
                    break;
                } else {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    ah7Var.getClass();
                    break;
                } else {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 10:
                ah7Var.getMessagesStorage().s1(j);
                break;
            case 11:
                if (tL_error == null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ah7 ah7Var2 = this.b;
                    pj7 messagesStorage = ah7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    vq3 vq3Var = messagesStorage.a;
                    long j2 = this.c;
                    vq3Var.b(new qh7(messagesStorage, i, j2, (byte) 7));
                    pl.e3(new au6((Object) ah7Var2, j2, (Object) tL_chatOnlines, (byte) 2));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    ah7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.f3(new wb7(ah7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    ah7Var.getClass();
                    break;
                } else {
                    ah7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.f3(new wb7(ah7Var, j, (byte) 20), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    ah7Var.getMessagesStorage().s1(j);
                }
                if (tLObject != null) {
                    ah7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        ah7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (ah7Var.N0(j3) == null) {
                        ah7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                pl.e3(new vc7(ah7Var, j, tLObject));
                break;
        }
    }
}
