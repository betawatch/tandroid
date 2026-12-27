// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class po7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ po7(kq7 kq7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                if (a41.a) {
                    mk4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (kq7Var.getMediaDataController().U(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) kq7Var.W.f(dialog.id);
                    if (dialog2 != null) {
                        if (a41.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            w50.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            kq7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (a41.a) {
                            mk4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        at7 messagesStorage = kq7Var.getMessagesStorage();
                        messagesStorage.a.b(new zo6((Object) messagesStorage, dialog.id, (Object) new po7(kq7Var, dialog, (byte) 2), (byte) 21));
                        break;
                    }
                }
                break;
            case 1:
                kq7Var.Z0.e(dialog.id);
                break;
            default:
                kq7Var.V(3, dialog.id, false);
                break;
        }
    }
}
