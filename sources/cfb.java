// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class cfb implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dfb b;

    public /* synthetic */ cfb(dfb dfbVar, byte b) {
        this.a = b;
        this.b = dfbVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        dfb dfbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                dfbVar.d(tL_messages_stickerSet);
                break;
            default:
                dfbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
