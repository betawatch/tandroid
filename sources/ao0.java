// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ ao0(h3b h3bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new tp0(-chat.id), jh0Var);
                    break;
                }
                break;
            default:
                h3b.b2(hab.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ ao0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
