// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lrb implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mrb b;

    public /* synthetic */ lrb(mrb mrbVar, byte b) {
        this.a = b;
        this.b = mrbVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        mrb mrbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                mrbVar.d(tL_messages_stickerSet);
                break;
            default:
                mrbVar.b(tL_messages_stickerSet);
                break;
        }
    }
}
