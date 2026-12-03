// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class pc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLRPC.Chat c;

    public /* synthetic */ pc7(ah7 ah7Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.getNotificationCenter().k(91, chat);
                break;
            case 1:
                ah7Var.E(chat.id, true);
                break;
            case 2:
                ah7Var.getNotificationCenter().k(91, chat);
                break;
            case 3:
                ah7Var.getNotificationCenter().k(es7.u5, Long.valueOf(chat.id), Boolean.valueOf(chat.forum), Boolean.valueOf(chat.forum_tabs), Boolean.valueOf(chat.forum_sidebar));
                break;
            case 4:
                ah7Var.i5(null);
                ah7Var.getNotificationCenter().k(es7.W5, Long.valueOf(chat.id), Boolean.valueOf(chat.collapsed_in_dialogs));
                ah7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                ah7Var.g(chat);
                break;
        }
    }
}
