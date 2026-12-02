// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv6 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ fv6(hw6 hw6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = stickerSet;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6Var.h1(stickerSet.id, false);
                break;
            default:
                hw6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
