// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pbb implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rbb b;

    public /* synthetic */ pbb(rbb rbbVar, byte b) {
        this.a = b;
        this.b = rbbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        rbb rbbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                rbbVar.d(tL_messages_stickerSet);
                break;
            default:
                rbbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
