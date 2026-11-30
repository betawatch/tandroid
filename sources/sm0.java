// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sm0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ TLRPC.Chat b;

    public /* synthetic */ sm0(kxa kxaVar, TLRPC.Chat chat) {
        this.b = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.b;
        switch (b) {
            case 0:
                if (chat != null) {
                    bg0 bg0Var = new bg0();
                    bg0Var.a = true;
                    LaunchActivity.Q().showAsSheet(new lo0(-chat.id), bg0Var);
                    break;
                }
                break;
            default:
                kxa.h2(k4b.c0(chat, true));
                break;
        }
    }

    public /* synthetic */ sm0(TLRPC.Chat chat) {
        this.b = chat;
    }
}
