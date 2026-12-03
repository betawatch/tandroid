// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u72 implements b62, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;

    public /* synthetic */ u72(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override // b62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new mm8(messageMedia));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        qic qicVar = this.b;
        switch (b) {
            case 1:
                if (qicVar != null) {
                    qicVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                qicVar.a(qdVar.g(i, true, true));
                break;
        }
    }
}
