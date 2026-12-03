// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ cf7(zg7 zg7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                if (d21.a) {
                    ve4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (zg7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) zg7Var.R.f(dialog.id);
                    if (dialog2 != null) {
                        if (d21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            z00.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            zg7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (d21.a) {
                            ve4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        pj7 messagesStorage = zg7Var.getMessagesStorage();
                        messagesStorage.a.c(new zt6((Object) messagesStorage, dialog.id, (Object) new cf7(zg7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                zg7Var.U0.e(dialog.id);
                break;
            default:
                zg7Var.V(3, dialog.id, false);
                break;
        }
    }
}
