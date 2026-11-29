// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gqa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s67 d;
    public final /* synthetic */ bd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ gqa(TLRPC.Document document, int i, s67 s67Var, bd2 bd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = s67Var;
        this.e = bd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        bd2 bd2Var = this.e;
        s67 s67Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                sr3.q(i).a(ad4.r(null, document), s67Var, bd2Var);
                ad4.G(i).X(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                sr3.q(i).a(ad4.r(null, document), s67Var, bd2Var);
                ad4.G(i).X(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
