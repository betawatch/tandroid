// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class px6 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ px6(sy6 sy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = stickerSet;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.i1(stickerSet.id, false);
                break;
            default:
                sy6Var.j1(stickerSet.id, false);
                break;
        }
    }
}
