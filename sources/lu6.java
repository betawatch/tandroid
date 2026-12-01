// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class lu6 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ lu6(nv6 nv6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = nv6Var;
        this.c = stickerSet;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        nv6 nv6Var = this.b;
        switch (b) {
            case 0:
                nv6Var.h1(stickerSet.id, false);
                break;
            default:
                nv6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
