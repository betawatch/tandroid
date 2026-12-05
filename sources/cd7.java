// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class cd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ cd7(kh7 kh7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.getNotificationCenter().k(93, chat);
                break;
            case 1:
                kh7Var.E(chat.id, true);
                break;
            case 2:
                kh7Var.getNotificationCenter().k(93, chat);
                break;
            case 3:
                kh7Var.getNotificationCenter().k(rt7.w5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                kh7Var.i5(null);
                kh7Var.getNotificationCenter().k(rt7.Y5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                kh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                kh7Var.g(chat);
                break;
        }
    }
}
