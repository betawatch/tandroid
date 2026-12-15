// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ bo0(t4b t4bVar, TLRPC.Chat chat) {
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
                t4b.d2(tbb.f0(chat, true));
                break;
        }
    }

    public /* synthetic */ bo0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
