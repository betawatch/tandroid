// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ bo0(d3b d3bVar, TLRPC.Chat chat) {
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
                d3b.d2(cab.f0(chat, true));
                break;
        }
    }

    public /* synthetic */ bo0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
