// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ka7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ ka7(ce7 ce7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                ce7Var.E(chat.id, true);
                break;
            case 2:
                ce7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                ce7Var.getNotificationCenter().k(ep7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                ce7Var.h5(null);
                ce7Var.getNotificationCenter().k(ep7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ce7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                ce7Var.g(chat);
                break;
        }
    }
}
