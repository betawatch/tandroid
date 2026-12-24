// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class gn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gn7(pq7 pq7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                pq7Var.E(chat.id, true);
                break;
            case 2:
                pq7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                pq7Var.getNotificationCenter().k(j38.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                pq7Var.m5(null);
                pq7Var.getNotificationCenter().k(j38.c6, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                pq7Var.g(chat);
                break;
        }
    }
}
