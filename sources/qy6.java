// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class qy6 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ qy6(uz6 uz6Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = stickerSet;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.i1(stickerSet.id, false);
                break;
            default:
                uz6Var.j1(stickerSet.id, false);
                break;
        }
    }
}
