// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ox6 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ ox6(qy6 qy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = qy6Var;
        this.c = stickerSet;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.h1(stickerSet.id, false);
                break;
            default:
                qy6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
