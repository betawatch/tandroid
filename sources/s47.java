// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class s47 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x57 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ s47(x57 x57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = stickerSet;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.i1(stickerSet.id, false);
                break;
            default:
                x57Var.j1(stickerSet.id, false);
                break;
        }
    }
}
