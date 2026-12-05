// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t72 implements a62, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ t72(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override // a62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new tn8(messageMedia));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        fkc fkcVar = this.b;
        switch (b) {
            case 1:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                fkcVar.a(qdVar.g(i, true, true));
                break;
        }
    }
}
