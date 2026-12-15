// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class nx6 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ nx6(py6 py6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = stickerSet;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        py6 py6Var = this.b;
        switch (b) {
            case 0:
                py6Var.h1(stickerSet.id, false);
                break;
            default:
                py6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
