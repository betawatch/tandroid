// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class oea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uea b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ oea(uea ueaVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = ueaVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        uea ueaVar = this.b;
        switch (b) {
            case 0:
                ueaVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                ueaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                ueaVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                ueaVar.getMessagesStorage().b2(tL_encryptedChatDiscarded);
                ueaVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
