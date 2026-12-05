// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bqa b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ mma(bqa bqaVar, boolean z, byte b) {
        this.a = b;
        this.b = bqaVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        bqa bqaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    bqaVar.p0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    bqaVar.t0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
