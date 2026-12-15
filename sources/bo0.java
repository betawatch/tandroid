// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ bo0(s4b s4bVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new up0(-chat.id), kh0Var);
                    break;
                }
                break;
            default:
                s4b.d2(sbb.f0(chat, true));
                break;
        }
    }

    public /* synthetic */ bo0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
