// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ ro0(pcb pcbVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    vh0 vh0Var = new vh0();
                    vh0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new kq0(-chat.id), vh0Var);
                    break;
                }
                break;
            default:
                pcb.e2(njb.l0(chat, true));
                break;
        }
    }

    public /* synthetic */ ro0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
