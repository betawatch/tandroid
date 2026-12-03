// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ s87 d;
    public final /* synthetic */ ld2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ cta(TLRPC.Document document, int i, s87 s87Var, ld2 ld2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = s87Var;
        this.e = ld2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ld2 ld2Var = this.e;
        s87 s87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ms3.q(i).a(pe4.s(null, document), s87Var, ld2Var);
                pe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                ms3.q(i).a(pe4.s(null, document), s87Var, ld2Var);
                pe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
