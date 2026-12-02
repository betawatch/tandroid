// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ndb implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ odb b;

    public /* synthetic */ ndb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        odb odbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                odbVar.d(tL_messages_stickerSet);
                break;
            default:
                odbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
