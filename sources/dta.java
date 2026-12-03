// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ u87 d;
    public final /* synthetic */ md2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ dta(TLRPC.Document document, int i, u87 u87Var, md2 md2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = u87Var;
        this.e = md2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        md2 md2Var = this.e;
        u87 u87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ns3.q(i).a(qe4.s(null, document), u87Var, md2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                ns3.q(i).a(qe4.s(null, document), u87Var, md2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
