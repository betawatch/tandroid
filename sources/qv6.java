// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class qv6 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sw6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ qv6(sw6 sw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = sw6Var;
        this.c = stickerSet;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        sw6 sw6Var = this.b;
        switch (b) {
            case 0:
                sw6Var.h1(stickerSet.id, false);
                break;
            default:
                sw6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
