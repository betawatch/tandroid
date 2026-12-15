// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class if7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ if7(oj7 oj7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                oj7Var.E(chat.id, true);
                break;
            case 2:
                oj7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                oj7Var.getNotificationCenter().k(uv7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                oj7Var.i5(null);
                oj7Var.getNotificationCenter().k(uv7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                oj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                oj7Var.g(chat);
                break;
        }
    }
}
