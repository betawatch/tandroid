// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ mb7(ef7 ef7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                ef7Var.E(chat.id, true);
                break;
            case 2:
                ef7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                ef7Var.getNotificationCenter().k(lq7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                ef7Var.h5(null);
                ef7Var.getNotificationCenter().k(lq7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ef7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                ef7Var.g(chat);
                break;
        }
    }
}
