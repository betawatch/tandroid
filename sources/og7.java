// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class og7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ og7(li7 li7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    lf4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (li7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) li7Var.T.f(dialog.id);
                    if (dialog2 != null) {
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            j10.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            li7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (o21.a) {
                            lf4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        zk7 messagesStorage = li7Var.getMessagesStorage();
                        messagesStorage.a.b(new jv6((Object) messagesStorage, dialog.id, (Object) new og7(li7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                li7Var.W0.e(dialog.id);
                break;
            default:
                li7Var.V(3, dialog.id, false);
                break;
        }
    }
}
