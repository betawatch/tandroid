// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mdb implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndb b;

    public /* synthetic */ mdb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        ndb ndbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                ndbVar.d(tL_messages_stickerSet);
                break;
            default:
                ndbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
