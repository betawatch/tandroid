// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ vh7 d;
    public final /* synthetic */ wf2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ o6b(TLRPC.Document document, int i, vh7 vh7Var, wf2 wf2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = vh7Var;
        this.e = wf2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        wf2 wf2Var = this.e;
        vh7 vh7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                cx3.q(i).a(hk4.t(null, document), vh7Var, wf2Var);
                hk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                cx3.q(i).a(hk4.t(null, document), vh7Var, wf2Var);
                hk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
