// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ t87 d;
    public final /* synthetic */ ld2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ dta(TLRPC.Document document, int i, t87 t87Var, ld2 ld2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = t87Var;
        this.e = ld2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ld2 ld2Var = this.e;
        t87 t87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ms3.q(i).a(qe4.s(null, document), t87Var, ld2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                ms3.q(i).a(qe4.s(null, document), t87Var, ld2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
