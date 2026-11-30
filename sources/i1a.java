// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i1a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ i1a(o1a o1aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = o1aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                o1aVar.getNotificationCenter().k(36, encryptedChat);
                o1aVar.w(encryptedChat, null);
                break;
            case 1:
                o1aVar.getNotificationCenter().k(36, encryptedChat);
                o1aVar.w(encryptedChat, null);
                break;
            default:
                o1aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
