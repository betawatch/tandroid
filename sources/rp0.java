// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ rp0(meb mebVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    wi0 wi0Var = new wi0();
                    wi0Var.a = true;
                    LaunchActivity.R().showAsSheet(new kr0(-chat.id), wi0Var);
                    break;
                }
                break;
            default:
                meb.h2(llb.l0(chat, true));
                break;
        }
    }

    public /* synthetic */ rp0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
