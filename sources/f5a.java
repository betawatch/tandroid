// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class f5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ f5a(l5a l5aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                l5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                l5aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                l5aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                l5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
