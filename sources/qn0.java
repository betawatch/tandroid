// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ qn0(d2b d2bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    zg0 zg0Var = new zg0();
                    zg0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new jp0(-chat.id), zg0Var);
                    break;
                }
                break;
            default:
                d2b.b2(c9b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ qn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
