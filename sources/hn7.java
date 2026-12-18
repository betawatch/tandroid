// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ hn7(ep7 ep7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                if (g31.a) {
                    pj4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ep7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ep7Var.W.f(dialog.id);
                    if (dialog2 != null) {
                        if (g31.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            y40.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            ep7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (g31.a) {
                            pj4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        sr7 messagesStorage = ep7Var.getMessagesStorage();
                        messagesStorage.a.b(new xn6((Object) messagesStorage, dialog.id, (Object) new hn7(ep7Var, dialog, (byte) 2), (byte) 21));
                        break;
                    }
                }
                break;
            case 1:
                ep7Var.Z0.e(dialog.id);
                break;
            default:
                ep7Var.V(3, dialog.id, false);
                break;
        }
    }
}
