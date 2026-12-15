// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kx6 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ kx6(my6 my6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = my6Var;
        this.c = stickerSet;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.h1(stickerSet.id, false);
                break;
            default:
                my6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
