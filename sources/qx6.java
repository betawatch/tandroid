// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class qx6 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ qx6(sy6 sy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = sy6Var;
        this.c = stickerSet;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        sy6 sy6Var = this.b;
        switch (b) {
            case 0:
                sy6Var.h1(stickerSet.id, false);
                break;
            default:
                sy6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
