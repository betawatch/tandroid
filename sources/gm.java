// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
