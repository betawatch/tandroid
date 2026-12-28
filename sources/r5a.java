// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class r5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ r5a(y5a y5aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                y5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                y5aVar.getMessagesController().m4(tL_encryptedChatDiscarded, false);
                y5aVar.getMessagesStorage().b2(tL_encryptedChatDiscarded);
                y5aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
