// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class gd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gd7(zg7 zg7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                zg7Var.E(chat.id, true);
                break;
            case 2:
                zg7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                zg7Var.getNotificationCenter().k(es7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                zg7Var.g5(null);
                zg7Var.getNotificationCenter().k(es7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                zg7Var.g(chat);
                break;
        }
    }
}
