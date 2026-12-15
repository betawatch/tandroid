// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class j6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ j6a(p6a p6aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                p6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                p6aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                p6aVar.getMessagesStorage().Z1(tL_encryptedChatDiscarded);
                p6aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
