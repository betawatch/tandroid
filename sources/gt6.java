// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gt6 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iu6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ gt6(iu6 iu6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = stickerSet;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                iu6Var.h1(stickerSet.id, false);
                break;
            default:
                iu6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
