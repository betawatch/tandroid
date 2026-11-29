// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class k0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ k0a(p0a p0aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = p0aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        p0a p0aVar = this.b;
        switch (b) {
            case 0:
                p0aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                p0aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p0aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                p0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
