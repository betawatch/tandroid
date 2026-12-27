// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class l47 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ l47(q57 q57Var, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = q57Var;
        this.c = stickerSet;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.i1(stickerSet.id, false);
                break;
            default:
                q57Var.j1(stickerSet.id, false);
                break;
        }
    }
}
