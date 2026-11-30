// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ j1a(o1a o1aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                o1aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                o1aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                o1aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                o1aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
