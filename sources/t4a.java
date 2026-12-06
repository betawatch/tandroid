// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class t4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4a b;
    public final /* synthetic */ TLRPC.TL_encryptedChatDiscarded c;

    public /* synthetic */ t4a(z4a z4aVar, TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = tL_encryptedChatDiscarded;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_encryptedChatDiscarded tL_encryptedChatDiscarded = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                z4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
            default:
                z4aVar.getMessagesController().g4(tL_encryptedChatDiscarded, false);
                z4aVar.getMessagesStorage().Y1(tL_encryptedChatDiscarded);
                z4aVar.getNotificationCenter().k(38, tL_encryptedChatDiscarded);
                break;
        }
    }
}
