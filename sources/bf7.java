// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ bf7(yg7 yg7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                if (d21.a) {
                    ue4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (yg7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) yg7Var.R.f(dialog.id);
                    if (dialog2 != null) {
                        if (d21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            z00.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            yg7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (d21.a) {
                            ue4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        oj7 messagesStorage = yg7Var.getMessagesStorage();
                        messagesStorage.a.c(new yt6((Object) messagesStorage, dialog.id, (Object) new bf7(yg7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                yg7Var.U0.e(dialog.id);
                break;
            default:
                yg7Var.V(3, dialog.id, false);
                break;
        }
    }
}
