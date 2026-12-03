// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class c3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ c3a(h3a h3aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.getMessagesController().e4(tL_encryptedChatDiscarded, false);
                h3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
            default:
                h3aVar.getMessagesController().e4(tL_encryptedChatDiscarded, false);
                h3aVar.getMessagesStorage().X1(tL_encryptedChatDiscarded);
                h3aVar.getNotificationCenter().k(36, tL_encryptedChatDiscarded);
                break;
        }
    }
}
