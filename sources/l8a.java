// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class l8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q8a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ l8a(q8a q8aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = q8aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                q8aVar.getMessagesController().i4(tL_encryptedChatDiscarded, false);
                q8aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                q8aVar.getMessagesController().i4(tL_encryptedChatDiscarded, false);
                q8aVar.getMessagesStorage().a2(tL_encryptedChatDiscarded);
                q8aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
