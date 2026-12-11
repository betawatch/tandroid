// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tc7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ tc7(li7 li7Var, long j, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    li7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    li7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    li7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    am.f3(new be7(li7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    li7Var.getClass();
                    break;
                } else {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    li7Var.getClass();
                    break;
                } else {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 10:
                li7Var.getMessagesStorage().s1(j);
                break;
            case 11:
                if (tL_error == null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    li7 li7Var2 = this.b;
                    zk7 messagesStorage = li7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    cr3 cr3Var = messagesStorage.a;
                    long j2 = this.c;
                    cr3Var.b(new bj7(messagesStorage, i, j2, (byte) 7));
                    am.f3(new jv6((Object) li7Var2, j2, (Object) tL_chatOnlines, (byte) 7));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    li7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    am.g3(new id7(li7Var, j, (byte) 19), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    li7Var.getClass();
                    break;
                } else {
                    li7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    am.g3(new id7(li7Var, j, (byte) 21), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    li7Var.getMessagesStorage().s1(j);
                }
                if (tLObject != null) {
                    li7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        li7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (li7Var.N0(j3) == null) {
                        li7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                am.f3(new be7(li7Var, j, tLObject));
                break;
        }
    }
}
