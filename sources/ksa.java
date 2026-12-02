// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ksa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ z77 d;
    public final /* synthetic */ yc2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ ksa(TLRPC.Document document, int i, z77 z77Var, yc2 yc2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = z77Var;
        this.e = yc2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yc2 yc2Var = this.e;
        z77 z77Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                sr3.q(i).a(ud4.s(null, document), z77Var, yc2Var);
                ud4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                sr3.q(i).a(ud4.s(null, document), z77Var, yc2Var);
                ud4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
