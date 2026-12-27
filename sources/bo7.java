// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class bo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ bo7(wp7 wp7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                if (z31.a) {
                    lk4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (wp7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) wp7Var.W.f(dialog.id);
                    if (dialog2 != null) {
                        if (z31.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            w50.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            wp7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (z31.a) {
                            lk4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        ms7 messagesStorage = wp7Var.getMessagesStorage();
                        messagesStorage.a.b(new xo6((Object) messagesStorage, dialog.id, (Object) new bo7(wp7Var, dialog, (byte) 2), (byte) 21));
                        break;
                    }
                }
                break;
            case 1:
                wp7Var.Z0.e(dialog.id);
                break;
            default:
                wp7Var.V(3, dialog.id, false);
                break;
        }
    }
}
