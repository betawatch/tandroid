// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ np0(hdb hdbVar, TLRPC.Chat chat) {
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
                hdb.h2(fkb.m0(chat, true));
                break;
        }
    }

    public /* synthetic */ np0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
