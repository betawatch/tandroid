// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ cd7(ye7 ye7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                if (f21.a) {
                    fd4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ye7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ye7Var.R.f(dialog.id);
                    if (dialog2 != null) {
                        if (f21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            b10.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            ye7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (f21.a) {
                            fd4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        nh7 messagesStorage = ye7Var.getMessagesStorage();
                        messagesStorage.a.c(new as6((Object) messagesStorage, dialog.id, (Object) new cd7(ye7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                ye7Var.U0.e(dialog.id);
                break;
            default:
                ye7Var.V(3, dialog.id, false);
                break;
        }
    }
}
