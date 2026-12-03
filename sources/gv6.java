// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv6 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ gv6(iw6 iw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = iw6Var;
        this.c = stickerSet;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.h1(stickerSet.id, false);
                break;
            default:
                iw6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
