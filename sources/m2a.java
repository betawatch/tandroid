// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
