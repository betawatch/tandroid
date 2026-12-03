// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class b3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g3a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ b3a(g3a g3aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = g3aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        g3a g3aVar = this.b;
        switch (b) {
            case 0:
                g3aVar.getMessagesController().e4(tL_encryptedChatDiscarded, false);
                g3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                g3aVar.getMessagesController().e4(tL_encryptedChatDiscarded, false);
                g3aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                g3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
