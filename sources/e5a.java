// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class e5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l5a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ e5a(l5a l5aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.getNotificationCenter().k(38, encryptedChat);
                l5aVar.w(encryptedChat, null);
                break;
            case 1:
                l5aVar.getNotificationCenter().k(38, encryptedChat);
                l5aVar.w(encryptedChat, null);
                break;
            default:
                l5aVar.getNotificationCenter().k(38, encryptedChat);
                break;
        }
    }
}
