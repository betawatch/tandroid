// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
