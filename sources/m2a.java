// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class m2a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r2a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ m2a(r2a r2aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = r2aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        r2a r2aVar = this.b;
        switch (b) {
            case 0:
                r2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                r2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                r2aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                r2aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                r2aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
