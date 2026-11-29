// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gb7(ye7 ye7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                ye7Var.E(chat.id, true);
                break;
            case 2:
                ye7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                ye7Var.getNotificationCenter().k(op7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                ye7Var.i5(null);
                ye7Var.getNotificationCenter().k(op7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ye7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                ye7Var.g(chat);
                break;
        }
    }
}
