// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class fd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ fd7(yg7 yg7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                yg7Var.E(chat.id, true);
                break;
            case 2:
                yg7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                yg7Var.getNotificationCenter().k(ds7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                yg7Var.g5(null);
                yg7Var.getNotificationCenter().k(ds7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                yg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                yg7Var.g(chat);
                break;
        }
    }
}
