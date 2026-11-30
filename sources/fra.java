// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLRPC.Document b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ fc2 e;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet f;

    public /* synthetic */ fra(TLRPC.Document document, int i, a77 a77Var, fc2 fc2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = a77Var;
        this.e = fc2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        fc2 fc2Var = this.e;
        a77 a77Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                yq3.q(i).a(zc4.s(null, document), a77Var, fc2Var);
                zc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                break;
            default:
                yq3.q(i).a(zc4.s(null, document), a77Var, fc2Var);
                zc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                break;
        }
    }
}
