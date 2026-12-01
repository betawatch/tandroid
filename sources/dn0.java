// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ dn0(wza wzaVar, TLRPC.Chat chat) {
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
                wza.b2(v6b.d0(chat, true));
                break;
        }
    }

    public /* synthetic */ dn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
