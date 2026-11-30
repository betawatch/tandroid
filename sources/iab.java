// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class iab implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jab b;

    public /* synthetic */ iab(jab jabVar, byte b) {
        this.a = b;
        this.b = jabVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        jab jabVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                jabVar.d(tL_messages_stickerSet);
                break;
            default:
                jabVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
