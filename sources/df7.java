// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class df7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ df7(ah7 ah7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                if (e21.a) {
                    ve4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (ah7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ah7Var.T.f(dialog.id);
                    if (dialog2 != null) {
                        if (e21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            a10.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            ah7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (e21.a) {
                            ve4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        pj7 messagesStorage = ah7Var.getMessagesStorage();
                        messagesStorage.a.b(new au6((Object) messagesStorage, dialog.id, (Object) new df7(ah7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                ah7Var.W0.e(dialog.id);
                break;
            default:
                ah7Var.V(3, dialog.id, false);
                break;
        }
    }
}
