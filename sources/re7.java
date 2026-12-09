// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class re7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ re7(xi7 xi7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                xi7Var.E(chat.id, true);
                break;
            case 2:
                xi7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                xi7Var.getNotificationCenter().k(dv7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                xi7Var.i5(null);
                xi7Var.getNotificationCenter().k(dv7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                xi7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                xi7Var.g(chat);
                break;
        }
    }
}
