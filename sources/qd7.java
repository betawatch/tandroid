// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ qd7(ij7 ij7Var, long j, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ij7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ij7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ij7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    bm.f3(new ye7(ij7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    ij7Var.getClass();
                    break;
                } else {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    ij7Var.getClass();
                    break;
                } else {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 10:
                ij7Var.getMessagesStorage().t1(j);
                break;
            case 11:
                if (tL_error == null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ij7 ij7Var2 = this.b;
                    wl7 messagesStorage = ij7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    qr3 qr3Var = messagesStorage.a;
                    long j2 = this.c;
                    qr3Var.b(new bk7(messagesStorage, i, j2, (byte) 7));
                    bm.f3(new ew6((Object) ij7Var2, j2, (Object) tL_chatOnlines, (byte) 7));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    ij7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new fe7(ij7Var, j, (byte) 19), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    ij7Var.getClass();
                    break;
                } else {
                    ij7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new fe7(ij7Var, j, (byte) 21), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    ij7Var.getMessagesStorage().t1(j);
                }
                if (tLObject != null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        ij7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (ij7Var.N0(j3) == null) {
                        ij7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                bm.f3(new ye7(ij7Var, j, tLObject));
                break;
        }
    }
}
