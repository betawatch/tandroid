// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class fl7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ fl7(kq7 kq7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = kq7Var;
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
                kq7 kq7Var = this.b;
                if (tL_error == null) {
                    ukc ukcVar = (ukc) tLObject;
                    kq7Var.c4(ukcVar.pts, ukcVar.pts_count, j2);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    break;
                }
                break;
            default:
                kq7 kq7Var2 = this.b;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (!tL_messages_peerDialogs.dialogs.isEmpty()) {
                        TLRPC.TL_dialog tL_dialog = (TLRPC.TL_dialog) tL_messages_peerDialogs.dialogs.get(0);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                        tL_messages_dialogs.messages.addAll(tL_messages_peerDialogs.messages);
                        tL_messages_dialogs.users.addAll(tL_messages_peerDialogs.users);
                        tL_messages_dialogs.chats.addAll(tL_messages_peerDialogs.chats);
                        kq7Var2.a4(tL_messages_dialogs, null, null, tL_dialog.folder_id, 0, 1, kq7Var2.N4, false, false, false);
                    }
                }
                if (j2 != 0) {
                    kq7Var2.getMessagesStorage().v1(j2);
                }
                kq7Var2.Y0.e(j);
                break;
        }
    }
}
