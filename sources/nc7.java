// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class nc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ nc7(fg7 fg7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                fg7Var.E(chat.id, true);
                break;
            case 2:
                fg7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                fg7Var.getNotificationCenter().k(or7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                fg7Var.h5(null);
                fg7Var.getNotificationCenter().k(or7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                fg7Var.g(chat);
                break;
        }
    }
}
