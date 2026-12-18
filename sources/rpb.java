// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rpb implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ spb b;

    public /* synthetic */ rpb(spb spbVar, byte b) {
        this.a = b;
        this.b = spbVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        spb spbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                spbVar.d(tL_messages_stickerSet);
                break;
            default:
                spbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
