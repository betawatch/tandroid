// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ff7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ ff7(lj7 lj7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                lj7Var.E(chat.id, true);
                break;
            case 2:
                lj7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                lj7Var.getNotificationCenter().k(rv7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                lj7Var.i5(null);
                lj7Var.getNotificationCenter().k(rv7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                lj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                lj7Var.g(chat);
                break;
        }
    }
}
