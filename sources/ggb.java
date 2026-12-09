// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ggb implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hgb b;

    public /* synthetic */ ggb(hgb hgbVar, byte b) {
        this.a = b;
        this.b = hgbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        hgb hgbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                hgbVar.d(tL_messages_stickerSet);
                break;
            default:
                hgbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
