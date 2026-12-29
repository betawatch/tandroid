// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class n7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ n7a(t7a t7aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t7aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t7a t7aVar = this.b;
        switch (b) {
            case 0:
                t7aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t7aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                t7aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t7aVar.getMessagesStorage().c2(tL_encryptedChatDiscarded);
                t7aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
