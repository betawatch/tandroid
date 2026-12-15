// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ cf7(ij7 ij7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                ij7Var.E(chat.id, true);
                break;
            case 2:
                ij7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                ij7Var.getNotificationCenter().k(ov7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                ij7Var.i5(null);
                ij7Var.getNotificationCenter().k(ov7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ij7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                ij7Var.g(chat);
                break;
        }
    }
}
