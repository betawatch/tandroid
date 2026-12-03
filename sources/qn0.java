// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ qn0(q0b q0bVar, TLRPC.Chat chat) {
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
                q0b.b2(p7b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ qn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
