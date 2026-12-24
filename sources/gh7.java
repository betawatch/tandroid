// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class gh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gh7(pk7 pk7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                pk7Var.E(chat.id, true);
                break;
            case 2:
                pk7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                pk7Var.getNotificationCenter().k(xw7.z5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                pk7Var.k5(null);
                pk7Var.getNotificationCenter().k(xw7.b6, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                pk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                pk7Var.g(chat);
                break;
        }
    }
}
