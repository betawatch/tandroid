// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ pn0(p0b p0bVar, TLRPC.Chat chat) {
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
                p0b.b2(o7b.e0(chat, true));
                break;
        }
    }

    public /* synthetic */ pn0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
