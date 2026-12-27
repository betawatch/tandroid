// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mqb implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nqb b;

    public /* synthetic */ mqb(nqb nqbVar, byte b) {
        this.a = b;
        this.b = nqbVar;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        nqb nqbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                nqbVar.d(tL_messages_stickerSet);
                break;
            default:
                nqbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
