// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class fe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ fe7(li7 li7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                li7Var.E(chat.id, true);
                break;
            case 2:
                li7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                li7Var.getNotificationCenter().k(ru7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                li7Var.i5(null);
                li7Var.getNotificationCenter().k(ru7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                li7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                li7Var.g(chat);
                break;
        }
    }
}
