// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
