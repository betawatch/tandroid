// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class bgb implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cgb b;

    public /* synthetic */ bgb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        cgb cgbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                cgbVar.d(tL_messages_stickerSet);
                break;
            default:
                cgbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
