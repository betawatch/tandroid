// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ od2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ mva(TLRPC.Document document, int i, xa7 xa7Var, od2 od2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = xa7Var;
        this.e = od2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        od2 od2Var = this.e;
        xa7 xa7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                au3.q(i).a(og4.t(null, document), xa7Var, od2Var);
                og4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                au3.q(i).a(og4.t(null, document), xa7Var, od2Var);
                og4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
