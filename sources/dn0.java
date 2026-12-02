// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ dn0(xza xzaVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    lg0 lg0Var = new lg0();
                    lg0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new wo0(-chat.id), lg0Var);
                    break;
                }
                break;
            default:
                xza.b2(w6b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ dn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
