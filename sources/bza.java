// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fc7 d;
    public final /* synthetic */ yd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ bza(TLRPC.Document document, int i, fc7 fc7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = fc7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        fc7 fc7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ot3.q(i).a(uf4.t(null, document), fc7Var, yd2Var);
                uf4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                ot3.q(i).a(uf4.t(null, document), fc7Var, yd2Var);
                uf4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
