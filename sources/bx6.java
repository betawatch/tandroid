// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx6 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dy6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ bx6(dy6 dy6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = dy6Var;
        this.c = stickerSet;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.h1(stickerSet.id, false);
                break;
            default:
                dy6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
