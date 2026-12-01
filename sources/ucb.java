// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
