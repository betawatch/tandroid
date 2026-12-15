// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ gf7(mj7 mj7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                mj7Var.E(chat.id, true);
                break;
            case 2:
                mj7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                mj7Var.getNotificationCenter().k(sv7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                mj7Var.i5(null);
                mj7Var.getNotificationCenter().k(sv7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                mj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                mj7Var.g(chat);
                break;
        }
    }
}
