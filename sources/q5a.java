// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class q5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ q5a(y5a y5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        y5a y5aVar = this.b;
        switch (b) {
            case 0:
                y5aVar.getNotificationCenter().k(38, encryptedChat);
                y5aVar.w(encryptedChat, null);
                break;
            case 1:
                y5aVar.getNotificationCenter().k(38, encryptedChat);
                y5aVar.w(encryptedChat, null);
                break;
            default:
                y5aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
