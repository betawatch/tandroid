// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class srb implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ trb b;

    public /* synthetic */ srb(trb trbVar, byte b) {
        this.a = b;
        this.b = trbVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        trb trbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                trbVar.d(tL_messages_stickerSet);
                break;
            default:
                trbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
