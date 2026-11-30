// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class c0a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ c0a(h0a h0aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = h0aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                h0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                h0aVar.getMessagesController().f4(tL_encryptedChatDiscarded, false);
                h0aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                h0aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
