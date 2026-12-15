// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class axa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bb7 d;
    public final /* synthetic */ yd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ axa(TLRPC.Document document, int i, bb7 bb7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = bb7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        bb7 bb7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                lt3.q(i).a(xf4.s(null, document), bb7Var, yd2Var);
                xf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                lt3.q(i).a(xf4.s(null, document), bb7Var, yd2Var);
                xf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
