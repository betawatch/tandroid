// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class n1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t1a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ n1a(t1a t1aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = t1aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        t1a t1aVar = this.b;
        switch (b) {
            case 0:
                t1aVar.getNotificationCenter().k(38, encryptedChat);
                t1aVar.w(encryptedChat, null);
                break;
            case 1:
                t1aVar.getNotificationCenter().k(38, encryptedChat);
                t1aVar.w(encryptedChat, null);
                break;
            default:
                t1aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
