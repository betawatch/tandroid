// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ucb implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vcb b;

    public /* synthetic */ ucb(vcb vcbVar, byte b) {
        this.a = b;
        this.b = vcbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        vcb vcbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                vcbVar.d(tL_messages_stickerSet);
                break;
            default:
                vcbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
