// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
