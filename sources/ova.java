// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ova implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ca7 d;
    public final /* synthetic */ td2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ ova(TLRPC.Document document, int i, ca7 ca7Var, td2 td2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = ca7Var;
        this.e = td2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        td2 td2Var = this.e;
        ca7 ca7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                us3.q(i).a(gf4.s(null, document), ca7Var, td2Var);
                gf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                us3.q(i).a(gf4.s(null, document), ca7Var, td2Var);
                gf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
