// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ot6 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qu6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ ot6(qu6 qu6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = qu6Var;
        this.c = stickerSet;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.h1(stickerSet.id, false);
                break;
            default:
                qu6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
