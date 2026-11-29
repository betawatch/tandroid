// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qab implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rab b;

    public /* synthetic */ qab(rab rabVar, byte b) {
        this.a = b;
        this.b = rabVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        rab rabVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                rabVar.d(tL_messages_stickerSet);
                break;
            default:
                rabVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
