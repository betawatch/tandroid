// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ pn0(q0b q0bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new ip0(-chat.id), yg0Var);
                    break;
                }
                break;
            default:
                q0b.b2(p7b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ pn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
