// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class o1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ o1a(t1a t1aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                t1aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t1aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                t1aVar.getMessagesController().k4(tL_encryptedChatDiscarded, false);
                t1aVar.getMessagesStorage().c2(tL_encryptedChatDiscarded);
                t1aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
