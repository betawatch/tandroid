// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class uo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ uo7(pq7 pq7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                if (g41.a) {
                    tk4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (pq7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) pq7Var.W.f(dialog.id);
                    if (dialog2 != null) {
                        if (g41.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            y50.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            pq7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (g41.a) {
                            tk4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        et7 messagesStorage = pq7Var.getMessagesStorage();
                        messagesStorage.a.b(new gp6((Object) messagesStorage, dialog.id, (Object) new uo7(pq7Var, dialog, (byte) 2), (byte) 21));
                        break;
                    }
                }
                break;
            case 1:
                pq7Var.Z0.e(dialog.id);
                break;
            default:
                pq7Var.V(3, dialog.id, false);
                break;
        }
    }
}
