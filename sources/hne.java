// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hne implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qne b;

    public /* synthetic */ hne(qne qneVar, byte b) {
        this.a = b;
        this.b = qneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qne qneVar = this.b;
        switch (b) {
            case 0:
                qneVar.x();
                break;
            case 1:
                one oneVar = qneVar.Q;
                if (oneVar != null) {
                    long j = oneVar.a;
                    if (j > 0) {
                        qneVar.L = j;
                        break;
                    }
                }
                break;
            case 2:
                jne jneVar = qneVar.a;
                if (jneVar != null) {
                    jneVar.h0();
                    break;
                }
                break;
            default:
                jne jneVar2 = qneVar.a;
                if (jneVar2 != null) {
                    jneVar2.u();
                    break;
                }
                break;
        }
    }
}
