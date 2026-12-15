// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ bo0(p4b p4bVar, TLRPC.Chat chat) {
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
                p4b.d2(pbb.f0(chat, true));
                break;
        }
    }

    public /* synthetic */ bo0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
