// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class e47 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i57 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ e47(i57 i57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = i57Var;
        this.c = stickerSet;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.i1(stickerSet.id, false);
                break;
            default:
                i57Var.j1(stickerSet.id, false);
                break;
        }
    }
}
