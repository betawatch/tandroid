// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class o6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v6a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ o6a(v6a v6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = v6aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        v6a v6aVar = this.b;
        switch (b) {
            case 0:
                v6aVar.getNotificationCenter().k(38, encryptedChat);
                v6aVar.w(encryptedChat, null);
                break;
            case 1:
                v6aVar.getNotificationCenter().k(38, encryptedChat);
                v6aVar.w(encryptedChat, null);
                break;
            default:
                v6aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
