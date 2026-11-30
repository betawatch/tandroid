// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ gc7(ce7 ce7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                if (g11.a) {
                    yc4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ce7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ce7Var.R.f(dialog.id);
                    if (dialog2 != null) {
                        if (g11.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            b00.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            ce7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (g11.a) {
                            yc4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        rg7 messagesStorage = ce7Var.getMessagesStorage();
                        messagesStorage.a.c(new fr6((Object) messagesStorage, dialog.id, (Object) new gc7(ce7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                ce7Var.U0.e(dialog.id);
                break;
            default:
                ce7Var.V(3, dialog.id, false);
                break;
        }
    }
}
