// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tcb implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ucb b;

    public /* synthetic */ tcb(ucb ucbVar, byte b) {
        this.a = b;
        this.b = ucbVar;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        ucb ucbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                ucbVar.d(tL_messages_stickerSet);
                break;
            default:
                ucbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
