// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class s4a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z4a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ s4a(z4a z4aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = z4aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        z4a z4aVar = this.b;
        switch (b) {
            case 0:
                z4aVar.getNotificationCenter().k(38, encryptedChat);
                z4aVar.w(encryptedChat, null);
                break;
            case 1:
                z4aVar.getNotificationCenter().k(38, encryptedChat);
                z4aVar.w(encryptedChat, null);
                break;
            default:
                z4aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
