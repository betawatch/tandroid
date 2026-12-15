// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class i6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p6a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ i6a(p6a p6aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = p6aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        p6a p6aVar = this.b;
        switch (b) {
            case 0:
                p6aVar.getNotificationCenter().k(38, encryptedChat);
                p6aVar.w(encryptedChat, null);
                break;
            case 1:
                p6aVar.getNotificationCenter().k(38, encryptedChat);
                p6aVar.w(encryptedChat, null);
                break;
            default:
                p6aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
