// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ hh7 d;
    public final /* synthetic */ vf2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ p5b(TLRPC.Document document, int i, hh7 hh7Var, vf2 vf2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = hh7Var;
        this.e = vf2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        vf2 vf2Var = this.e;
        hh7 hh7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                bx3.q(i).a(gk4.t(null, document), hh7Var, vf2Var);
                gk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                bx3.q(i).a(gk4.t(null, document), hh7Var, vf2Var);
                gk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
