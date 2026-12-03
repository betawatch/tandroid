// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
