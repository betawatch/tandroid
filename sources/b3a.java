// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class b3a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h3a b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ b3a(h3a h3aVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = h3aVar;
        this.c = encryptedChat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        h3a h3aVar = this.b;
        switch (b) {
            case 0:
                h3aVar.getNotificationCenter().k(36, encryptedChat);
                h3aVar.w(encryptedChat, null);
                break;
            case 1:
                h3aVar.getNotificationCenter().k(36, encryptedChat);
                h3aVar.w(encryptedChat, null);
                break;
            default:
                h3aVar.getNotificationCenter().k(36, encryptedChat);
                break;
        }
    }
}
