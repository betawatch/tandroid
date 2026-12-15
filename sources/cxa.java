// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class cxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ db7 d;
    public final /* synthetic */ yd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ cxa(TLRPC.Document document, int i, db7 db7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = db7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        db7 db7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                lt3.q(i).a(xf4.s(null, document), db7Var, yd2Var);
                xf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                lt3.q(i).a(xf4.s(null, document), db7Var, yd2Var);
                xf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
