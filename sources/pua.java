// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pua implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e97 d;
    public final /* synthetic */ ld2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ pua(TLRPC.Document document, int i, e97 e97Var, ld2 ld2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = e97Var;
        this.e = ld2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ld2 ld2Var = this.e;
        e97 e97Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                os3.q(i).a(ze4.s(null, document), e97Var, ld2Var);
                ze4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                os3.q(i).a(ze4.s(null, document), e97Var, ld2Var);
                ze4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
