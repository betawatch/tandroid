// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ld7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ ld7(qh7 qh7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                qh7Var.E(chat.id, true);
                break;
            case 2:
                qh7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                qh7Var.getNotificationCenter().k(yt7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                qh7Var.i5(null);
                qh7Var.getNotificationCenter().k(yt7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                qh7Var.g(chat);
                break;
        }
    }
}
