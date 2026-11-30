// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ms6 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ ms6(ot6 ot6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = stickerSet;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        ot6 ot6Var = this.b;
        switch (b) {
            case 0:
                ot6Var.h1(stickerSet.id, false);
                break;
            default:
                ot6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
