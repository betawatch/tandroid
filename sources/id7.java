// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class id7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ id7(ef7 ef7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                if (g11.a) {
                    ed4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ef7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ef7Var.R.f(dialog.id);
                    if (dialog2 != null) {
                        if (g11.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            b00.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            ef7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (g11.a) {
                            ed4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        uh7 messagesStorage = ef7Var.getMessagesStorage();
                        messagesStorage.a.c(new is6((Object) messagesStorage, dialog.id, (Object) new id7(ef7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                ef7Var.U0.e(dialog.id);
                break;
            default:
                ef7Var.V(3, dialog.id, false);
                break;
        }
    }
}
