// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ dc7 d;
    public final /* synthetic */ pd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ hxa(TLRPC.Document document, int i, dc7 dc7Var, pd2 pd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = dc7Var;
        this.e = pd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        pd2 pd2Var = this.e;
        dc7 dc7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                bu3.q(i).a(pg4.t(null, document), dc7Var, pd2Var);
                pg4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                bu3.q(i).a(pg4.t(null, document), dc7Var, pd2Var);
                pg4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
