// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm implements nm {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm b;

    public /* synthetic */ gm(qm qmVar, byte b) {
        this.a = b;
        this.b = qmVar;
    }

    @Override // nm
    public final void a(TLRPC.Document document) {
        byte b = this.a;
        qm qmVar = this.b;
        switch (b) {
            case 0:
                qmVar.e = document;
                qmVar.i(false);
                break;
            default:
                qmVar.e = document;
                qmVar.i(false);
                break;
        }
    }
}
