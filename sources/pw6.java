// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pw6 implements xkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ pw6(rx6 rx6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = rx6Var;
        this.c = stickerSet;
    }

    @Override // xkc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                rx6Var.h1(stickerSet.id, false);
                break;
            default:
                rx6Var.i1(stickerSet.id, false);
                break;
        }
    }
}
