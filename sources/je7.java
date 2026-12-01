// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class je7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ je7(fg7 fg7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                if (r11.a) {
                    ae4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (fg7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) fg7Var.R.f(dialog.id);
                    if (dialog2 != null) {
                        if (r11.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            m00.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            fg7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (r11.a) {
                            ae4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        vi7 messagesStorage = fg7Var.getMessagesStorage();
                        messagesStorage.a.c(new gt6((Object) messagesStorage, dialog.id, (Object) new je7(fg7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                fg7Var.U0.e(dialog.id);
                break;
            default:
                fg7Var.V(3, dialog.id, false);
                break;
        }
    }
}
