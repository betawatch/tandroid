// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ sn0(sxa sxaVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    ch0 ch0Var = new ch0();
                    ch0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new lp0(-chat.id), ch0Var);
                    break;
                }
                break;
            default:
                sxa.h2(q4b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ sn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
