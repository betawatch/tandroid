// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class tqb implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uqb b;

    public /* synthetic */ tqb(uqb uqbVar, byte b) {
        this.a = b;
        this.b = uqbVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        uqb uqbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                uqbVar.d(tL_messages_stickerSet);
                break;
            default:
                uqbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
