// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ TLRPC.Dialog c;

    public /* synthetic */ bh7(xi7 xi7Var, TLRPC.Dialog dialog, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = dialog;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Dialog dialog = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                if (o21.a) {
                    mf4.b("checkLastDialogMessage for " + dialog.id + " has not message");
                }
                if (xi7Var.getMediaDataController().T(dialog.id, 0L) == null) {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) xi7Var.T.f(dialog.id);
                    if (dialog2 != null) {
                        if (o21.a) {
                            StringBuilder sb = new StringBuilder("checkLastDialogMessage for ");
                            sb.append(dialog.id);
                            sb.append(" current dialog top message ");
                            k10.q(dialog2.top_message, sb);
                        }
                        if (dialog2.top_message == 0) {
                            xi7Var.V(3, dialog.id, false);
                            break;
                        }
                    } else {
                        if (o21.a) {
                            mf4.b("checkLastDialogMessage for " + dialog.id + " current dialog not found");
                        }
                        ml7 messagesStorage = xi7Var.getMessagesStorage();
                        messagesStorage.a.b(new vv6((Object) messagesStorage, dialog.id, (Object) new bh7(xi7Var, dialog, (byte) 2), (byte) 19));
                        break;
                    }
                }
                break;
            case 1:
                xi7Var.W0.e(dialog.id);
                break;
            default:
                xi7Var.V(3, dialog.id, false);
                break;
        }
    }
}
