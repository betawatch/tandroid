// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ qk7(wp7 wp7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        switch (b) {
            case 0:
                wp7 wp7Var = this.b;
                if (tL_error == null) {
                    mjc mjcVar = (mjc) tLObject;
                    wp7Var.c4(mjcVar.pts, mjcVar.pts_count, j2);
                }
                if (j != 0) {
                    wp7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            default:
                wp7 wp7Var2 = this.b;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (!tL_messages_peerDialogs.dialogs.isEmpty()) {
                        TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) tL_messages_peerDialogs.dialogs.get(0);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                        tL_messages_dialogs.messages.addAll(tL_messages_peerDialogs.messages);
                        tL_messages_dialogs.users.addAll(tL_messages_peerDialogs.users);
                        tL_messages_dialogs.chats.addAll(tL_messages_peerDialogs.chats);
                        wp7Var2.a4(tL_messages_dialogs, null, null, tL_dialog.folder_id, 0, 1, wp7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    wp7Var2.getMessagesStorage().v1(j2);
                }
                wp7Var2.Y0.e(j);
                break;
        }
    }
}
