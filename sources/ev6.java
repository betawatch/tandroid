// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ev6 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ ev6(gw6 gw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = gw6Var;
        this.c = stickerSet;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                gw6Var.h1(stickerSet.id, false);
                break;
            default:
                gw6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
