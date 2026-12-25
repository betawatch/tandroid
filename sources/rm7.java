// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class rm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ rm7(cq7 cq7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                cq7Var.E(chat.id, true);
                break;
            case 2:
                cq7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                cq7Var.getNotificationCenter().k(v28.A5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                cq7Var.n5(null);
                cq7Var.getNotificationCenter().k(v28.c6, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                cq7Var.g(chat);
                break;
        }
    }
}
