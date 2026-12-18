// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class i37 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l47 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ i37(l47 l47Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = l47Var;
        this.c = stickerSet;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        l47 l47Var = this.b;
        switch (b) {
            case 0:
                l47Var.h1(stickerSet.id, false);
                break;
            default:
                l47Var.i1(stickerSet.id, false);
                break;
        }
    }
}
