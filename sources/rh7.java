// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class rh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ rh7(oj7 oj7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    cg4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (oj7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) oj7Var.T.f(dialog.id);
                    if (dialog2 != null) {
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            o40.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            oj7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (o21.a) {
                            cg4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        cm7 messagesStorage = oj7Var.getMessagesStorage();
                        messagesStorage.a.b(new kw6((Object) messagesStorage, dialog.id, (Object) new rh7(oj7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                oj7Var.W0.e(dialog.id);
                break;
            default:
                oj7Var.V(3, dialog.id, false);
                break;
        }
    }
}
