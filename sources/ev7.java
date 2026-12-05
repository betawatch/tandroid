// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ev7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ev7(qv7 qv7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qv7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                qv7Var.G = j2;
                qv7Var.H = j;
                break;
            default:
                qv7Var.i(j2, j);
                break;
        }
    }
}
