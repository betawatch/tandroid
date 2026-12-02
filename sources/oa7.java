// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class oa7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ oa7(fg7 fg7Var, long j, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    fg7Var.S3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    break;
                }
                break;
            case 1:
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    fg7Var.W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 4:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    fg7Var.W3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 6:
                if (tL_error == null) {
                    gl.d3(new fc7(fg7Var, tLObject, j));
                    break;
                }
                break;
            case 7:
                if (j == 0) {
                    fg7Var.getClass();
                    break;
                } else {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 8:
                if (j == 0) {
                    fg7Var.getClass();
                    break;
                } else {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
            case 9:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 10:
                fg7Var.getMessagesStorage().r1(j);
                break;
            case 11:
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    break;
                }
                break;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    fg7 fg7Var2 = this.b;
                    vi7 messagesStorage = fg7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    zp3 zp3Var = messagesStorage.a;
                    long j2 = this.c;
                    zp3Var.c(new sg7(messagesStorage, i, j2, (byte) 7));
                    gl.d3(new ft6((Object) fg7Var2, j2, (Object) tL_chatOnlines, (byte) 2));
                    break;
                }
                break;
            case 13:
                if (tL_error == null) {
                    fg7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new db7(fg7Var, j, (byte) 21), 1000L);
                    break;
                }
                break;
            case 14:
                if (tL_error != null) {
                    fg7Var.getClass();
                    break;
                } else {
                    fg7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new db7(fg7Var, j, (byte) 20), 1000L);
                    break;
                }
            case 15:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 16:
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    if (tL_error != null && tL_error.code == 400) {
                        fg7Var.e3(0, -j, true);
                        break;
                    }
                } else {
                    long j3 = -j;
                    if (fg7Var.N0(j3) == null) {
                        fg7Var.e3(0, j3, true);
                        break;
                    }
                }
                break;
            default:
                gl.d3(new fc7(fg7Var, j, tLObject));
                break;
        }
    }
}
