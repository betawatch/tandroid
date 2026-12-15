// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t6a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ n6a(t6a t6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t6a t6aVar = this.b;
        switch (b) {
            case 0:
                t6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                t6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                t6aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                t6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
