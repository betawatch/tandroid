// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class gm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gm7(wp7 wp7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                wp7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                wp7Var.E(chat.id, true);
                break;
            case 2:
                wp7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                wp7Var.getNotificationCenter().k(q28.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                wp7Var.o5(null);
                wp7Var.getNotificationCenter().k(q28.c6, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                wp7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                wp7Var.g(chat);
                break;
        }
    }
}
