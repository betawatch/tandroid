// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ pa7 d;
    public final /* synthetic */ vd2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ uva(TLRPC.Document document, int i, pa7 pa7Var, vd2 vd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = pa7Var;
        this.e = vd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        vd2 vd2Var = this.e;
        pa7 pa7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ws3.q(i).a(hf4.s(null, document), pa7Var, vd2Var);
                hf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                ws3.q(i).a(hf4.s(null, document), pa7Var, vd2Var);
                hf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
