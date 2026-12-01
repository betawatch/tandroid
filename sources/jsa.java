// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jsa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a87 d;
    public final /* synthetic */ yc2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ jsa(TLRPC.Document document, int i, a87 a87Var, yc2 yc2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = a87Var;
        this.e = yc2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yc2 yc2Var = this.e;
        a87 a87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                tr3.q(i).a(vd4.s(null, document), a87Var, yc2Var);
                vd4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                tr3.q(i).a(vd4.s(null, document), a87Var, yc2Var);
                vd4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
