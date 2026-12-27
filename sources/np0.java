// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ np0(geb gebVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    LaunchActivity.R().showAsSheet(new fr0(-chat.id), ti0Var);
                    break;
                }
                break;
            default:
                geb.h2(elb.m0(chat, true));
                break;
        }
    }

    public /* synthetic */ np0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
