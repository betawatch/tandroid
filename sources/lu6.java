// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
