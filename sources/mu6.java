// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mu6 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ mu6(ov6 ov6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = ov6Var;
        this.c = stickerSet;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.h1(stickerSet.id, false);
                break;
            default:
                ov6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
